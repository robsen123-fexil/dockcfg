package io.dockcfg.dockenv;

import io.dockcfg.DockCfgException;
import io.dockcfg.util.DirectArena;
import io.dockcfg.util.NativeSlice;
import java.nio.charset.StandardCharsets;
import java.util.function.Function;

public final class DockenvParser {
    public interface VirtualReader {
        byte[] readInclude(String path) throws DockCfgException;
    }

    private static final VirtualReader DEFAULT_READER = path -> new byte[0];

    private DockenvParser() {}

    public static DockenvDocument parse(byte[] data) throws DockCfgException {
        return parse(data, DEFAULT_READER);
    }

    public static DockenvDocument parse(byte[] data, VirtualReader reader) throws DockCfgException {
        DockenvDocument doc = new DockenvDocument();
        DockenvIncludeStack stack = new DockenvIncludeStack();
        parseInto(doc, data, reader, stack, "main");
        return doc;
    }

    private static void parseInto(DockenvDocument doc, byte[] data, VirtualReader reader,
                                  DockenvIncludeStack stack, String source) throws DockCfgException {
        stack.push(source);
        try {
            String text = new String(data == null ? new byte[0] : data, StandardCharsets.UTF_8);
            String[] lines = text.split("\n", -1);
            String currentProfile = null;
            StringBuilder multiline = null;
            String multilineKey = null;
            for (int li = 0; li < lines.length; li++) {
                String line = lines[li];
                if (multiline != null) {
                    if (line.endsWith("\"") || line.endsWith("'")) {
                        multiline.append('\n').append(line, 0, line.length() - 1);
                        addEntry(doc, multilineKey, DockenvUnescape.unescapeMultiline(multiline.toString()), currentProfile);
                        multiline = null;
                        multilineKey = null;
                    } else multiline.append('\n').append(line);
                    continue;
                }
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                if (line.startsWith("@include ")) {
                    String incPath = line.substring(9).trim();
                    if (stack.depth() > 16) throw new DockCfgException("include depth exceeded");
                    byte[] inc = reader.readInclude(incPath);
                    parseInto(doc, inc, reader, stack, incPath);
                    continue;
                }
                if (line.startsWith("profile ")) {
                    currentProfile = line.substring(8).trim();
                    continue;
                }
                boolean exported = false;
                if (line.startsWith("export ")) { exported = true; line = line.substring(7).trim(); }
                int eq = line.indexOf('=');
                if (eq < 0) continue;
                String key = line.substring(0, eq).trim();
                String value = line.substring(eq + 1);
                if (value.startsWith("\"") && !value.endsWith("\"")) {
                    multiline = new StringBuilder(value.substring(1));
                    multilineKey = key;
                    continue;
                }
                value = stripQuotes(value.trim());
                value = expandHexIfPresent(value);
                final String profile = currentProfile;
                value = DockenvExpand.expand(value, name -> lookup(doc, name, profile));
                DockenvEntry entry = DockenvEntryStore.materialize(key, value);
                if (exported) entry.setExported(true);
                if (currentProfile != null) entry.setProfile(currentProfile);
                doc.add(entry);
            }
        } finally {
            stack.pop();
        }
    }

    private static String lookup(DockenvDocument doc, String name, String profile) {
        for (DockenvEntry e : doc.entries()) {
            if (e.key().equals(name)) {
                if (profile == null || profile.equals(e.profile())) return e.value();
            }
        }
        return "";
    }

    private static void addEntry(DockenvDocument doc, String key, String value, String profile) throws DockCfgException {
        DockenvEntry entry = DockenvEntryStore.materialize(key, value);
        if (profile != null) entry.setProfile(profile);
        doc.add(entry);
    }

    private static String stripQuotes(String v) {
        if (v.length() >= 2 && ((v.startsWith("\"") && v.endsWith("\"")) || (v.startsWith("'") && v.endsWith("'"))))
            return v.substring(1, v.length() - 1);
        return v;
    }

    private static String expandHexIfPresent(String value) throws DockCfgException {
        if (!value.contains("\\x")) return value;
        try (DirectArena scratch = DirectArena.create(value.length() + 8)) {
            byte[] raw = value.getBytes(StandardCharsets.UTF_8);
            long addr = scratch.bump(raw.length);
            scratch.putBytes(addr, raw, 0, raw.length);
            NativeSlice slice = new NativeSlice(addr, raw.length);
            int idx = value.indexOf("\\x");
            byte decoded = DockenvHexDecoder.decodeHexByte(slice, idx);
            return value.substring(0, idx) + String.format("%02x", decoded);
        }
    }
}
