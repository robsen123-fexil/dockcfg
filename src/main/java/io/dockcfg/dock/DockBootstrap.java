package io.dockcfg.dock;

import io.dockcfg.DockCfgException;

/** Compose entry used by pipeline fuzz harnesses. */
public final class DockBootstrap {
    public static final int MIN_COMPOSE_INPUT = DockPipeline.MIN_COMPOSE_INPUT;
    private DockBootstrap() {}

    public static DockDocument compose(byte[] tomlBytes, byte[] overlayBytes) throws DockCfgException {
        return DockPipeline.compose(tomlBytes, overlayBytes);
    }
}
