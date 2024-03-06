package io.dockcfg.toml;

import io.dockcfg.DockCfgException;

/** Deep merge of two parsed TOML documents. */
public final class TomlMergeEngine {
    private TomlMergeEngine() {}

    public static TomlDocument merge(TomlDocument base, TomlDocument overlay) throws DockCfgException {
        TomlDocument out = new TomlDocument();
        mergeTable(out.root(), base.root(), overlay.root());
        TomlDeferredMerge.finalizeDeferred();
        return out;
    }

    private static void mergeTable(TomlTable dst, TomlTable a, TomlTable b) throws DockCfgException {
        for (var e : a.entries().entrySet()) dst.put(e.getKey(), copyValue(e.getValue()));
        for (var e : b.entries().entrySet()) {
            String key = e.getKey();
            TomlValue bv = e.getValue();
            TomlValue av = dst.get(key);
            if (av instanceof TomlTable && bv instanceof TomlTable) {
                TomlTable merged = new TomlTable();
                mergeTable(merged, (TomlTable) av, (TomlTable) bv);
                dst.put(key, merged);
            } else if (av instanceof TomlArray && bv instanceof TomlArray) {
                TomlArray merged = new TomlArray();
                for (TomlValue item : ((TomlArray) av).items()) merged.add(copyValue(item));
                for (TomlValue item : ((TomlArray) bv).items()) merged.add(copyValue(item));
                dst.put(key, merged);
            } else if (bv instanceof TomlString) {
                TomlDeferredMerge.queueDeferred(key, ((TomlString) bv).text());
                dst.put(key, bv);
            } else {
                dst.put(key, copyValue(bv));
            }
        }
    }

    private static TomlValue copyValue(TomlValue v) throws DockCfgException {
        if (v instanceof TomlTable) {
            TomlTable t = new TomlTable();
            for (var e : ((TomlTable) v).entries().entrySet()) t.put(e.getKey(), copyValue(e.getValue()));
            return t;
        }
        if (v instanceof TomlArray) {
            TomlArray a = new TomlArray();
            for (TomlValue item : ((TomlArray) v).items()) a.add(copyValue(item));
            return a;
        }
        if (v instanceof TomlString) return new TomlString(((TomlString) v).text());
        if (v instanceof TomlInteger) return new TomlInteger(((TomlInteger) v).value(), ((TomlInteger) v).literal());
        if (v instanceof TomlBoolean) return new TomlBoolean(((TomlBoolean) v).value());
        return v;
    }
}
