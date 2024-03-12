package io.dockcfg.dock;

import io.dockcfg.DockCfgException;

public final class DockMerge {
    private DockMerge() {}

    public static DockDocument merge(DockDocument base, DockDocument overlay) throws DockCfgException {
        DockDocument out = new DockDocument();
        for (DockSlot t : base.slots()) out.addSlot(t.deepCopy());
        for (DockSlot t : overlay.slots()) mergeTarget(out, t);
        return out;
    }

    private static void mergeTarget(DockDocument doc, DockSlot incoming) {
        for (DockSlot existing : doc.slots()) {
            if (existing.name().equals(incoming.name())) {
                if (incoming.endpoint() != null) existing.setEndpoint(incoming.endpoint());
                for (DockSlot child : incoming.children()) mergeChild(existing, child);
                return;
            }
        }
        doc.addSlot(incoming.deepCopy());
    }

    private static void mergeChild(DockSlot parent, DockSlot incoming) {
        for (DockSlot existing : parent.children()) {
            if (existing.name().equals(incoming.name())) {
                if (incoming.endpoint() != null) existing.setEndpoint(incoming.endpoint());
                return;
            }
        }
        parent.addChild(incoming.deepCopy());
    }
}
