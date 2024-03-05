package io.dockcfg.toml;

/** TOML integer value with original literal text. */
public final class TomlInteger extends TomlValue {
    private final long value;
    private final String literal;

    public TomlInteger(long value, String literal) {
        this.value = value;
        this.literal = literal == null ? Long.toString(value) : literal;
    }

    public TomlInteger(long value) { this(value, Long.toString(value)); }

    @Override public Kind kind() { return Kind.INTEGER; }

    public long value() { return value; }
    public String literal() { return literal; }

    public static TomlInteger parseLiteral(String txt) {
        String stripped = txt.replace("_", "");
        long val;
        if (stripped.startsWith("0x") || stripped.startsWith("0X")) {
            val = Long.parseUnsignedLong(stripped.substring(2), 16);
        } else if (stripped.startsWith("0o") || stripped.startsWith("0O")) {
            val = Long.parseLong(stripped.substring(2), 8);
        } else if (stripped.startsWith("0b") || stripped.startsWith("0B")) {
            val = Long.parseLong(stripped.substring(2), 2);
        } else {
            val = Long.parseLong(stripped);
        }
        return new TomlInteger(val, txt);
    }

    @Override public String toString() { return literal; }
}
