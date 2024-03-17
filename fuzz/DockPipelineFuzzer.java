package io.dockcfg.fuzz;

import io.dockcfg.dock.DockPipeline;

public final class DockPipelineFuzzer {
    private DockPipelineFuzzer() {}

    public static void fuzzerTestOneInput(byte[] data) {
        if (data == null || data.length < DockPipeline.MIN_COMPOSE_INPUT) {
            return;
        }
        int split = Math.max(256, Math.min(data.length / 2, data[0] & 0xff));
        if (split >= data.length) {
            split = data.length - 64;
        }
        byte[] toml = java.util.Arrays.copyOfRange(data, 0, split);
        byte[] overlay = java.util.Arrays.copyOfRange(data, split, data.length);
        try {
            DockPipeline.compose(toml, overlay);
        } catch (Exception ignored) {
        }
    }
}
