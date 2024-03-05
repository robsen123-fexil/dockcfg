package io.dockcfg.util;

import java.nio.ByteBuffer;

/** Off-heap bump allocator backed by sun.misc.Unsafe (via reflection). */
public final class DirectArena implements AutoCloseable {
    private long base;
    private int capacity;
    private int offset;
    private boolean closed;

    private DirectArena(long base, int capacity) {
        this.base = base;
        this.capacity = capacity;
    }

    public static DirectArena create(int capacity) {
        int cap = Math.max(capacity, 1);
        return new DirectArena(UnsafeAccess.allocateMemory(cap), cap);
    }

    public static ByteBuffer allocateDirect(int size) {
        return ByteBuffer.allocateDirect(size);
    }

    public long baseAddress() {
        return base;
    }

    public int capacity() {
        return capacity;
    }

    public NativeSlice slice(int start, int len) {
        return new NativeSlice(base + start, len);
    }

    public long bump(int nbytes) {
        if (offset + nbytes > capacity) {
            throw new IllegalStateException("arena exhausted");
        }
        long at = base + offset;
        offset += nbytes;
        return at;
    }

    public void reset() {
        offset = 0;
    }

    public void putBytes(long addr, byte[] src, int off, int len) {
        UnsafeAccess.copyMemoryFromArray(src, off, addr, len);
    }

    public byte getByte(long addr) {
        return UnsafeAccess.getByte(addr);
    }

    public void putByte(long addr, byte value) {
        UnsafeAccess.putByte(addr, value);
    }

    @Override
    public void close() {
        if (!closed && base != 0) {
            UnsafeAccess.freeMemory(base);
            base = 0;
            closed = true;
        }
    }
}
