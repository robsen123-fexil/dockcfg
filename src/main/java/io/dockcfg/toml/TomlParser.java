package io.dockcfg.toml;

import io.dockcfg.DockCfgException;
import java.util.ArrayList;
import java.util.List;

/** Recursive-descent TOML parser supporting nested headers and inline collections. */
public final class TomlParser {
    private final TomlLexer lex;
    private TomlToken cur;

    private TomlParser(byte[] data) throws DockCfgException {
        this.lex = new TomlLexer(data);
        this.cur = lex.next();
    }

    public static TomlDocument parse(byte[] data) throws DockCfgException {
        TomlParser p = new TomlParser(data);
        TomlDocument doc = new TomlDocument();
        p.parseDocument(doc);
        return doc;
    }

    private void parseDocument(TomlDocument doc) throws DockCfgException {
        TomlTable current = doc.root();
        List<String> path = new ArrayList<>();
        while (cur.type != TomlToken.Type.EOF) {
            skipNewlines();
            if (cur.type == TomlToken.Type.EOF) break;
            if (cur.type == TomlToken.Type.LBRACKET || cur.type == TomlToken.Type.DOUBLE_LBRACKET) {
                HeaderInfo hi = parseHeader();
                if (hi.arrayOfTables) {
                    TomlTable arrTable = ensureArrayTablePath(doc.root(), hi.segments);
                    current = arrTable;
                } else {
                    path = hi.segments;
                    current = ensureTablePath(doc.root(), path);
                }
                skipNewlines();
                continue;
            }
            String key = parseKey();
            expect(TomlToken.Type.EQUAL);
            TomlValue value = parseValue();
            current.put(key, value);
            skipNewlines();
        }
    }

    private static final class HeaderInfo {
        final List<String> segments;
        final boolean arrayOfTables;
        HeaderInfo(List<String> segments, boolean arrayOfTables) {
            this.segments = segments;
            this.arrayOfTables = arrayOfTables;
        }
    }

    private HeaderInfo parseHeader() throws DockCfgException {
        boolean arr = cur.type == TomlToken.Type.DOUBLE_LBRACKET;
        if (arr) consume(TomlToken.Type.DOUBLE_LBRACKET);
        else consume(TomlToken.Type.LBRACKET);
        List<String> segs = parseDottedKey();
        if (arr) consume(TomlToken.Type.DOUBLE_RBRACKET);
        else consume(TomlToken.Type.RBRACKET);
        return new HeaderInfo(segs, arr);
    }

    private List<String> parseDottedKey() throws DockCfgException {
        List<String> parts = new ArrayList<>();
        parts.add(keyTokenText(cur));
        advance();
        while (cur.type == TomlToken.Type.DOT) {
            consume(TomlToken.Type.DOT);
            parts.add(keyTokenText(cur));
            advance();
        }
        return parts;
    }

    private String parseKey() throws DockCfgException {
        if (cur.type == TomlToken.Type.DOT) throw new DockCfgException("key cannot start with dot");
        List<String> parts = new ArrayList<>();
        parts.add(keyTokenText(cur));
        advance();
        while (cur.type == TomlToken.Type.DOT) {
            consume(TomlToken.Type.DOT);
            parts.add(keyTokenText(cur));
            advance();
        }
        return String.join(".", parts);
    }

    private String keyTokenText(TomlToken t) throws DockCfgException {
        switch (t.type) {
            case BARE_KEY: return t.text;
            case BASIC_STRING:
            case LITERAL_STRING:
            case MULTILINE_BASIC:
            case MULTILINE_LITERAL: return t.text;
            default: throw new DockCfgException("expected key, got " + t.type);
        }
    }

