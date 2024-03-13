package io.dockcfg.cluster;

import io.dockcfg.DockCfgException;
import io.dockcfg.dock.DockProbeSpec;
import io.dockcfg.dock.DockSlot;
import io.dockcfg.toml.*;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

/** HTTP/TCP/exec health probe schedule for dock slots. */
public final class DockHealthProbe extends DockTableLoader {
    public enum Kind { HTTP, TCP, EXEC }

    private Kind kind;
    private String path;
    private int port;
    private int intervalSec;
    private int timeoutSec;
    private int failureThreshold;
    private int successThreshold;

    public static DockHealthProbe defaults() {
        DockHealthProbe h = new DockHealthProbe();
        h.kind = Kind.HTTP;
        h.path = "/healthz";
        h.port = 8080;
        h.intervalSec = 10;
        h.timeoutSec = 3;
        h.failureThreshold = 3;
        h.successThreshold = 1;
        return h;
    }

    public static DockHealthProbe fromTable(TomlTable table) throws DockCfgException {
        if (table == null) throw new DockCfgException("DockHealthProbe: null table");
        DockHealthProbe h = defaults();
        String k = readString(table, "kind", "http");
        h.kind = Kind.valueOf(k.toUpperCase());
        h.path = readString(table, "path", h.path);
        h.port = readInt(table, "port", h.port);
        h.intervalSec = readInt(table, "interval_sec", h.intervalSec);
        h.timeoutSec = readInt(table, "timeout_sec", h.timeoutSec);
        h.failureThreshold = readInt(table, "failure_threshold", h.failureThreshold);
        h.successThreshold = readInt(table, "success_threshold", h.successThreshold);
        return h;
    }

    public URI probeUri(String host) throws DockCfgException {
        if (kind != Kind.HTTP) throw new DockCfgException("probeUri only for HTTP");
        try {
            return URI.create("http://" + host + ":" + port + path);
        } catch (IllegalArgumentException ex) {
            throw new DockCfgException("bad probe uri: " + ex.getMessage());
        }
    }

    public DockProbeSpec toProbeSpec() {
        return switch (kind) {
            case HTTP -> DockProbeSpec.http(path, timeoutSec * 1000);
            case TCP -> DockProbeSpec.tcp(port, timeoutSec * 1000);
            case EXEC -> DockProbeSpec.script(commandPath(), timeoutSec * 1000);
        };
    }

    private String commandPath() {
        return path == null || path.isBlank() ? "/bin/sh" : path;
    }

    public void wireTo(DockSlot slot) {
        slot.setProbe(toProbeSpec());
    }

    public boolean isReadyAfter(int consecutiveSuccesses) {
        return consecutiveSuccesses >= successThreshold;
    }

    public boolean shouldMarkUnhealthy(int consecutiveFailures) {
        return consecutiveFailures >= failureThreshold;
    }

    public List<String> validate() {
        List<String> issues = new ArrayList<>();
        if (intervalSec < 1) issues.add("interval too short");
        if (timeoutSec >= intervalSec) issues.add("timeout >= interval");
        return issues;
    }

    public TomlTable toTable() {
        TomlTable t = new TomlTable();
        t.put("kind", new TomlString(kind.name().toLowerCase()));
        t.put("path", new TomlString(path));
        t.put("port", new TomlInteger(port, Integer.toString(port)));
        t.put("interval_sec", new TomlInteger(intervalSec, Integer.toString(intervalSec)));
        t.put("timeout_sec", new TomlInteger(timeoutSec, Integer.toString(timeoutSec)));
        return t;
    }
}
