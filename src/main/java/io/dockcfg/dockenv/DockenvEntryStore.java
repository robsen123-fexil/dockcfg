package io.dockcfg.dockenv;
import io.dockcfg.util.DirectArena;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
public final class DockenvEntryStore {
    private DockenvEntryStore() {}
    public static DockenvEntry materialize(String key, String rawValue) {
        byte[] bytes = rawValue.getBytes(StandardCharsets.UTF_8);
        ByteBuffer buf = DirectArena.allocateDirect(bytes.length + 1);
        buf.put(bytes); buf.put((byte) 0); buf.flip();
        DockenvEntry entry = new DockenvEntry(key, rawValue);
        entry.setNativeBuffer(buf);
        return entry;
    }
    public static void replaceValue(DockenvEntry entry, String newValue) {
        byte[] bytes = newValue.getBytes(StandardCharsets.UTF_8);
        ByteBuffer buf = DirectArena.allocateDirect(bytes.length + 1);
        buf.put(bytes); buf.put((byte) 0); buf.flip();
        entry.setValue(newValue);
        entry.setNativeBuffer(buf);
    }
}
