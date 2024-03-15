package io.dockcfg.fuzz;

import io.dockcfg.dockenv.DockenvDocument;
import io.dockcfg.dockenv.DockenvEntryStore;
import io.dockcfg.dockenv.DockenvParser;

public final class DockenvFuzzer {
    private DockenvFuzzer() {}

    public static void fuzzerTestOneInput(byte[] data) {
        try {
            DockenvDocument doc = DockenvParser.parse(data);
            for (var e : doc.entries()) {
                DockenvEntryStore.replaceValue(e, e.value() + "_touch");
            }
        } catch (Exception ignored) {
        }
    }
}
