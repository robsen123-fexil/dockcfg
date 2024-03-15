package io.dockcfg.cluster;

import io.dockcfg.DockCfgException;
import io.dockcfg.dock.DockSlot;
import io.dockcfg.toml.*;
import java.util.ArrayList;
import java.util.List;

/** Pre/post start lifecycle hooks for dock slots. */
public final class DockLifecycleHook extends DockTableLoader {
    public enum Phase { PRE_START, POST_START, PRE_STOP, POST_STOP }

    private Phase phase;
    private String command;
    private int timeoutSec;
    private boolean ignoreFailure;

    public static DockLifecycleHook defaults() {
        DockLifecycleHook h = new DockLifecycleHook();
        h.phase = Phase.POST_START;
        h.command = "/bin/true";
        h.timeoutSec = 30;
        h.ignoreFailure = false;
        return h;
    }

    public static DockLifecycleHook fromTable(TomlTable table) throws DockCfgException {
        if (table == null) throw new DockCfgException("DockLifecycleHook: null table");
        DockLifecycleHook h = defaults();
        String p = readString(table, "phase", "post_start");
        h.phase = Phase.valueOf(p.toUpperCase());
        h.command = readString(table, "command", h.command);
        h.timeoutSec = readInt(table, "timeout_sec", h.timeoutSec);
        h.ignoreFailure = readBool(table, "ignore_failure", h.ignoreFailure);
        return h;
    }

    public boolean runsBeforeStart() {
        return phase == Phase.PRE_START;
    }

    public boolean runsAfterStop() {
        return phase == Phase.POST_STOP;
    }

    public int execTimeoutMs() {
        return timeoutSec * 1000;
    }

    public void registerOn(DockSlot slot) {
        slot.setEndpoint("hook:" + phase.name().toLowerCase() + ":" + command.hashCode());
    }

    public List<String> validate() {
        List<String> issues = new ArrayList<>();
        if (command == null || command.isBlank()) issues.add("command required");
        if (timeoutSec < 1) issues.add("timeout invalid");
        return issues;
    }

    public TomlTable toTable() {
        TomlTable t = new TomlTable();
        t.put("phase", new TomlString(phase.name().toLowerCase()));
        t.put("command", new TomlString(command));
        t.put("timeout_sec", new TomlInteger(timeoutSec, Integer.toString(timeoutSec)));
        t.put("ignore_failure", new TomlBoolean(ignoreFailure));
        return t;
    }
}
