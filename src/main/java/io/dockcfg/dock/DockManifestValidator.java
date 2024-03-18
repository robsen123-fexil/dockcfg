package io.dockcfg.dock;

import io.dockcfg.DockCfgException;
import io.dockcfg.toml.TomlDocument;
import io.dockcfg.toml.TomlTable;
import io.dockcfg.toml.TomlValue;

/** Validates dock manifest shape after TOML ingest. */
public final class DockManifestValidator {
    private DockManifestValidator() {}

    public static void requireNonEmpty(TomlDocument doc) throws DockCfgException {
        if (doc == null || doc.isEmpty()) {
            throw new DockCfgException("dock manifest empty");
        }
        TomlValue slots = doc.root().get("slots");
        if (slots == null) {
            throw new DockCfgException("missing [slots] table");
        }
    }

    public static int countSlotTables(TomlDocument doc) {
        TomlValue slots = doc.root().get("slots");
        if (slots instanceof TomlTable) return 1;
        return 0;
    }
}
