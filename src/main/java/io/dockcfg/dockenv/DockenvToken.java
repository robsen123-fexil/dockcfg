package io.dockcfg.dockenv;

public final class DockenvToken {
    public enum Type {
        EOF, NEWLINE, COMMENT, EXPORT, PROFILE, INCLUDE,
        IDENT, EQUAL, STRING, DOLLAR, LBRACE, RBRACE, AT, HASH
    }
    public final Type type;
    public final String text;
    public final int line;
    public DockenvToken(Type type, String text, int line) {
        this.type = type; this.text = text; this.line = line;
    }
    public static DockenvToken eof() { return new DockenvToken(Type.EOF, "", 0); }
}
