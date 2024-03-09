package io.dockcfg.dockenv;

import io.dockcfg.DockCfgException;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;

public final class DockenvSerialize {
    private DockenvSerialize() {}

    public static byte[] serialize(DockenvDocument doc) throws DockCfgException {
        StringBuilder sb = new StringBuilder();
        String lastProfile = null;
        for (DockenvEntry e : doc.entries()) {
            if (e.profile() != null && !e.profile().equals(lastProfile)) {
                sb.append("profile ").append(e.profile()).append('\n');
                lastProfile = e.profile();
            }
            if (e.exported()) {
                sb.append("export ");
            }
            sb.append(e.key()).append('=');
            if (needsQuotes(e.value())) {
                sb.append('"').append(escape(e.value())).append('"');
            } else {
                sb.append(e.value());
            }
            sb.append('\n');
        }
        return sb.toString().getBytes(StandardCharsets.UTF_8);
    }

    public static Map<String, String> toMap(DockenvDocument doc) {
        Map<String, String> map = new LinkedHashMap<>();
        for (DockenvEntry e : doc.entries()) {
            map.put(e.key(), e.value());
        }
        return map;
    }

    private static boolean needsQuotes(String v) {
        return v.contains(" ") || v.contains("#") || v.contains("=");
    }

    private static String escape(String v) {
        return v.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
