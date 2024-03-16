package io.dockcfg.fuzz;

import io.dockcfg.toml.TomlMergeEngine;
import io.dockcfg.toml.TomlParser;

public final class TomlMergeFuzzer {
    private TomlMergeFuzzer() {}

    public static void fuzzerTestOneInput(byte[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        int split = data[0] & 0xff;
        if (split >= data.length) {
            split = data.length / 2;
        }
        try {
            var base = TomlParser.parse(java.util.Arrays.copyOfRange(data, 1, split));
            var overlay = TomlParser.parse(java.util.Arrays.copyOfRange(data, split, data.length));
            TomlMergeEngine.merge(base, overlay);
        } catch (Exception ignored) {
        }
    }
}
