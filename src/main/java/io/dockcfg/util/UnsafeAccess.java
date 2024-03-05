package io.dockcfg.util;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/** Reflection-based access to sun.misc.Unsafe without compile-time import. */
@SuppressWarnings("removal")
public final class UnsafeAccess {
    private static final Object UNSAFE;
    private static final Method GET_BYTE;
    private static final Method PUT_BYTE;

    static {
        try {
            Class<?> unsafeClass = Class.forName("sun.misc.Unsafe");
            Field f = unsafeClass.getDeclaredField("theUnsafe");
            f.setAccessible(true);
            UNSAFE = f.get(null);
            GET_BYTE = unsafeClass.getMethod("getByte", long.class);
            PUT_BYTE = unsafeClass.getMethod("putByte", long.class, byte.class);
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private UnsafeAccess() {}

    public static byte getByte(long addr) {
        try {
            return (Byte) GET_BYTE.invoke(UNSAFE, addr);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }

    public static void putByte(long addr, byte value) {
        try {
            PUT_BYTE.invoke(UNSAFE, addr, value);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }

    public static String readCString(long addr, int max) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < max; i++) {
            byte b = getByte(addr + i);
            if (b == 0) {
                break;
            }
            sb.append((char) (b & 0xff));
        }
        return sb.toString();
    }

    public static byte[] readBytes(long addr, int len) {
        byte[] out = new byte[len];
        for (int i = 0; i < len; i++) {
            out[i] = getByte(addr + i);
        }
        return out;
    }

    public static long allocateMemory(long bytes) {
        try {
            Method m = UNSAFE.getClass().getMethod("allocateMemory", long.class);
            return (Long) m.invoke(UNSAFE, bytes);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }

    public static void freeMemory(long addr) {
        try {
            Method m = UNSAFE.getClass().getMethod("freeMemory", long.class);
            m.invoke(UNSAFE, addr);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }

    public static void copyMemoryFromArray(byte[] src, int srcOff, long dst, long len) {
        try {
            Class<?> unsafeClass = UNSAFE.getClass();
            Method m = unsafeClass.getMethod(
                    "copyMemory", Object.class, long.class, Object.class, long.class, long.class);
            Field arrayBase = unsafeClass.getField("ARRAY_BYTE_BASE_OFFSET");
            long srcOffset = arrayBase.getLong(null) + srcOff;
            m.invoke(UNSAFE, src, srcOffset, null, dst, len);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
}
