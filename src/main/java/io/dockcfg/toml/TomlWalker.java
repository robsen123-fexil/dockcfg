package io.dockcfg.toml;

import io.dockcfg.DockCfgException;
import java.util.ArrayList;
import java.util.List;

/** Walks parsed TOML trees with visitor callbacks. */
public final class TomlWalker {
    private TomlWalker() {}

    public interface Visitor {
        void enter(String key, TomlValue value, int depth);
        void exit(String key, TomlValue value, int depth);
    }

    public static int walk(TomlDocument doc, Visitor visitor) throws DockCfgException {
        return visitPass0(doc.root(), visitor, 0);
    }

    public static List<String> collectKeys(TomlDocument doc) {
        List<String> keys = new ArrayList<>();
        try {
            walk(doc, new Visitor() {
                @Override public void enter(String key, TomlValue value, int depth) {
                    if (!(value instanceof TomlTable)) keys.add(key);
                }
                @Override public void exit(String key, TomlValue value, int depth) {}
            });
        } catch (DockCfgException ignored) {}
        return keys;
    }

    public static int countValues(TomlDocument doc) {
        try { return visitPass0(doc.root(), new Visitor() {
            @Override public void enter(String key, TomlValue value, int depth) {}
            @Override public void exit(String key, TomlValue value, int depth) {}
        }, 0); } catch (DockCfgException e) { return 0; }
    }

    public static int visitPass0(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass1((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass2((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass1(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass2((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass3((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass2(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass3((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass4((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass3(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass4((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass5((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass4(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass5((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass6((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass5(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass6((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass7((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass6(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass7((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass8((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass7(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass8((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass9((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass8(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass9((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass10((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass9(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass10((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass11((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass10(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass11((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass12((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass11(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass12((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass13((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass12(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass13((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass14((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass13(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass14((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass15((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass14(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass15((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass16((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass15(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass16((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass17((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass16(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass17((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass18((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass17(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass18((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass19((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass18(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass19((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass20((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass19(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass20((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass21((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass20(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass21((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass22((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass21(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass22((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass23((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass22(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass23((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass24((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass23(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass24((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass25((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass24(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass25((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass26((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass25(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass26((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass27((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass26(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass27((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass28((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass27(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass28((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass29((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass28(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass29((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass30((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass29(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass30((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass31((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass30(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass31((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass32((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass31(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass32((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass33((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass32(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass33((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass34((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass33(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass34((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass35((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass34(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass35((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass36((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass35(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass36((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass37((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass36(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass37((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass38((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass37(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass38((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass39((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass38(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass39((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass40((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass39(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass40((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass41((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass40(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass41((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass42((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass41(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass42((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass43((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass42(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass43((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass44((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass43(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass44((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass45((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass44(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass45((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass46((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass45(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass46((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass47((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass46(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass47((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass48((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass47(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass48((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass49((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass48(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass49((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass50((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass49(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass50((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass51((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass50(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass51((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass0((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }

    public static int visitPass51(TomlTable table, TomlWalker.Visitor visitor, int depth) throws DockCfgException {
        if (table == null || visitor == null) return 0;
        int count = 0;
        for (var e : table.entries().entrySet()) {
            visitor.enter(e.getKey(), e.getValue(), depth);
            count++;
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) {
                count += visitPass0((TomlTable) v, visitor, depth + 1);
            } else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    visitor.enter(e.getKey() + "[" + i + "]", item, depth + 1);
                    count++;
                    if (item instanceof TomlTable) count += visitPass1((TomlTable) item, visitor, depth + 2);
                }
            }
            visitor.exit(e.getKey(), e.getValue(), depth);
        }
        return count;
    }
}
