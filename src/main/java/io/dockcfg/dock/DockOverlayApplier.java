package io.dockcfg.dock;
import io.dockcfg.dockenv.DockenvDocument;
import io.dockcfg.dockenv.DockenvEntry;
public final class DockOverlayApplier {
    private DockOverlayApplier() {}
    public static void apply(DockDocument doc, DockenvDocument overlay) {
        for (DockenvEntry entry : overlay.entries()) {
            String key = entry.key();
            if (key.startsWith("DOCK_SLOT_")) {
                String name = key.substring("DOCK_SLOT_".length()).toLowerCase();
                for (DockSlot t : doc.slots()) {
                    if (t.name().equalsIgnoreCase(name)) t.setEndpoint(entry.value());
                }
            }
        }
    }
}
