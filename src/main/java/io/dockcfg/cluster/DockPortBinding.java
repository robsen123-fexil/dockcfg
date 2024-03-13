package io.dockcfg.cluster;

import io.dockcfg.DockCfgException;
import io.dockcfg.dock.DockSlot;
import io.dockcfg.toml.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Published port mapping for dock slots. */
public final class DockPortBinding extends DockTableLoader {
    public enum Protocol { TCP, UDP, SCTP }

    private int hostPort;
    private int containerPort;
    private Protocol protocol;
    private String hostIp;

    public static DockPortBinding defaults() {
        DockPortBinding b = new DockPortBinding();
        b.hostPort = 0;
        b.containerPort = 8080;
        b.protocol = Protocol.TCP;
        b.hostIp = "0.0.0.0";
        return b;
    }

    public static DockPortBinding fromTable(TomlTable table) throws DockCfgException {
        if (table == null) throw new DockCfgException("DockPortBinding: null table");
        DockPortBinding b = defaults();
        b.hostPort = readInt(table, "host", b.hostPort);
        b.containerPort = readInt(table, "container", b.containerPort);
        String proto = readString(table, "protocol", "tcp");
        b.protocol = Protocol.valueOf(proto.toUpperCase(Locale.ROOT));
        b.hostIp = readString(table, "host_ip", b.hostIp);
        return b;
    }

    public String bindingKey() {
        return hostIp + ":" + (hostPort > 0 ? hostPort : containerPort) + "/" + protocol.name().toLowerCase();
    }

    public boolean overlaps(DockPortBinding other) {
        if (other == null || protocol != other.protocol) return false;
        int hp = hostPort > 0 ? hostPort : containerPort;
        int op = other.hostPort > 0 ? other.hostPort : other.containerPort;
        return hp == op && hostIp.equals(other.hostIp);
    }

    public void publishOn(DockSlot slot) {
        slot.setEndpoint(bindingKey());
    }

    public List<String> validate() {
        List<String> issues = new ArrayList<>();
        if (containerPort < 1 || containerPort > 65535) issues.add("container port invalid");
        if (hostPort != 0 && (hostPort < 1 || hostPort > 65535)) issues.add("host port invalid");
        return issues;
    }

    public TomlTable toTable() {
        TomlTable t = new TomlTable();
        t.put("host", new TomlInteger(hostPort, Integer.toString(hostPort)));
        t.put("container", new TomlInteger(containerPort, Integer.toString(containerPort)));
        t.put("protocol", new TomlString(protocol.name().toLowerCase()));
        t.put("host_ip", new TomlString(hostIp));
        return t;
    }
}
