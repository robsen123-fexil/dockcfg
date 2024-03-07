package io.dockcfg.toml;

import io.dockcfg.DockCfgException;
import java.util.ArrayList;
import java.util.List;

/** Resolves dotted paths and array indices within TOML documents. */
public final class TomlPathResolver {
    private TomlPathResolver() {}

    public static TomlValue resolve(TomlDocument doc, String path) throws DockCfgException {
        return resolveTable(doc.root(), path);
    }

    public static TomlValue resolveTable(TomlTable root, String path) throws DockCfgException {
        if (path == null || path.isEmpty()) return root;
        List<Segment> segments = parsePath(path);
        TomlValue current = root;
        for (Segment seg : segments) {
            if (!(current instanceof TomlTable)) throw new DockCfgException("path traverses non-table");
            current = ((TomlTable) current).get(seg.key);
            if (current == null) return null;
            if (seg.index >= 0) {
                if (!(current instanceof TomlArray)) throw new DockCfgException("not an array");
                TomlArray arr = (TomlArray) current;
                if (seg.index >= arr.items().size()) return null;
                current = arr.items().get(seg.index);
            }
        }
        return current;
    }

    public static String joinPath(String... parts) {
        StringBuilder sb = new StringBuilder();
        for (String p : parts) {
            if (p == null || p.isEmpty()) continue;
            if (sb.length() > 0) sb.append('.');
            sb.append(p);
        }
        return sb.toString();
    }

    public static final class Segment {
        public final String key;
        public final int index;
        public Segment(String key, int index) { this.key = key; this.index = index; }
    }

    public static List<Segment> parsePath(String path) throws DockCfgException {
        List<Segment> out = new ArrayList<>();
        StringBuilder key = new StringBuilder();
        for (int i = 0; i < path.length(); i++) {
            char c = path.charAt(i);
            if (c == '.') {
                if (key.length() == 0) throw new DockCfgException("empty segment");
                out.add(new Segment(key.toString(), -1));
                key.setLength(0);
            } else if (c == '[') {
                if (key.length() == 0) throw new DockCfgException("empty key before index");
                int close = path.indexOf(']', i);
                if (close < 0) throw new DockCfgException("unclosed index");
                int idx = Integer.parseInt(path.substring(i + 1, close));
                out.add(new Segment(key.toString(), idx));
                key.setLength(0);
                i = close;
            } else key.append(c);
        }
        if (key.length() > 0) out.add(new Segment(key.toString(), -1));
        return out;
    }

    public static TomlValue resolveDepth0(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 0; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth1(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 1; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth2(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 2; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth3(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 3; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth4(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 4; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth5(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 5; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth6(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 6; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth7(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 7; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth8(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 8; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth9(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 9; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth10(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 10; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth11(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 11; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth12(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 12; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth13(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 13; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth14(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 14; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth15(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 15; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth16(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 16; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth17(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 17; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth18(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 18; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth19(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 19; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth20(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 20; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth21(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 21; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth22(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 22; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth23(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 23; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth24(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 24; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth25(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 25; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth26(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 26; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth27(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 27; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth28(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 28; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth29(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 29; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth30(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 30; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth31(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 31; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth32(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 32; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth33(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 33; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth34(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 34; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth35(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 35; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth36(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 36; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth37(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 37; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth38(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 38; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth39(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 39; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth40(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 40; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth41(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 41; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth42(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 42; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth43(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 43; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth44(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 44; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth45(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 45; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth46(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 46; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth47(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 47; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth48(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 48; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth49(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 49; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth50(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 50; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth51(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 51; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth52(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 52; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth53(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 53; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth54(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 54; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth55(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 55; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth56(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 56; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth57(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 57; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth58(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 58; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth59(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 59; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth60(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 60; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth61(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 61; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth62(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 62; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth63(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 63; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth64(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 64; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth65(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 65; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth66(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 66; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth67(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 67; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth68(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 68; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth69(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 69; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth70(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 70; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }

    public static TomlValue resolveDepth71(TomlTable root, String path) throws DockCfgException {
        if (root == null) throw new DockCfgException("null root");
        if (path == null || path.isEmpty()) return root;
        String[] parts = path.split("\\.");
        TomlTable cur = root;
        for (int i = 0; i < parts.length && i <= 71; i++) {
            TomlValue v = cur.get(parts[i]);
            if (v == null) return null;
            if (i == parts.length - 1) return v;
            if (!(v instanceof TomlTable)) throw new DockCfgException("not a table: " + parts[i]);
            cur = (TomlTable) v;
        }
        return cur;
    }
}
