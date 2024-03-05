package io.dockcfg.toml;
import java.util.LinkedHashMap;
import java.util.Map;
public final class TomlTable extends TomlValue {
    private final Map<String, TomlValue> entries = new LinkedHashMap<>();
    @Override public Kind kind() { return Kind.TABLE; }
    public Map<String, TomlValue> entries() { return entries; }
    public void put(String key, TomlValue value) { entries.put(key, value); }
    public TomlValue get(String key) { return entries.get(key); }
    public boolean isEmpty() { return entries.isEmpty(); }
}
