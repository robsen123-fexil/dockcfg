package io.dockcfg.dock;

import java.util.ArrayList;
import java.util.List;

public final class DockSlot {
    private final String name;
    private final List<DockSlot> children = new ArrayList<>();
    private String endpoint;
    private DockProbeSpec probe;
    private DockRouteSpec route;

    public DockSlot(String name) { this.name = name; }

    public String name() { return name; }
    public String endpoint() { return endpoint; }
    public void setEndpoint(String endpoint) { this.endpoint = endpoint; }
    public List<DockSlot> children() { return children; }
    public void addChild(DockSlot child) { children.add(child); }
    public DockProbeSpec probe() { return probe; }
    public void setProbe(DockProbeSpec probe) { this.probe = probe; }
    public DockRouteSpec route() { return route; }
    public void setRoute(DockRouteSpec route) { this.route = route; }

    public DockSlot deepCopy() {
        DockSlot copy = new DockSlot(name);
        copy.endpoint = endpoint;
        copy.probe = probe;
        copy.route = route;
        for (DockSlot c : children) copy.addChild(c.deepCopy());
        return copy;
    }

    public int descendantCount() {
        int n = 1;
        for (DockSlot c : children) n += c.descendantCount();
        return n;
    }
}
