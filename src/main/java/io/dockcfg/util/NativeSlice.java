package io.dockcfg.util;
public final class NativeSlice {
    private final long address;
    private final int length;
    public NativeSlice(long address, int length) { this.address = address; this.length = length; }
    public long address() { return address; }
    public int length() { return length; }
}
