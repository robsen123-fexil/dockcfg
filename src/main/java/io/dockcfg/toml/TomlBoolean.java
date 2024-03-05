package io.dockcfg.toml;

/** TOML boolean value. */
public final class TomlBoolean extends TomlValue {
    private final boolean value;

    public TomlBoolean(boolean value) { this.value = value; }

    @Override public Kind kind() { return Kind.BOOLEAN; }

    public boolean value() { return value; }

    public static TomlBoolean parse(String txt) {
        return new TomlBoolean("true".equals(txt));
    }

    @Override public String toString() { return value ? "true" : "false"; }
}
