package io.dockcfg.toml;

import io.dockcfg.DockCfgException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/** Full TOML lexer: comments, headers, strings, integers, booleans, punctuation. */
public final class TomlLexer {
    private final byte[] input;
    private int pos;
    private int line = 1;
    private int column = 1;
    private TomlToken lookahead;

    public TomlLexer(byte[] data) {
        this.input = data == null ? new byte[0] : data;
    }

    public TomlToken next() throws DockCfgException {
        if (lookahead != null) {
            TomlToken t = lookahead;
            lookahead = null;
            return t;
        }
        skipTrivia(false);
        if (pos >= input.length) return TomlToken.eof(line, column);
        int startLine = line, startCol = column;
        byte b = input[pos];
        if (b == '[') {
            advance();
            if (pos < input.length && input[pos] == '[') {
                advance();
                return new TomlToken(TomlToken.Type.DOUBLE_LBRACKET, "[[", startLine, startCol);
            }
            return new TomlToken(TomlToken.Type.LBRACKET, "[", startLine, startCol);
        }
        if (b == ']') {
            advance();
            if (pos < input.length && input[pos] == ']') {
                advance();
                return new TomlToken(TomlToken.Type.DOUBLE_RBRACKET, "]]", startLine, startCol);
            }
            return new TomlToken(TomlToken.Type.RBRACKET, "]", startLine, startCol);
        }
        if (b == '{') { advance(); return new TomlToken(TomlToken.Type.LBRACE, "{", startLine, startCol); }
        if (b == '}') { advance(); return new TomlToken(TomlToken.Type.RBRACE, "}", startLine, startCol); }
        if (b == '=') { advance(); return new TomlToken(TomlToken.Type.EQUAL, "=", startLine, startCol); }
        if (b == ',') { advance(); return new TomlToken(TomlToken.Type.COMMA, ",", startLine, startCol); }
        if (b == '.') { advance(); return new TomlToken(TomlToken.Type.DOT, ".", startLine, startCol); }
        if (b == '"') return scanBasicString(startLine, startCol);
        if (b == '\'') return scanLiteralString(startLine, startCol);
        if (b == '#') { scanComment(); return next(); }
        if (isDigit(b) || b == '+' || b == '-') return scanNumber(startLine, startCol);
        if (isAlpha(b) || b == '_') {
            if (startsWith("true") || startsWith("false")) return scanBoolean(startLine, startCol);
            return scanBareKey(startLine, startCol);
        }
        advance();
        return new TomlToken(TomlToken.Type.ERROR, new String(input, startLine, 1), startLine, startCol);
    }

    public TomlToken peek() throws DockCfgException {
        if (lookahead == null) lookahead = next();
        return lookahead;
    }

    public List<TomlToken> tokenizeAll() throws DockCfgException {
        List<TomlToken> out = new ArrayList<>();
        TomlToken t;
        do { t = next(); out.add(t); } while (t.type != TomlToken.Type.EOF);
        return out;
    }

    private TomlToken scanBasicString(int startLine, int startCol) throws DockCfgException {
        advance(); // opening quote
        if (pos + 1 < input.length && input[pos] == '"' && input[pos + 1] == '"') {
            advance(); advance();
            return scanMultilineBasic(startLine, startCol);
        }
        StringBuilder sb = new StringBuilder();
        while (pos < input.length) {
            byte c = input[pos];
            if (c == '"') { advance(); break; }
            if (c == '\\') {
                advance();
                if (pos >= input.length) throw new DockCfgException("unterminated escape at " + line);
                byte esc = input[pos];
                switch (esc) {
                    case 'b': sb.append('\b'); break;
                    case 't': sb.append('\t'); break;
                    case 'n': sb.append('\n'); break;
                    case 'f': sb.append('\f'); break;
                    case 'r': sb.append('\r'); break;
                    case '"': sb.append('"'); break;
                    case '\\': sb.append('\\'); break;
                    case 'u': sb.append(TomlStringUnescape.readUnicode(this, 4)); break;
                    case 'U': sb.append(TomlStringUnescape.readUnicode(this, 8)); break;
                    default: sb.append((char) (esc & 0xff)); break;
                }
                advance();
                continue;
            }
            if (c == '\n' || c == '\r') throw new DockCfgException("newline in basic string at " + line);
            sb.append((char) (c & 0xff));
            advance();
        }
        return new TomlToken(TomlToken.Type.BASIC_STRING, sb.toString(), startLine, startCol);
    }

