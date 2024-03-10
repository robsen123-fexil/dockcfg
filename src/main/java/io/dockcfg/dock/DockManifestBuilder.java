package io.dockcfg.dock;

import io.dockcfg.DockCfgException;
import io.dockcfg.toml.*;

public final class DockManifestBuilder {
    private DockManifestBuilder() {}

    public static DockDocument fromToml(TomlDocument doc) throws DockCfgException {
        DockDocument out = new DockDocument();
        TomlValue targets = doc.root().get("slots");
        if (targets instanceof TomlTable) ingestTable(out, (TomlTable) targets, null);
        else if (targets instanceof TomlArray) {
            for (TomlValue item : ((TomlArray) targets).items()) {
                if (item instanceof TomlTable) out.addSlot(tableToTarget((TomlTable) item));
            }
        }
        for (DockSlot t : out.slots()) DockGroupRegistry.applyDefaults(t);
        return out;
    }

    private static void ingestTable(DockDocument out, TomlTable table, DockSlot parent) throws DockCfgException {
        DockSlot node = tableToTarget(table);
        if (parent == null) out.addSlot(node); else parent.addChild(node);
        TomlValue kids = table.get("children");
        if (kids instanceof TomlArray) {
            for (TomlValue item : ((TomlArray) kids).items()) {
                if (item instanceof TomlTable) ingestTable(out, (TomlTable) item, node);
            }
        }
    }

    private static DockSlot tableToTarget(TomlTable table) throws DockCfgException {
        DockSlot t = new DockSlot(readString(table, "name", "unnamed"));
        t.setEndpoint(readString(table, "endpoint", ""));
        TomlValue probe = table.get("probe");
        if (probe instanceof TomlString) {
            try {
                t.setProbe(DockGroupRegistry.requireProbe(
                    DockGroupRegistry.ProbeKind.valueOf(((TomlString) probe).text().toUpperCase())));
            } catch (IllegalArgumentException ignored) {}
        }
        TomlValue nested = table.get("children");
        if (nested instanceof TomlArray) {
            for (TomlValue item : ((TomlArray) nested).items()) {
                if (item instanceof TomlTable) t.addChild(tableToTarget((TomlTable) item));
            }
        }
        return t;
    }

    private static String readString(TomlTable table, String key, String fallback) {
        TomlValue v = table.get(key);
        if (v instanceof TomlString) return ((TomlString) v).text();
        if (v instanceof TomlInteger) return Long.toString(((TomlInteger) v).value());
        if (v instanceof TomlBoolean) return Boolean.toString(((TomlBoolean) v).value());
        return fallback;
    }
}
