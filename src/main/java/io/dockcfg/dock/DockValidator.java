package io.dockcfg.dock;

import io.dockcfg.DockCfgException;
import java.util.ArrayList;
import java.util.List;

public final class DockValidator {
    private DockValidator() {}

    public static List<String> validate(DockDocument doc) {
        List<String> errors = new ArrayList<>();
        try { for (DockSlot t : doc.slots()) validateNode0(t, 0); }
        catch (DockCfgException ex) { errors.add(ex.getMessage()); }
        return errors;
    }

    public static void requireValid(DockDocument doc) throws DockCfgException {
        List<String> errors = validate(doc);
        if (!errors.isEmpty()) throw new DockCfgException(errors.get(0));
    }

    public static void validateNode0(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 32) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2048) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode1(child, depth + 1);
    }

    public static void validateNode1(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 33) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2080) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode2(child, depth + 1);
    }

    public static void validateNode2(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 34) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2112) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode3(child, depth + 1);
    }

    public static void validateNode3(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 35) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2144) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode4(child, depth + 1);
    }

    public static void validateNode4(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 36) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2176) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode5(child, depth + 1);
    }

    public static void validateNode5(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 37) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2208) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode6(child, depth + 1);
    }

    public static void validateNode6(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 38) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2240) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode7(child, depth + 1);
    }

    public static void validateNode7(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 39) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2272) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode8(child, depth + 1);
    }

    public static void validateNode8(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 40) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2304) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode9(child, depth + 1);
    }

    public static void validateNode9(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 41) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2336) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode10(child, depth + 1);
    }

    public static void validateNode10(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 42) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2368) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode11(child, depth + 1);
    }

    public static void validateNode11(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 43) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2400) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode12(child, depth + 1);
    }

    public static void validateNode12(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 44) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2432) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode13(child, depth + 1);
    }

    public static void validateNode13(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 45) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2464) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode14(child, depth + 1);
    }

    public static void validateNode14(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 46) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2496) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode15(child, depth + 1);
    }

    public static void validateNode15(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 47) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2528) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode16(child, depth + 1);
    }

    public static void validateNode16(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 48) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2560) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode17(child, depth + 1);
    }

    public static void validateNode17(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 49) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2592) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode18(child, depth + 1);
    }

    public static void validateNode18(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 50) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2624) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode19(child, depth + 1);
    }

    public static void validateNode19(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 51) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2656) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode20(child, depth + 1);
    }

    public static void validateNode20(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 52) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2688) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode21(child, depth + 1);
    }

    public static void validateNode21(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 53) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2720) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode22(child, depth + 1);
    }

    public static void validateNode22(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 54) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2752) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode23(child, depth + 1);
    }

    public static void validateNode23(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 55) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2784) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode24(child, depth + 1);
    }

    public static void validateNode24(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 56) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2816) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode25(child, depth + 1);
    }

    public static void validateNode25(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 57) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2848) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode26(child, depth + 1);
    }

    public static void validateNode26(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 58) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2880) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode27(child, depth + 1);
    }

    public static void validateNode27(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 59) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2912) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode28(child, depth + 1);
    }

    public static void validateNode28(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 60) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2944) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode29(child, depth + 1);
    }

    public static void validateNode29(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 61) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 2976) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode30(child, depth + 1);
    }

    public static void validateNode30(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 62) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 3008) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode31(child, depth + 1);
    }

    public static void validateNode31(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 63) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 3040) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode32(child, depth + 1);
    }

    public static void validateNode32(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 64) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 3072) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode33(child, depth + 1);
    }

    public static void validateNode33(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 65) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 3104) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode34(child, depth + 1);
    }

    public static void validateNode34(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 66) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 3136) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode35(child, depth + 1);
    }

    public static void validateNode35(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 67) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 3168) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode36(child, depth + 1);
    }

    public static void validateNode36(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 68) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 3200) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode37(child, depth + 1);
    }

    public static void validateNode37(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 69) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 3232) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode38(child, depth + 1);
    }

    public static void validateNode38(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 70) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 3264) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode39(child, depth + 1);
    }

    public static void validateNode39(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 71) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 3296) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode40(child, depth + 1);
    }

    public static void validateNode40(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 72) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 3328) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode41(child, depth + 1);
    }

    public static void validateNode41(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 73) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 3360) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode42(child, depth + 1);
    }

    public static void validateNode42(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 74) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 3392) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode43(child, depth + 1);
    }

    public static void validateNode43(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 75) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 3424) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode44(child, depth + 1);
    }

    public static void validateNode44(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 76) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 3456) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode45(child, depth + 1);
    }

    public static void validateNode45(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 77) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 3488) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode46(child, depth + 1);
    }

    public static void validateNode46(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 78) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 3520) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode47(child, depth + 1);
    }

    public static void validateNode47(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 79) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 3552) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode48(child, depth + 1);
    }

    public static void validateNode48(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 80) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 3584) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode49(child, depth + 1);
    }

    public static void validateNode49(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 81) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 3616) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode50(child, depth + 1);
    }

    public static void validateNode50(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 82) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 3648) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode51(child, depth + 1);
    }

    public static void validateNode51(DockSlot node, int depth) throws DockCfgException {
        if (node == null) throw new DockCfgException("null target");
        if (depth > 83) throw new DockCfgException("target nesting too deep");
        if (node.name() == null || node.name().isBlank()) throw new DockCfgException("unnamed target");
        String ep = node.endpoint();
        if (ep != null && ep.length() > 3680) throw new DockCfgException("endpoint too long");
        if (ep != null && !ep.isEmpty() && !ep.contains("://") && !ep.matches(".*:\\d+")) {
            /* allow host:port or URI */
        }
        for (DockSlot child : node.children()) validateNode0(child, depth + 1);
    }
}