    private TomlToken scanMultilineBasic(int startLine, int startCol) throws DockCfgException {
        StringBuilder sb = new StringBuilder();
        while (pos < input.length) {
            if (pos + 2 < input.length && input[pos] == '"' && input[pos + 1] == '"'
                    && input[pos + 2] == '"') {
                advance(); advance(); advance();
                break;
            }
            byte c = input[pos];
            if (c == '\\') {
                advance();
                if (pos < input.length && (input[pos] == '\n' || input[pos] == '\r')) {
                    consumeNewline();
                    continue;
                }
                if (pos >= input.length) break;
                byte esc = input[pos];
                if (esc == ' ') { while (pos < input.length && input[pos] == ' ') advance(); continue; }
                switch (esc) {
                    case 'n': sb.append('\n'); break;
                    case 't': sb.append('\t'); break;
                    case '"': sb.append('"'); break;
                    case '\\': sb.append('\\'); break;
                    default: sb.append((char) (esc & 0xff)); break;
                }
                advance();
                continue;
            }
            sb.append((char) (c & 0xff));
            advance();
        }
        return new TomlToken(TomlToken.Type.MULTILINE_BASIC, sb.toString(), startLine, startCol);
    }

    private TomlToken scanLiteralString(int startLine, int startCol) throws DockCfgException {
        advance();
        if (pos + 1 < input.length && input[pos] == '\'' && input[pos + 1] == '\'') {
            advance(); advance();
            StringBuilder sb = new StringBuilder();
            while (pos < input.length) {
                if (pos + 2 < input.length && input[pos] == '\'' && input[pos + 1] == '\''
                        && input[pos + 2] == '\'') {
                    advance(); advance(); advance();
                    break;
                }
                sb.append((char) (input[pos] & 0xff));
                advance();
            }
            return new TomlToken(TomlToken.Type.MULTILINE_LITERAL, sb.toString(), startLine, startCol);
        }
        StringBuilder sb = new StringBuilder();
        while (pos < input.length && input[pos] != '\'') {
            if (input[pos] == '\n') throw new DockCfgException("newline in literal string");
            sb.append((char) (input[pos] & 0xff));
            advance();
        }
        if (pos < input.length) advance();
        return new TomlToken(TomlToken.Type.LITERAL_STRING, sb.toString(), startLine, startCol);
    }