    private TomlValue parseValue() throws DockCfgException {
        switch (cur.type) {
            case BASIC_STRING:
            case LITERAL_STRING:
            case MULTILINE_BASIC:
            case MULTILINE_LITERAL: {
                TomlToken t = cur;
                advance();
                return new TomlString(t.text);
            }
            case INTEGER: {
                TomlToken t = cur;
                advance();
                return new TomlInteger(t.intValue, t.text);
            }
            case BOOLEAN: {
                TomlToken t = cur;
                advance();
                return new TomlBoolean(t.boolValue);
            }
            case LBRACKET: return parseInlineArray();
            case LBRACE: return parseInlineTable();
            default: throw new DockCfgException("unexpected value token " + cur.type);
        }
    }

    private TomlArray parseInlineArray() throws DockCfgException {
        consume(TomlToken.Type.LBRACKET);
        TomlArray arr = new TomlArray();
        skipWhitespace();
        if (cur.type == TomlToken.Type.RBRACKET) { advance(); return arr; }
        while (true) {
            arr.add(parseValue());
            skipWhitespace();
            if (cur.type == TomlToken.Type.RBRACKET) { advance(); break; }
            consume(TomlToken.Type.COMMA);
            skipWhitespace();
        }
        return arr;
    }

    private TomlTable parseInlineTable() throws DockCfgException {
        consume(TomlToken.Type.LBRACE);
        TomlTable table = new TomlTable();
        skipWhitespace();
        if (cur.type == TomlToken.Type.RBRACE) { advance(); return table; }
        while (true) {
            String key = parseKey();
            expect(TomlToken.Type.EQUAL);
            table.put(key, parseValue());
            skipWhitespace();
            if (cur.type == TomlToken.Type.RBRACE) { advance(); break; }
            consume(TomlToken.Type.COMMA);
            skipWhitespace();
        }
        return table;
    }

    private TomlTable ensureTablePath(TomlTable root, List<String> path) throws DockCfgException {
        TomlTable curTable = root;
        for (String seg : path) {
            TomlValue existing = curTable.get(seg);
            if (existing == null) {
                TomlTable next = new TomlTable();
                curTable.put(seg, next);
                curTable = next;
            } else if (existing instanceof TomlTable) {
                curTable = (TomlTable) existing;
            } else {
                throw new DockCfgException("segment " + seg + " is not a table");
            }
        }
        return curTable;
    }

    private TomlTable ensureArrayTablePath(TomlTable root, List<String> path) throws DockCfgException {
        TomlTable curTable = root;
        for (int i = 0; i < path.size() - 1; i++) {
            String seg = path.get(i);
            TomlValue existing = curTable.get(seg);
            if (existing == null) {
                TomlTable next = new TomlTable();
                curTable.put(seg, next);
                curTable = next;
            } else if (existing instanceof TomlTable) {
                curTable = (TomlTable) existing;
            } else {
                throw new DockCfgException("segment " + seg + " is not a table");
            }
        }
        String leaf = path.get(path.size() - 1);
        TomlValue existing = curTable.get(leaf);
        TomlArray arr;
        if (existing == null) {
            arr = new TomlArray();
            curTable.put(leaf, arr);
        } else if (existing instanceof TomlArray) {
            arr = (TomlArray) existing;
        } else {
            throw new DockCfgException("segment " + leaf + " is not array of tables");
        }
        TomlTable entry = new TomlTable();
        arr.add(entry);
        return entry;
    }

    private void expect(TomlToken.Type type) throws DockCfgException {
        if (cur.type != type) throw new DockCfgException("expected " + type + " got " + cur.type);
        advance();
    }

    private void consume(TomlToken.Type type) throws DockCfgException { expect(type); }

    private void advance() throws DockCfgException {
        cur = lex.next();
    }

    private void skipNewlines() throws DockCfgException {
        while (cur.type == TomlToken.Type.NEWLINE || cur.type == TomlToken.Type.COMMENT) advance();
    }

    private void skipWhitespace() throws DockCfgException {
        while (cur.type == TomlToken.Type.NEWLINE) advance();
    }
}
