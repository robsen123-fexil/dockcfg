package io.dockcfg;
import io.dockcfg.toml.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class TomlParserTest {
    @Test void parsesMinimalTable() throws Exception {
        TomlDocument doc = TomlParser.parse("name = \"alpha\"\n".getBytes());
        assertTrue(doc.root().get("name") instanceof TomlString);
        assertEquals("alpha", ((TomlString) doc.root().get("name")).text());
    }
    @Test void parsesNestedHeader() throws Exception {
        String src = "[server]\nhost = \"localhost\"\nport = 8080\n";
        TomlDocument doc = TomlParser.parse(src.getBytes());
        TomlValue server = doc.root().get("server");
        assertTrue(server instanceof TomlTable);
        assertEquals("localhost", ((TomlString) ((TomlTable) server).get("host")).text());
    }
    @Test void parsesBooleanAndInteger() throws Exception {
        TomlDocument doc = TomlParser.parse("enabled = true\ncount = 42\n".getBytes());
        assertTrue(((TomlBoolean) doc.root().get("enabled")).value());
        assertEquals(42L, ((TomlInteger) doc.root().get("count")).value());
    }
    @Test void parsesInlineArray() throws Exception {
        TomlDocument doc = TomlParser.parse("tags = [\"a\", \"b\"]\n".getBytes());
        TomlArray arr = (TomlArray) doc.root().get("tags");
        assertEquals(2, arr.items().size());
    }
}
