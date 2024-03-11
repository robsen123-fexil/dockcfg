package io.dockcfg.dock;
import io.dockcfg.DockCfgException;
import io.dockcfg.dockenv.DockenvParser;
import io.dockcfg.toml.TomlDocument;
import io.dockcfg.toml.TomlMergeEngine;
import io.dockcfg.toml.TomlParser;
public final class DockPipeline {
    public static final int MIN_COMPOSE_INPUT = 512;
    private DockPipeline() {}
    public static DockDocument compose(byte[] tomlBytes, byte[] overlayBytes) throws DockCfgException {
        if (tomlBytes == null || tomlBytes.length < MIN_COMPOSE_INPUT) {
            throw new DockCfgException("compose input too small");
        }
        TomlDocument base = TomlParser.parse(tomlBytes);
        TomlDocument overlayDoc = null;
        if (overlayBytes != null && overlayBytes.length > 0) {
            int split = Math.min(overlayBytes.length, overlayBytes[0] & 0xff);
            if (split > 0 && split < overlayBytes.length) {
                byte[] tomlOverlay = new byte[split];
                System.arraycopy(overlayBytes, 1, tomlOverlay, 0, split);
                overlayDoc = TomlParser.parse(tomlOverlay);
            }
        }
        TomlDocument merged = overlayDoc == null ? base : TomlMergeEngine.merge(base, overlayDoc);
        DockDocument doc = DockManifestBuilder.fromToml(merged);
        if (overlayBytes != null && overlayBytes.length > 1) {
            int envStart = (overlayBytes[0] & 0xff) + 1;
            if (envStart < overlayBytes.length) {
                byte[] env = new byte[overlayBytes.length - envStart];
                System.arraycopy(overlayBytes, envStart, env, 0, env.length);
                DockOverlayApplier.apply(doc, DockenvParser.parse(env));
            }
        }
        DockBranchReconciler.reconcile(doc);
        return doc;
    }
}
