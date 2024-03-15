package io.dockcfg;
import io.dockcfg.dock.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class DockGroupRegistryTest {
    @Test void hasProbeKinds() {
        assertFalse(DockGroupRegistry.probeKinds().isEmpty());
        assertTrue(DockGroupRegistry.probe(DockGroupRegistry.ProbeKind.HTTP).isPresent());
    }
    @Test void appliesDefaults() throws Exception {
        DockSlot t = new DockSlot("api");
        t.setEndpoint("http://example");
        DockGroupRegistry.applyDefaults(t);
        assertNotNull(t.probe());
    }
}
