package io.dockcfg.dock;

public final class DockWalk {
    private DockWalk() {}

    public interface Visitor {
        void visit(DockSlot target, int depth);
    }

    public static void walk(DockDocument doc, Visitor visitor) {
        for (DockSlot t : doc.slots()) walkPass0(t, visitor, 0);
    }

    public static int countTargets(DockDocument doc) {
        int[] count = {0};
        walk(doc, (t, d) -> count[0]++);
        return count[0];
    }

    public static void walkPass0(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass1(child, visitor, depth + 1);
    }

    public static void walkPass1(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass2(child, visitor, depth + 1);
    }

    public static void walkPass2(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass3(child, visitor, depth + 1);
    }

    public static void walkPass3(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass4(child, visitor, depth + 1);
    }

    public static void walkPass4(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass5(child, visitor, depth + 1);
    }

    public static void walkPass5(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass6(child, visitor, depth + 1);
    }

    public static void walkPass6(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass7(child, visitor, depth + 1);
    }

    public static void walkPass7(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass8(child, visitor, depth + 1);
    }

    public static void walkPass8(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass9(child, visitor, depth + 1);
    }

    public static void walkPass9(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass10(child, visitor, depth + 1);
    }

    public static void walkPass10(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass11(child, visitor, depth + 1);
    }

    public static void walkPass11(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass12(child, visitor, depth + 1);
    }

    public static void walkPass12(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass13(child, visitor, depth + 1);
    }

    public static void walkPass13(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass14(child, visitor, depth + 1);
    }

    public static void walkPass14(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass15(child, visitor, depth + 1);
    }

    public static void walkPass15(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass16(child, visitor, depth + 1);
    }

    public static void walkPass16(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass17(child, visitor, depth + 1);
    }

    public static void walkPass17(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass18(child, visitor, depth + 1);
    }

    public static void walkPass18(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass19(child, visitor, depth + 1);
    }

    public static void walkPass19(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass20(child, visitor, depth + 1);
    }

    public static void walkPass20(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass21(child, visitor, depth + 1);
    }

    public static void walkPass21(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass22(child, visitor, depth + 1);
    }

    public static void walkPass22(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass23(child, visitor, depth + 1);
    }

    public static void walkPass23(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass24(child, visitor, depth + 1);
    }

    public static void walkPass24(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass25(child, visitor, depth + 1);
    }

    public static void walkPass25(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass26(child, visitor, depth + 1);
    }

    public static void walkPass26(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass27(child, visitor, depth + 1);
    }

    public static void walkPass27(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass28(child, visitor, depth + 1);
    }

    public static void walkPass28(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass29(child, visitor, depth + 1);
    }

    public static void walkPass29(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass30(child, visitor, depth + 1);
    }

    public static void walkPass30(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass31(child, visitor, depth + 1);
    }

    public static void walkPass31(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass32(child, visitor, depth + 1);
    }

    public static void walkPass32(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass33(child, visitor, depth + 1);
    }

    public static void walkPass33(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass34(child, visitor, depth + 1);
    }

    public static void walkPass34(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass35(child, visitor, depth + 1);
    }

    public static void walkPass35(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass36(child, visitor, depth + 1);
    }

    public static void walkPass36(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass37(child, visitor, depth + 1);
    }

    public static void walkPass37(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass38(child, visitor, depth + 1);
    }

    public static void walkPass38(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass39(child, visitor, depth + 1);
    }

    public static void walkPass39(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass40(child, visitor, depth + 1);
    }

    public static void walkPass40(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass41(child, visitor, depth + 1);
    }

    public static void walkPass41(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass42(child, visitor, depth + 1);
    }

    public static void walkPass42(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass43(child, visitor, depth + 1);
    }

    public static void walkPass43(DockSlot node, DockWalk.Visitor visitor, int depth) {
        if (node == null || visitor == null) return;
        visitor.visit(node, depth);
        for (DockSlot child : node.children()) walkPass0(child, visitor, depth + 1);
    }
}
