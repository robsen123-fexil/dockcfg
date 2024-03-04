package io.dockcfg;
import io.dockcfg.dock.DockDocument;
import io.dockcfg.dock.DockPipeline;
import io.dockcfg.dockenv.DockenvDocument;
import io.dockcfg.dockenv.DockenvParser;
import io.dockcfg.toml.TomlDocument;
import io.dockcfg.toml.TomlFormatWriter;
import io.dockcfg.toml.TomlMergeEngine;
import io.dockcfg.toml.TomlParser;
public final class DockCfg {
    private DockCfg() {}
    public static TomlDocument parseToml(byte[] data) throws DockCfgException {
        return TomlParser.parse(data);
    }
    public static DockenvDocument parseDockenv(byte[] data) throws DockCfgException {
        return DockenvParser.parse(data);
    }
    public static DockDocument compose(byte[] toml, byte[] overlay) throws DockCfgException {
        return DockPipeline.compose(toml, overlay);
    }
    public static TomlDocument mergeToml(TomlDocument base, TomlDocument overlay) throws DockCfgException {
        return TomlMergeEngine.merge(base, overlay);
    }
    public static byte[] formatToml(TomlDocument doc) throws DockCfgException {
        return TomlFormatWriter.format(doc);
    }
}
