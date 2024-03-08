package io.dockcfg.dockenv;

import io.dockcfg.DockCfgException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public final class DockenvLexer {
    private final byte[] input;
    private int pos;
    private int line = 1;

    public DockenvLexer(byte[] data) { this.input = data == null ? new byte[0] : data; }

    public DockenvToken next() throws DockCfgException {
        skipWsAndComments();
        if (pos >= input.length) return DockenvToken.eof();
        int startLine = line;
        byte b = input[pos];
        if (b == '@') {
            if (startsWith("@include")) {
                pos += 8; return new DockenvToken(DockenvToken.Type.INCLUDE, "@include", startLine);
            }
            advance(); return new DockenvToken(DockenvToken.Type.AT, "@", startLine);
        }
        if (b == '#') { scanLineComment(); return next(); }
        if (b == '"') return scanString(startLine);
        if (b == '\'') return scanSingleQuoted(startLine);
        if (b == '$' && pos + 1 < input.length && input[pos + 1] == '{') {
            pos += 2; return new DockenvToken(DockenvToken.Type.DOLLAR, "${", startLine);
        }
        if (b == '=') { advance(); return new DockenvToken(DockenvToken.Type.EQUAL, "=", startLine); }
        if (b == '{') { advance(); return new DockenvToken(DockenvToken.Type.LBRACE, "{", startLine); }
        if (b == '}') { advance(); return new DockenvToken(DockenvToken.Type.RBRACE, "}", startLine); }
        if (isAlpha(b) || b == '_') return scanIdent(startLine);
        advance();
        return new DockenvToken(DockenvToken.Type.IDENT, "", startLine);
    }

    public List<DockenvToken> tokenizeAll() throws DockCfgException {
        List<DockenvToken> out = new ArrayList<>();
        DockenvToken t;
        do { t = next(); out.add(t); } while (t.type != DockenvToken.Type.EOF);
        return out;
    }

    private DockenvToken scanIdent(int startLine) {
        int start = pos;
        while (pos < input.length) {
            byte c = input[pos];
            if (isAlphaNum(c) || c == '_' || c == '-') advance();
            else break;
        }
        String txt = new String(input, start, pos - start, StandardCharsets.UTF_8);
        if ("export".equals(txt)) return new DockenvToken(DockenvToken.Type.EXPORT, txt, startLine);
        if ("profile".equals(txt)) return new DockenvToken(DockenvToken.Type.PROFILE, txt, startLine);
        return new DockenvToken(DockenvToken.Type.IDENT, txt, startLine);
    }

    private DockenvToken scanString(int startLine) throws DockCfgException {
        advance();
        StringBuilder sb = new StringBuilder();
        while (pos < input.length && input[pos] != '"') {
            if (input[pos] == '\\') {
                advance();
                if (pos >= input.length) break;
                sb.append(DockenvUnescape.consumeEscape(input, pos));
                advance();
            } else { sb.append((char) (input[pos] & 0xff)); advance(); }
        }
        if (pos < input.length) advance();
        return new DockenvToken(DockenvToken.Type.STRING, sb.toString(), startLine);
    }

    private DockenvToken scanSingleQuoted(int startLine) {
        advance();
        StringBuilder sb = new StringBuilder();
        while (pos < input.length && input[pos] != '\'') {
            sb.append((char) (input[pos] & 0xff)); advance();
        }
        if (pos < input.length) advance();
        return new DockenvToken(DockenvToken.Type.STRING, sb.toString(), startLine);
    }

    private void scanLineComment() { while (pos < input.length && input[pos] != '\n') advance(); }

    private void skipWsAndComments() {
        while (pos < input.length) {
            byte c = input[pos];
            if (c == ' ' || c == '\t') { advance(); continue; }
            if (c == '\n' || c == '\r') { consumeNl(); continue; }
            if (c == '#') { scanLineComment(); continue; }
            break;
        }
    }

    private void consumeNl() {
        if (input[pos] == '\r') advance();
        if (pos < input.length && input[pos] == '\n') advance();
        line++;
    }

    private void advance() { if (pos < input.length) pos++; }

    private boolean startsWith(String s) {
        if (pos + s.length() > input.length) return false;
        for (int i = 0; i < s.length(); i++) if ((input[pos + i] & 0xff) != s.charAt(i)) return false;
        return true;
    }

    private static boolean isAlpha(byte b) { return (b >= 'a' && b <= 'z') || (b >= 'A' && b <= 'Z'); }
    private static boolean isAlphaNum(byte b) { return isAlpha(b) || (b >= '0' && b <= '9'); }
}
