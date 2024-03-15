package io.dockcfg;
import io.dockcfg.dockenv.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class DockenvParserTest {
    @Test void parsesKeyValue() throws Exception {
        DockenvDocument doc = DockenvParser.parse("DOCK_REGION=us-east\n".getBytes());
        assertEquals(1, doc.entries().size());
        assertEquals("us-east", doc.entries().get(0).value());
    }
    @Test void parsesExport() throws Exception {
        DockenvDocument doc = DockenvParser.parse("export PATH=/bin\n".getBytes());
        assertTrue(doc.entries().get(0).exported());
    }
    @Test void expandsVariable() throws Exception {
        DockenvDocument doc = DockenvParser.parse("BASE=hello\nMSG=${BASE}\n".getBytes());
        assertEquals("hello", doc.entries().get(1).value());
    }
}
