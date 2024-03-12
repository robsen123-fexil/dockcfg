package io.dockcfg.dock;

import io.dockcfg.DockCfgException;
import io.dockcfg.toml.*;
import java.nio.charset.StandardCharsets;

public final class DockSerialize {
    private DockSerialize() {}

    public static byte[] toTomlBytes(DockDocument doc) throws DockCfgException {
        TomlDocument toml = new TomlDocument();
        TomlArray arr = new TomlArray();
        for (DockSlot t : doc.slots()) arr.add(targetToTable(t));
        toml.root().put("targets", arr);
        return TomlFormatWriter.format(toml);
    }

    private static TomlTable targetToTable(DockSlot t) {
        TomlTable table = new TomlTable();
        table.put("name", new TomlString(t.name()));
        if (t.endpoint() != null) table.put("endpoint", new TomlString(t.endpoint()));
        if (t.probe() != null) table.put("probe", new TomlString(t.probe().type().name()));
        if (!t.children().isEmpty()) {
            TomlArray kids = new TomlArray();
            for (DockSlot c : t.children()) kids.add(targetToTable(c));
            table.put("children", kids);
        }
        return table;
    }
}
