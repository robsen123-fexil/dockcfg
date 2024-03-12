package io.dockcfg.cluster;

import io.dockcfg.toml.*;

/** Shared TOML field readers for dock cluster resource types. */
public abstract class DockTableLoader {
    protected DockTableLoader() {}

    protected static String readString(TomlTable table, String key, String fallback) {
        TomlValue v = table.get(key);
        if (v instanceof TomlString s) return s.text();
        return fallback;
    }

    protected static int readInt(TomlTable table, String key, int fallback) {
        TomlValue v = table.get(key);
        if (v instanceof TomlInteger n) return (int) n.value();
        return fallback;
    }

    protected static long readLong(TomlTable table, String key, long fallback) {
        TomlValue v = table.get(key);
        if (v instanceof TomlInteger n) return n.value();
        return fallback;
    }

    protected static boolean readBool(TomlTable table, String key, boolean fallback) {
        TomlValue v = table.get(key);
        if (v instanceof TomlBoolean b) return b.value();
        return fallback;
    }

    protected static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }
}
