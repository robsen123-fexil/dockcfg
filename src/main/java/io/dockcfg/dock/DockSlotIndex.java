package io.dockcfg.dock;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/** Index dock slots by normalized name for overlay lookup. */
public final class DockSlotIndex {
    private final Map<String, DockSlot> byName = new HashMap<>();

    public static DockSlotIndex build(DockDocument doc) {
        DockSlotIndex idx = new DockSlotIndex();
        for (DockSlot slot : doc.slots()) idx.register(slot);
        return idx;
    }

    private void register(DockSlot slot) {
        if (slot == null || slot.name() == null) return;
        byName.put(slot.name().toLowerCase(), slot);
        for (DockSlot child : slot.children()) register(child);
    }

    public Optional<DockSlot> find(String name) {
        if (name == null) return Optional.empty();
        return Optional.ofNullable(byName.get(name.toLowerCase()));
    }

    public int size() { return byName.size(); }
}
