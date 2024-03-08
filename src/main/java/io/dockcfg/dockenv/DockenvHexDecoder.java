package io.dockcfg.dockenv;
import io.dockcfg.util.NativeSlice;
import io.dockcfg.util.UnsafeAccess;
public final class DockenvHexDecoder {
    private DockenvHexDecoder() {}
    public static byte decodeHexByte(NativeSlice slice, int pos) {
        long base = slice.address();
        int hi = UnsafeAccess.getByte(base + pos + 1) & 0xff;
        int lo = UnsafeAccess.getByte(base + pos + 2) & 0xff;
        return (byte) ((nibble(hi) << 4) | nibble(lo));
    }
    private static int nibble(int c) {
        if (c >= '0' && c <= '9') return c - '0';
        if (c >= 'a' && c <= 'f') return c - 'a' + 10;
        if (c >= 'A' && c <= 'F') return c - 'A' + 10;
        return 0;
    }
}
