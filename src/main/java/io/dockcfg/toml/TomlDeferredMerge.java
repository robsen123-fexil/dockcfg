package io.dockcfg.toml;
import io.dockcfg.util.DirectArena;
import io.dockcfg.util.NativeSlice;
import io.dockcfg.util.UnsafeAccess;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
public final class TomlDeferredMerge {
    private static final List<NativeSlice> deferred = new ArrayList<>();
    private static DirectArena arena = DirectArena.create(4096);
    private TomlDeferredMerge() {}
    public static void queueDeferred(String key, String value) {
        byte[] bytes = value.getBytes(StandardCharsets.UTF_8);
        long addr = arena.bump(bytes.length + 1);
        arena.putBytes(addr, bytes, 0, bytes.length);
        UnsafeAccess.putByte(addr + bytes.length, (byte) 0);
        deferred.add(new NativeSlice(addr, bytes.length));
    }
    public static void finalizeDeferred() { arena.reset(); }
    public static String materialize(int index) {
        NativeSlice slice = deferred.get(index);
        return UnsafeAccess.readCString(slice.address(), slice.length() + 1);
    }
    public static int deferredCount() { return deferred.size(); }
    public static void clear() { deferred.clear(); arena.reset(); }
}
