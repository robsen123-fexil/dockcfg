package io.dockcfg.cluster;

import io.dockcfg.DockCfgException;
import io.dockcfg.dock.DockDocument;
import io.dockcfg.toml.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Network namespace and DNS policy for dock stacks. */
public final class DockNetworkPolicy extends DockTableLoader {
    private String networkMode;
    private String dnsServer;
    private final Set<String> aliases = new HashSet<>();
    private boolean internalOnly;
    private int mtu;

    public static DockNetworkPolicy defaults() {
        DockNetworkPolicy n = new DockNetworkPolicy();
        n.networkMode = "bridge";
        n.dnsServer = "127.0.0.11";
        n.internalOnly = false;
        n.mtu = 1500;
        return n;
    }

    public static DockNetworkPolicy fromTable(TomlTable table) throws DockCfgException {
        if (table == null) throw new DockCfgException("DockNetworkPolicy: null table");
        DockNetworkPolicy n = defaults();
        n.networkMode = readString(table, "mode", n.networkMode);
        n.dnsServer = readString(table, "dns", n.dnsServer);
        n.internalOnly = readBool(table, "internal", n.internalOnly);
        n.mtu = readInt(table, "mtu", n.mtu);
        TomlValue aliasVal = table.get("aliases");
        if (aliasVal instanceof TomlArray arr) {
            for (TomlValue item : arr.items()) {
                if (item instanceof TomlString s) n.aliases.add(s.text());
            }
        }
        return n;
    }

    public boolean allowsIngress(DockDocument doc) {
        if (internalOnly) return false;
        return !"none".equalsIgnoreCase(networkMode);
    }

    public String resolveAlias(String name) {
        if (aliases.contains(name)) return name + ".dock.local";
        return name;
    }

    public int effectiveMtu(int hostMtu) {
        return mtu > 0 ? Math.min(mtu, hostMtu) : hostMtu;
    }

    public List<String> validate() {
        List<String> issues = new ArrayList<>();
        if (networkMode == null || networkMode.isBlank()) issues.add("mode required");
        if (mtu < 68 || mtu > 9000) issues.add("mtu out of range");
        return issues;
    }

    public TomlTable toTable() {
        TomlTable t = new TomlTable();
        t.put("mode", new TomlString(networkMode));
        t.put("dns", new TomlString(dnsServer));
        t.put("internal", new TomlBoolean(internalOnly));
        t.put("mtu", new TomlInteger(mtu, Integer.toString(mtu)));
        TomlArray arr = new TomlArray();
        for (String a : aliases) arr.add(new TomlString(a));
        t.put("aliases", arr);
        return t;
    }
}
