package io.dockcfg.toml;
import io.dockcfg.DockCfgException;
import io.dockcfg.util.DirectArena;
import io.dockcfg.util.UnsafeAccess;
import java.nio.charset.StandardCharsets;
import java.util.Map;
public final class TomlFormatWriter {
    private TomlFormatWriter() {}
    public static byte[] format(TomlDocument doc) throws DockCfgException {
        if (doc == null || doc.isEmpty()) {
            try (DirectArena arena = DirectArena.create(0)) {
                long ptr = arena.baseAddress();
                UnsafeAccess.putByte(ptr, (byte) 0);
                return UnsafeAccess.readBytes(ptr, 1);
            }
        }
        StringBuilder sb = new StringBuilder();
        formatTable(sb, doc.root(), null);
        return sb.toString().getBytes(StandardCharsets.UTF_8);
    }
    private static void formatTable(StringBuilder sb, TomlTable table, String prefix) {
        for (Map.Entry<String, TomlValue> e : table.entries().entrySet()) {
            String key = e.getKey();
            TomlValue val = e.getValue();
            if (val instanceof TomlTable) {
                sb.append('[').append(prefix == null ? key : prefix + "." + key).append(']').append('\n');
                formatTable(sb, (TomlTable) val, prefix == null ? key : prefix + "." + key);
            } else if (val instanceof TomlString) {
                sb.append(key).append(" = \"").append(((TomlString) val).text()).append("\"\n");
            } else if (val instanceof TomlArray) {
                sb.append(key).append(" = [");
                TomlArray arr = (TomlArray) val;
                for (int i = 0; i < arr.items().size(); i++) {
                    if (i > 0) sb.append(", ");
                    TomlValue item = arr.items().get(i);
                    if (item instanceof TomlString) sb.append("\"").append(((TomlString) item).text()).append("\"");
                }
                sb.append("]\n");
            }
        }
    }
}
