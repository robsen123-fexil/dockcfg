package io.dockcfg.fuzz;

import io.dockcfg.toml.TomlParser;

public final class TomlFuzzer {
    private TomlFuzzer() {}

    public static void fuzzerTestOneInput(byte[] data) {
        try {
            TomlParser.parse(data);
        } catch (Exception ignored) {
        }
    }
}
