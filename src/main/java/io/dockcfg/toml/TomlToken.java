package io.dockcfg.toml;

/** Lexical token produced by {@link TomlLexer}. */
public final class TomlToken {
    public enum Type {
        EOF, NEWLINE, COMMENT,
        LBRACKET, RBRACKET, LBRACE, RBRACE,
        EQUAL, COMMA, DOT,
        STRING, BASIC_STRING, LITERAL_STRING, MULTILINE_BASIC, MULTILINE_LITERAL,
        INTEGER, FLOAT, BOOLEAN, DATE, TIME, DATETIME,
        IDENT, BARE_KEY,
        DOUBLE_LBRACKET, DOUBLE_RBRACKET,
        ERROR
    }

    public final Type type;
    public final String text;
    public final int line;
    public final int column;
    public final long intValue;
    public final boolean boolValue;

    public TomlToken(Type type, String text, int line, int column) {
        this(type, text, line, column, 0L, false);
    }

    public TomlToken(Type type, String text, int line, int column, long intValue, boolean boolValue) {
        this.type = type;
        this.text = text;
        this.line = line;
        this.column = column;
        this.intValue = intValue;
        this.boolValue = boolValue;
    }

    public static TomlToken eof(int line, int col) {
        return new TomlToken(Type.EOF, "", line, col);
    }

    @Override public String toString() {
        return type + "@" + line + ":" + column + "(" + text + ")";
    }
}
