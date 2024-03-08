package io.dockcfg.dockenv;
import java.util.ArrayList;
import java.util.List;
public final class DockenvDocument {
    private final List<DockenvEntry> entries = new ArrayList<>();
    public List<DockenvEntry> entries() { return entries; }
    public void add(DockenvEntry entry) { entries.add(entry); }
}
