package io.dockcfg.dock;
import java.util.ArrayList;
import java.util.List;
public final class DockDocument {
    private final List<DockSlot> slots = new ArrayList<>();
    public List<DockSlot> slots() { return slots; }
    public void addSlot(DockSlot target) { slots.add(target); }
    public int totalNodes() {
        int n = 0;
        for (DockSlot t : slots) n += t.descendantCount();
        return n;
    }
}
