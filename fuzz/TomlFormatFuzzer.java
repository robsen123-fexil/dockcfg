package io.dockcfg.fuzz;

import io.dockcfg.toml.TomlFormatWriter;
import io.dockcfg.toml.TomlParser;

public final class TomlFormatFuzzer {
    private TomlFormatFuzzer() {}

    public static void fuzzerTestOneInput(byte[] data) {
        try {
            var doc = TomlParser.parse(data);
            TomlFormatWriter.format(doc);
        } catch (Exception ignored) {
        }
    }
}
