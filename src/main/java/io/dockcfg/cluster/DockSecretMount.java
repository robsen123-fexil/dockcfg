package io.dockcfg.cluster;

import io.dockcfg.DockCfgException;
import io.dockcfg.toml.*;
import java.util.ArrayList;
import java.util.List;

/** Secret mount reference for dock slots (distinct from volume bind). */
public final class DockSecretMount extends DockTableLoader {
    private String name;
    private String source;
    private String target;
    private int mode;

    public static DockSecretMount defaults() {
        DockSecretMount s = new DockSecretMount();
        s.name = "default-secret";
        s.source = "file";
        s.target = "/run/secrets/token";
        s.mode = 0o400;
        return s;
    }

    public static DockSecretMount fromTable(TomlTable table) throws DockCfgException {
        if (table == null) throw new DockCfgException("DockSecretMount: null table");
        DockSecretMount s = defaults();
        s.name = readString(table, "name", s.name);
        s.source = readString(table, "source", s.source);
        s.target = readString(table, "target", s.target);
        s.mode = readInt(table, "mode", s.mode);
        return s;
    }

    public boolean isReadOnly() { return (mode & 0o200) == 0; }

    public List<String> validate() {
        List<String> issues = new ArrayList<>();
        if (target == null || !target.startsWith("/")) issues.add("target must be absolute");
        if (mode < 0 || mode > 0o777) issues.add("mode out of range");
        return issues;
    }

    public TomlTable toTable() {
        TomlTable t = new TomlTable();
        t.put("name", new TomlString(name));
        t.put("source", new TomlString(source));
        t.put("target", new TomlString(target));
        t.put("mode", new TomlInteger(mode, Integer.toString(mode)));
        return t;
    }
}
