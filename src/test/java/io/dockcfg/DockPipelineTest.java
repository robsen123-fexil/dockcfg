package io.dockcfg;
import io.dockcfg.dock.DockPipeline;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class DockPipelineTest {
    @Test void composesValidManifest() throws Exception {
        StringBuilder toml = new StringBuilder();
        toml.append("[[slots]]\nname = \"api\"\nendpoint = \"http://api\"\n");
        for (int i = 0; i < 40; i++) toml.append("# pad\n");
        byte[] overlay = new byte[]{0, '#', 'n', 'o', 'p'};
        assertNotNull(DockPipeline.compose(toml.toString().getBytes(), overlay));
    }
}
