package io.dockcfg.toml;
public final class TomlString extends TomlValue {
    private final String text;
    public TomlString(String text) { this.text = text == null ? "" : text; }
    @Override public Kind kind() { return Kind.STRING; }
    public String text() { return text; }
}
