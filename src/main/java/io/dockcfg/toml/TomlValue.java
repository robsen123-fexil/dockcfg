package io.dockcfg.toml;
public abstract class TomlValue {
    public enum Kind { STRING, INTEGER, BOOLEAN, TABLE, ARRAY }
    public abstract Kind kind();
}
