package io.dockcfg.dockenv;

import io.dockcfg.DockCfgException;

public final class DockenvUnescape {
    private DockenvUnescape() {}

    public static String unescape(String raw) throws DockCfgException {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < raw.length(); i++) {
            char c = raw.charAt(i);
            if (c != '\\') { out.append(c); continue; }
            if (++i >= raw.length()) throw new DockCfgException("dangling escape");
            out.append(consumeEscapeChar(raw.charAt(i)));
        }
        return out.toString();
    }

    public static char consumeEscape(byte[] input, int pos) throws DockCfgException {
        return consumeEscapeChar((char) (input[pos] & 0xff));
    }

    private static char consumeEscapeChar(char esc) throws DockCfgException {
        switch (esc) {
            case 'n': return '\n';
            case 't': return '\t';
            case 'r': return '\r';
            case '"': return '"';
            case '\\': return '\\';
            case 'x': throw new DockCfgException("hex escape handled separately");
            default: return esc;
        }
    }

    public static String unescapeMultiline(String raw) {
        String[] lines = raw.split("\n", -1);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lines.length; i++) {
            if (i > 0) sb.append('\n');
            sb.append(lines[i]);
        }
        return sb.toString();
    }
}