    private TomlToken scanNumber(int startLine, int startCol) throws DockCfgException {
        int start = pos;
        if (input[pos] == '+' || input[pos] == '-') advance();
        if (pos < input.length && input[pos] == '0') {
            advance();
            if (pos < input.length && (input[pos] == 'x' || input[pos] == 'X')) {
                advance();
                while (pos < input.length && isHexDigit(input[pos])) advance();
                String txt = new String(input, start, pos - start, StandardCharsets.UTF_8);
                long val = Long.parseUnsignedLong(txt.substring(txt.indexOf('x') + 1), 16);
                return new TomlToken(TomlToken.Type.INTEGER, txt, startLine, startCol, val, false);
            }
            if (pos < input.length && (input[pos] == 'o' || input[pos] == 'O')) {
                advance();
                while (pos < input.length && isOctDigit(input[pos])) advance();
                String txt = new String(input, start, pos - start, StandardCharsets.UTF_8);
                long val = Long.parseLong(txt.substring(txt.indexOf('o') + 1), 8);
                return new TomlToken(TomlToken.Type.INTEGER, txt, startLine, startCol, val, false);
            }
            if (pos < input.length && (input[pos] == 'b' || input[pos] == 'B')) {
                advance();
                while (pos < input.length && (input[pos] == '0' || input[pos] == '1')) advance();
                String txt = new String(input, start, pos - start, StandardCharsets.UTF_8);
                long val = Long.parseLong(txt.substring(txt.indexOf('b') + 1), 2);
                return new TomlToken(TomlToken.Type.INTEGER, txt, startLine, startCol, val, false);
            }
        }
        while (pos < input.length && isDigit(input[pos])) advance();
        boolean isFloat = false;
        if (pos < input.length && input[pos] == '.') {
            isFloat = true;
            advance();
            while (pos < input.length && isDigit(input[pos])) advance();
        }
        if (pos < input.length && (input[pos] == 'e' || input[pos] == 'E')) {
            isFloat = true;
            advance();
            if (pos < input.length && (input[pos] == '+' || input[pos] == '-')) advance();
            while (pos < input.length && isDigit(input[pos])) advance();
        }
        String txt = new String(input, start, pos - start, StandardCharsets.UTF_8);
        if (isFloat) return new TomlToken(TomlToken.Type.FLOAT, txt, startLine, startCol);
        long val = Long.parseLong(txt.replace("_", ""));
        return new TomlToken(TomlToken.Type.INTEGER, txt, startLine, startCol, val, false);
    }

    private TomlToken scanBoolean(int startLine, int startCol) {
        int start = pos;
        while (pos < input.length && isAlpha(input[pos])) advance();
        String txt = new String(input, start, pos - start, StandardCharsets.UTF_8);
        boolean val = "true".equals(txt);
        return new TomlToken(TomlToken.Type.BOOLEAN, txt, startLine, startCol, 0L, val);
    }

    private TomlToken scanBareKey(int startLine, int startCol) {
        int start = pos;
        while (pos < input.length) {
            byte c = input[pos];
            if (isAlphaNum(c) || c == '-' || c == '_') { advance(); continue; }
            break;
        }
        String txt = new String(input, start, pos - start, StandardCharsets.UTF_8);
        return new TomlToken(TomlToken.Type.BARE_KEY, txt, startLine, startCol);
    }

    private void scanComment() {
        while (pos < input.length && input[pos] != '\n') advance();
    }

    private void skipTrivia(boolean allowNewline) {
        while (pos < input.length) {
            byte c = input[pos];
            if (c == ' ' || c == '\t') { advance(); continue; }
            if (allowNewline && (c == '\n' || c == '\r')) { consumeNewline(); continue; }
            if (c == '#') { scanComment(); continue; }
            break;
        }
    }

    void consumeNewline() {
        if (pos < input.length && input[pos] == '\r') advance();
        if (pos < input.length && input[pos] == '\n') advance();
        line++;
        column = 1;
    }

    void advance() {
        if (pos < input.length) {
            if (input[pos] == '\n') { line++; column = 1; }
            else column++;
            pos++;
        }
    }

    byte current() { return pos < input.length ? input[pos] : 0; }

    private boolean startsWith(String s) {
        if (pos + s.length() > input.length) return false;
        for (int i = 0; i < s.length(); i++) {
            if ((input[pos + i] & 0xff) != s.charAt(i)) return false;
        }
        return !isAlphaNum(input[pos + s.length()]) && input[pos + s.length() - 1] != '_';
    }

    private static boolean isDigit(byte b) { return b >= '0' && b <= '9'; }
    private static boolean isHexDigit(byte b) {
        return isDigit(b) || (b >= 'a' && b <= 'f') || (b >= 'A' && b <= 'F');
    }
    private static boolean isOctDigit(byte b) { return b >= '0' && b <= '7'; }
    private static boolean isAlpha(byte b) {
        return (b >= 'a' && b <= 'z') || (b >= 'A' && b <= 'Z');
    }
    private static boolean isAlphaNum(byte b) { return isAlpha(b) || isDigit(b); }
}
