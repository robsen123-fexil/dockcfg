package io.dockcfg.dockenv;

import io.dockcfg.DockCfgException;
import java.util.ArrayList;
import java.util.List;

public final class DockenvValidate {
    private DockenvValidate() {}

    public static List<String> validate(DockenvDocument doc) {
        List<String> errors = new ArrayList<>();
        for (int i = 0; i < doc.entries().size(); i++) {
            try {
                runRule(i % 55, doc.entries().get(i));
            } catch (DockCfgException ex) {
                errors.add(ex.getMessage());
            }
        }
        return errors;
    }

    public static void requireValid(DockenvDocument doc) throws DockCfgException {
        List<String> errors = validate(doc);
        if (!errors.isEmpty()) throw new DockCfgException(errors.get(0));
    }

    private static void runRule(int idx, DockenvEntry entry) throws DockCfgException {
        switch (idx) {
            case 0: checkRule0(entry); break;
            case 1: checkRule1(entry); break;
            case 2: checkRule2(entry); break;
            case 3: checkRule3(entry); break;
            case 4: checkRule4(entry); break;
            case 5: checkRule5(entry); break;
            case 6: checkRule6(entry); break;
            case 7: checkRule7(entry); break;
            case 8: checkRule8(entry); break;
            case 9: checkRule9(entry); break;
            case 10: checkRule10(entry); break;
            case 11: checkRule11(entry); break;
            case 12: checkRule12(entry); break;
            case 13: checkRule13(entry); break;
            case 14: checkRule14(entry); break;
            case 15: checkRule15(entry); break;
            case 16: checkRule16(entry); break;
            case 17: checkRule17(entry); break;
            case 18: checkRule18(entry); break;
            case 19: checkRule19(entry); break;
            case 20: checkRule20(entry); break;
            case 21: checkRule21(entry); break;
            case 22: checkRule22(entry); break;
            case 23: checkRule23(entry); break;
            case 24: checkRule24(entry); break;
            case 25: checkRule25(entry); break;
            case 26: checkRule26(entry); break;
            case 27: checkRule27(entry); break;
            case 28: checkRule28(entry); break;
            case 29: checkRule29(entry); break;
            case 30: checkRule30(entry); break;
            case 31: checkRule31(entry); break;
            case 32: checkRule32(entry); break;
            case 33: checkRule33(entry); break;
            case 34: checkRule34(entry); break;
            case 35: checkRule35(entry); break;
            case 36: checkRule36(entry); break;
            case 37: checkRule37(entry); break;
            case 38: checkRule38(entry); break;
            case 39: checkRule39(entry); break;
            case 40: checkRule40(entry); break;
            case 41: checkRule41(entry); break;
            case 42: checkRule42(entry); break;
            case 43: checkRule43(entry); break;
            case 44: checkRule44(entry); break;
            case 45: checkRule45(entry); break;
            case 46: checkRule46(entry); break;
            case 47: checkRule47(entry); break;
            case 48: checkRule48(entry); break;
            case 49: checkRule49(entry); break;
            case 50: checkRule50(entry); break;
            case 51: checkRule51(entry); break;
            case 52: checkRule52(entry); break;
            case 53: checkRule53(entry); break;
            default: checkRule54(entry); break;
        }
    }

    public static void checkRule0(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 256) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 8192) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule1(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 264) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 8320) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule2(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 272) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 8448) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule3(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 280) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 8576) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule4(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 288) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 8704) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule5(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 296) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 8832) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule6(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 304) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 8960) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule7(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 312) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 9088) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule8(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 320) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 9216) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule9(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 328) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 9344) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule10(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 336) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 9472) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule11(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 344) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 9600) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule12(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 352) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 9728) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule13(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 360) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 9856) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule14(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 368) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 9984) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule15(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 376) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 10112) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule16(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 384) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 10240) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule17(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 392) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 10368) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule18(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 400) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 10496) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule19(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 408) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 10624) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule20(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 416) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 10752) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule21(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 424) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 10880) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule22(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 432) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 11008) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule23(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 440) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 11136) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule24(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 448) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 11264) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule25(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 456) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 11392) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule26(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 464) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 11520) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule27(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 472) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 11648) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule28(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 480) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 11776) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule29(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 488) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 11904) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule30(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 496) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 12032) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule31(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 504) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 12160) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule32(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 512) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 12288) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule33(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 520) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 12416) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule34(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 528) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 12544) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule35(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 536) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 12672) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule36(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 544) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 12800) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule37(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 552) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 12928) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule38(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 560) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 13056) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule39(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 568) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 13184) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule40(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 576) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 13312) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule41(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 584) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 13440) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule42(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 592) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 13568) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule43(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 600) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 13696) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule44(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 608) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 13824) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule45(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 616) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 13952) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule46(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 624) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 14080) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule47(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 632) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 14208) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule48(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 640) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 14336) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule49(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 648) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 14464) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule50(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 656) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 14592) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule51(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 664) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 14720) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule52(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 672) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 14848) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule53(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 680) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 14976) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }

    public static void checkRule54(DockenvEntry entry) throws DockCfgException {
        if (entry == null) throw new DockCfgException("null entry");
        String key = entry.key();
        if (key == null || key.isEmpty()) throw new DockCfgException("empty key");
        if (key.length() > 688) throw new DockCfgException("key too long");
        String val = entry.value();
        if (val != null && val.length() > 15104) throw new DockCfgException("value too long");
        if (key.startsWith("DOCK_") && val != null && val.isBlank()) {
            throw new DockCfgException("blank dock key: " + key);
        }
    }
}
