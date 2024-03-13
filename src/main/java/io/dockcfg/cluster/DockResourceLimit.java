package io.dockcfg.cluster;

import io.dockcfg.DockCfgException;
import io.dockcfg.dock.DockDocument;
import io.dockcfg.dock.DockSlot;
import io.dockcfg.toml.*;
import java.util.ArrayList;
import java.util.List;

/** CPU and memory limits for dock workloads. */
public final class DockResourceLimit extends DockTableLoader {
    private long memoryBytes;
    private double cpuShares;
    private int cpuQuotaUs;
    private int cpuPeriodUs;
    private int pidsLimit;

    public static DockResourceLimit defaults() {
        DockResourceLimit r = new DockResourceLimit();
        r.memoryBytes = 512L * 1024 * 1024;
        r.cpuShares = 1024.0;
        r.cpuQuotaUs = -1;
        r.cpuPeriodUs = 100_000;
        r.pidsLimit = 4096;
        return r;
    }

    public static DockResourceLimit fromTable(TomlTable table) throws DockCfgException {
        if (table == null) throw new DockCfgException("DockResourceLimit: null table");
        DockResourceLimit r = defaults();
        r.memoryBytes = readLong(table, "memory_bytes", r.memoryBytes);
        r.cpuShares = readInt(table, "cpu_shares", (int) r.cpuShares);
        r.cpuQuotaUs = readInt(table, "cpu_quota_us", r.cpuQuotaUs);
        r.cpuPeriodUs = readInt(table, "cpu_period_us", r.cpuPeriodUs);
        r.pidsLimit = readInt(table, "pids_limit", r.pidsLimit);
        return r;
    }

    public double effectiveCpuCores() {
        if (cpuQuotaUs <= 0 || cpuPeriodUs <= 0) return cpuShares / 1024.0;
        return (double) cpuQuotaUs / cpuPeriodUs;
    }

    public boolean exceedsClusterBudget(DockDocument doc, long clusterMemory) {
        long total = memoryBytes;
        for (DockSlot slot : doc.slots()) total += memoryBytes;
        return total > clusterMemory;
    }

    public List<String> validate() {
        List<String> issues = new ArrayList<>();
        if (memoryBytes < 4 * 1024 * 1024) issues.add("memory below 4MiB");
        if (cpuPeriodUs < 1000) issues.add("cpu period too small");
        if (pidsLimit < 1) issues.add("pids limit invalid");
        return issues;
    }

    public TomlTable toTable() {
        TomlTable t = new TomlTable();
        t.put("memory_bytes", new TomlInteger(memoryBytes, Long.toString(memoryBytes)));
        t.put("cpu_shares", new TomlInteger((int) cpuShares, Integer.toString((int) cpuShares)));
        t.put("cpu_quota_us", new TomlInteger(cpuQuotaUs, Integer.toString(cpuQuotaUs)));
        t.put("cpu_period_us", new TomlInteger(cpuPeriodUs, Integer.toString(cpuPeriodUs)));
        t.put("pids_limit", new TomlInteger(pidsLimit, Integer.toString(pidsLimit)));
        return t;
    }
}
