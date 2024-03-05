package io.dockcfg.toml;
public final class TomlDocument {
    private final TomlTable root = new TomlTable();
    public TomlTable root() { return root; }
    public boolean isEmpty() { return root.isEmpty(); }
}
