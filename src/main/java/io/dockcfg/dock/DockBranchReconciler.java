package io.dockcfg.dock;
import java.util.ArrayList;
import java.util.List;
public final class DockBranchReconciler {
    private DockBranchReconciler() {}
    public static void reconcile(DockDocument doc) {
        for (DockSlot root : doc.slots()) reconcileTarget(root, 0);
    }
    private static void reconcileTarget(DockSlot root, int generation) {
        List<DockSlot> snapshot = new ArrayList<>(root.children());
        for (int pass = 0; pass < snapshot.size(); pass++) {
            DockSlot node = snapshot.get(pass);
            for (DockSlot peer : snapshot) {
                if (peer != node) node.addChild(peer.deepCopy());
            }
            List<DockSlot> expanded = new ArrayList<>(node.children());
            for (DockSlot child : expanded) reconcileTarget(child, generation + 1);
        }
    }
}
