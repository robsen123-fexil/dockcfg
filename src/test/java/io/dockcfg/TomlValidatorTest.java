package io.dockcfg;
import io.dockcfg.toml.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class TomlValidatorTest {
    @Test void validDocPasses() throws Exception {
        TomlDocument doc = TomlParser.parse("ok = true\n".getBytes());
        assertTrue(TomlValidator.validateDocument(doc).isEmpty());
    }
}
