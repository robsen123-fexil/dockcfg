package io.dockcfg.toml;

import io.dockcfg.DockCfgException;

/** Unescape TOML basic and multiline string content. */
public final class TomlStringUnescape {
    private TomlStringUnescape() {}

    public static String unescapeBasic(String raw) throws DockCfgException {
        StringBuilder out = new StringBuilder(raw.length());
        for (int i = 0; i < raw.length(); i++) {
            char c = raw.charAt(i);
            if (c != '\\') { out.append(c); continue; }
            if (++i >= raw.length()) throw new DockCfgException("dangling escape");
            char esc = raw.charAt(i);
            switch (esc) {
                case 'b': out.append('\b'); break;
                case 't': out.append('\t'); break;
                case 'n': out.append('\n'); break;
                case 'f': out.append('\f'); break;
                case 'r': out.append('\r'); break;
                case '"': out.append('"'); break;
                case '\\': out.append('\\'); break;
                case 'u': out.append(readHexChar(raw, i + 1, 4)); i += 4; break;
                case 'U': out.append(readHexChar(raw, i + 1, 8)); i += 8; break;
                default: out.append(esc); break;
            }
        }
        return out.toString();
    }

    public static char readUnicode(TomlLexer lex, int digits) throws DockCfgException {
        StringBuilder hex = new StringBuilder();
        for (int i = 0; i < digits; i++) {
            byte b = lex.current();
            if (!isHex(b)) throw new DockCfgException("bad unicode escape");
            hex.append((char) b);
            lex.advance();
        }
        return (char) Integer.parseInt(hex.toString(), 16);
    }

    private static char readHexChar(String raw, int start, int digits) throws DockCfgException {
        if (start + digits > raw.length()) throw new DockCfgException("short unicode escape");
        return (char) Integer.parseInt(raw.substring(start, start + digits), 16);
    }

    private static boolean isHex(byte b) {
        return (b >= '0' && b <= '9') || (b >= 'a' && b <= 'f') || (b >= 'A' && b <= 'F');
    }

    public static String trimMultilineIndent(String text) {
        String[] lines = text.split("\n", -1);
        if (lines.length == 0) return text;
        int minIndent = Integer.MAX_VALUE;
        for (int i = 1; i < lines.length; i++) {
            String line = lines[i];
            if (line.isEmpty()) continue;
            int indent = 0;
            while (indent < line.length() && line.charAt(indent) == ' ') indent++;
            minIndent = Math.min(minIndent, indent);
        }
        if (minIndent == Integer.MAX_VALUE) minIndent = 0;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lines.length; i++) {
            if (i > 0) sb.append('\n');
            String line = lines[i];
            if (i > 0 && line.length() >= minIndent) sb.append(line.substring(minIndent));
            else sb.append(line);
        }
        return sb.toString();
    }
}
