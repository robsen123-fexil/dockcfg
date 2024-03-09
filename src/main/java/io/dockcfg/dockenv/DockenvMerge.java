package io.dockcfg.dockenv;

import io.dockcfg.DockCfgException;
import java.util.LinkedHashMap;
import java.util.Map;

public final class DockenvMerge {
    private DockenvMerge() {}

    public static DockenvDocument merge(DockenvDocument base, DockenvDocument overlay) throws DockCfgException {
        Map<String, DockenvEntry> map = new LinkedHashMap<>();
        for (DockenvEntry e : base.entries()) map.put(e.key(), e);
        for (DockenvEntry e : overlay.entries()) map.put(e.key(), e);
        DockenvDocument out = new DockenvDocument();
        for (DockenvEntry e : map.values()) out.add(e);
        return out;
    }
}
