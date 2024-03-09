package io.dockcfg.dockenv;

import java.util.function.Function;

/** Expands ${VAR} references in dockenv values. */
public final class DockenvExpand {
    private DockenvExpand() {}

    public static String expand(String input, Function<String, String> lookup) {
        if (input == null || !input.contains("${")) {
            return input;
        }
        String cur = input;
        for (int pass = 0; pass < 8; pass++) {
            String next = expandOnce(cur, lookup);
            if (next.equals(cur)) {
                return next;
            }
            cur = next;
        }
        return cur;
    }

    private static String expandOnce(String input, Function<String, String> lookup) {
        StringBuilder out = new StringBuilder();
        int pos = 0;
        while (pos < input.length()) {
            int start = input.indexOf("${", pos);
            if (start < 0) {
                out.append(input.substring(pos));
                break;
            }
            out.append(input, pos, start);
            int end = input.indexOf('}', start + 2);
            if (end < 0) {
                out.append(input.substring(start));
                break;
            }
            String name = input.substring(start + 2, end).trim();
            String val = lookup.apply(name);
            out.append(val == null ? "" : val);
            pos = end + 1;
        }
        return out.toString();
    }
}
