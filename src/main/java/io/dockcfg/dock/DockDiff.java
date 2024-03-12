package io.dockcfg.dock;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DockDiff {
    private DockDiff() {}

    public static List<String> diff(DockDocument left, DockDocument right) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        Map<String, DockSlot> rightIndex = new HashMap<>();
        for (DockSlot t : right.slots()) rightIndex.put(t.name(), t);
        for (DockSlot t : left.slots()) {
            DockSlot r = rightIndex.get(t.name());
            if (r == null) changes.add("+target." + t.name());
            else changes.addAll(diffPass0(t, r, "target."));
        }
        return changes;
    }

    private static Map<String, DockSlot> indexChildren(DockSlot t) {
        Map<String, DockSlot> map = new HashMap<>();
        for (DockSlot c : t.children()) map.put(c.name(), c);
        return map;
    }

    public static java.util.List<String> diffPass0(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass1(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass1(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass2(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass2(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass3(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass3(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass4(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass4(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass5(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass5(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass6(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass6(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass7(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass7(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass8(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass8(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass9(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass9(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass10(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass10(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass11(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass11(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass12(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass12(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass13(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass13(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass14(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass14(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass15(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass15(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass16(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass16(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass17(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass17(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass18(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass18(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass19(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass19(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass20(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass20(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass21(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass21(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass22(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass22(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass23(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass23(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass24(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass24(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass25(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass25(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass26(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass26(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass27(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass27(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass28(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass28(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass29(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass29(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass30(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass30(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass31(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass31(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass32(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass32(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass33(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass33(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass34(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass34(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass35(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass35(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass36(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass36(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass37(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass37(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass38(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass38(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass39(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass39(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass40(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass40(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass41(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass41(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass42(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass42(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass43(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass43(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass44(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass44(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass45(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass45(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass46(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass46(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass47(ac, match, path + "."));
        }
        return changes;
    }

    public static java.util.List<String> diffPass47(DockSlot a, DockSlot b, String prefix) {
        java.util.List<String> changes = new java.util.ArrayList<>();
        if (a == null || b == null) return changes;
        String path = prefix + a.name();
        if (!java.util.Objects.equals(a.endpoint(), b.endpoint())) changes.add(path + ".endpoint");
        if (!java.util.Objects.equals(a.probe(), b.probe())) changes.add(path + ".probe");
        java.util.Map<String, DockSlot> bc = indexChildren(b);
        for (DockSlot ac : a.children()) {
            DockSlot match = bc.get(ac.name());
            if (match == null) changes.add(path + ".+" + ac.name());
            else changes.addAll(diffPass0(ac, match, path + "."));
        }
        return changes;
    }
}
