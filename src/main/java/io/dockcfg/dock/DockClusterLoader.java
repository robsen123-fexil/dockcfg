package io.dockcfg.dock;

import io.dockcfg.DockCfgException;
import io.dockcfg.cluster.DockClusterRegistry;
import io.dockcfg.toml.TomlDocument;
import io.dockcfg.toml.TomlTable;
import io.dockcfg.toml.TomlValue;

/** Loads cluster resources from TOML into a dock document. */
public final class DockClusterLoader {
    private DockClusterLoader() {}

    public static void load(DockDocument doc, TomlDocument manifest) throws DockCfgException {
        TomlValue resources = manifest.root().get("resources");
        if (resources instanceof TomlTable table) {
            DockClusterRegistry.applyResources(doc, table);
        }
    }
}
