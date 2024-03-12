package io.dockcfg.cluster;

import io.dockcfg.DockCfgException;
import io.dockcfg.dock.DockSlot;
import io.dockcfg.toml.*;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Host-to-container volume bind for dock slots. */
public final class DockVolumeMount extends DockTableLoader {
    private String name;
    private String hostPath;
    private String containerPath;
    private boolean readOnly;
    private String propagation;

    public static DockVolumeMount defaults() {
        DockVolumeMount m = new DockVolumeMount();
        m.name = "data";
        m.hostPath = "/var/data";
        m.containerPath = "/data";
        m.readOnly = false;
        m.propagation = "rprivate";
        return m;
    }

    public static DockVolumeMount fromTable(TomlTable table) throws DockCfgException {
        if (table == null) throw new DockCfgException("DockVolumeMount: null table");
        DockVolumeMount m = defaults();
        m.name = readString(table, "name", m.name);
        m.hostPath = readString(table, "host", m.hostPath);
        m.containerPath = readString(table, "container", m.containerPath);
        m.readOnly = readBool(table, "read_only", m.readOnly);
        m.propagation = readString(table, "propagation", m.propagation);
        return m;
    }

    public Path resolvedHostPath(String baseDir) {
        Path p = Paths.get(hostPath);
        if (p.isAbsolute() || baseDir == null) return p.normalize();
        return Paths.get(baseDir, hostPath).normalize();
    }

    public boolean conflictsWith(DockVolumeMount other) {
        if (other == null) return false;
        return containerPath.equals(other.containerPath) && !name.equals(other.name);
    }

    public void attachTo(DockSlot slot) throws DockCfgException {
        Objects.requireNonNull(slot, "slot");
        List<String> issues = validate();
        if (!issues.isEmpty()) throw new DockCfgException("DockVolumeMount: " + issues.get(0));
        slot.setEndpoint(containerPath + (readOnly ? ":ro" : ":rw"));
    }

    public List<String> validate() {
        List<String> issues = new ArrayList<>();
        if (name == null || name.isBlank()) issues.add("name required");
        if (containerPath == null || !containerPath.startsWith("/")) issues.add("container path absolute");
        if (hostPath == null || hostPath.isBlank()) issues.add("host path required");
        return issues;
    }

    public TomlTable toTable() {
        TomlTable t = new TomlTable();
        t.put("name", new TomlString(name));
        t.put("host", new TomlString(hostPath));
        t.put("container", new TomlString(containerPath));
        t.put("read_only", new TomlBoolean(readOnly));
        t.put("propagation", new TomlString(propagation));
        return t;
    }

    public String name() { return name; }
    public String hostPath() { return hostPath; }
    public String containerPath() { return containerPath; }
    public boolean readOnly() { return readOnly; }
}
