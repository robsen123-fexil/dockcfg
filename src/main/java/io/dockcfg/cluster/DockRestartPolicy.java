package io.dockcfg.cluster;

import io.dockcfg.DockCfgException;
import io.dockcfg.dock.DockSlot;
import io.dockcfg.toml.*;
import java.util.ArrayList;
import java.util.List;

/** Restart/backoff policy for failed dock slots. */
public final class DockRestartPolicy extends DockTableLoader {
    public enum Mode { NO, ON_FAILURE, ALWAYS, UNLESS_STOPPED }

    private Mode mode;
    private int maxRetries;
    private int backoffMs;
    private int maxBackoffMs;
    private int attemptCount;

    public static DockRestartPolicy defaults() {
        DockRestartPolicy p = new DockRestartPolicy();
        p.mode = Mode.ON_FAILURE;
        p.maxRetries = 3;
        p.backoffMs = 1000;
        p.maxBackoffMs = 60_000;
        p.attemptCount = 0;
        return p;
    }

    public static DockRestartPolicy fromTable(TomlTable table) throws DockCfgException {
        if (table == null) throw new DockCfgException("DockRestartPolicy: null table");
        DockRestartPolicy p = defaults();
        String m = readString(table, "mode", "on_failure");
        p.mode = switch (m.toLowerCase()) {
            case "no" -> Mode.NO;
            case "always" -> Mode.ALWAYS;
            case "unless_stopped" -> Mode.UNLESS_STOPPED;
            default -> Mode.ON_FAILURE;
        };
        p.maxRetries = readInt(table, "max_retries", p.maxRetries);
        p.backoffMs = readInt(table, "backoff_ms", p.backoffMs);
        p.maxBackoffMs = readInt(table, "max_backoff_ms", p.maxBackoffMs);
        return p;
    }

    public synchronized boolean shouldRestart(boolean exitedCleanly) {
        if (mode == Mode.NO) return false;
        if (mode == Mode.ALWAYS) return true;
        if (mode == Mode.UNLESS_STOPPED && exitedCleanly) return false;
        if (attemptCount >= maxRetries) return false;
        attemptCount++;
        return !exitedCleanly || mode == Mode.ALWAYS;
    }

    public int nextBackoffMs() {
        int delay = backoffMs * (1 << Math.min(attemptCount, 10));
        return Math.min(delay, maxBackoffMs);
    }

    public void applyHint(DockSlot slot) {
        slot.setEndpoint("restart:" + mode.name().toLowerCase());
    }

    public TomlTable toTable() {
        TomlTable t = new TomlTable();
        t.put("mode", new TomlString(mode.name().toLowerCase()));
        t.put("max_retries", new TomlInteger(maxRetries, Integer.toString(maxRetries)));
        t.put("backoff_ms", new TomlInteger(backoffMs, Integer.toString(backoffMs)));
        t.put("max_backoff_ms", new TomlInteger(maxBackoffMs, Integer.toString(maxBackoffMs)));
        return t;
    }
}
