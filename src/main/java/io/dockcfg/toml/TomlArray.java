package io.dockcfg.toml;
import java.util.ArrayList;
import java.util.List;
public final class TomlArray extends TomlValue {
    private final List<TomlValue> items = new ArrayList<>();
    @Override public Kind kind() { return Kind.ARRAY; }
    public List<TomlValue> items() { return items; }
    public void add(TomlValue v) { items.add(v); }
}
