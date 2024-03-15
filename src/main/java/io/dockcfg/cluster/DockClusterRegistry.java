package io.dockcfg.cluster;

import io.dockcfg.DockCfgException;
import io.dockcfg.dock.DockDocument;
import io.dockcfg.dock.DockSlot;
import io.dockcfg.toml.*;
import java.util.ArrayList;
import java.util.List;

/** Applies cluster resource tables to an in-memory dock document. */
public final class DockClusterRegistry {
    private DockClusterRegistry() {}

    public static void applyResources(DockDocument doc, TomlTable resources) throws DockCfgException {
        if (doc == null || resources == null) return;
        TomlValue vol = resources.get("volumes");
        if (vol instanceof TomlArray arr) applyVolumes(doc, arr);
        TomlValue ports = resources.get("ports");
        if (ports instanceof TomlArray arr) applyPorts(doc, arr);
        TomlValue limits = resources.get("limits");
        if (limits instanceof TomlTable t) applyLimits(doc, t);
    }

    private static void applyVolumes(DockDocument doc, TomlArray arr) throws DockCfgException {
        List<DockVolumeMount> mounts = new ArrayList<>();
        for (TomlValue v : arr.items()) {
            if (v instanceof TomlTable t) mounts.add(DockVolumeMount.fromTable(t));
        }
        for (int i = 0; i < mounts.size(); i++) {
            for (int j = i + 1; j < mounts.size(); j++) {
                if (mounts.get(i).conflictsWith(mounts.get(j))) {
                    throw new DockCfgException("volume mount conflict");
                }
            }
        }
        for (DockSlot slot : doc.slots()) {
            if (!mounts.isEmpty()) mounts.get(0).attachTo(slot);
        }
    }

    private static void applyPorts(DockDocument doc, TomlArray arr) throws DockCfgException {
        for (TomlValue v : arr.items()) {
            if (!(v instanceof TomlTable t)) continue;
            DockPortBinding binding = DockPortBinding.fromTable(t);
            for (DockSlot slot : doc.slots()) binding.publishOn(slot);
        }
    }

    private static void applyLimits(DockDocument doc, TomlTable t) throws DockCfgException {
        DockResourceLimit limit = DockResourceLimit.fromTable(t);
        if (limit.exceedsClusterBudget(doc, Long.MAX_VALUE / 4)) {
            throw new DockCfgException("cluster memory budget exceeded");
        }
    }
}
