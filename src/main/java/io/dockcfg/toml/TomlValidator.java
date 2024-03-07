package io.dockcfg.toml;

import io.dockcfg.DockCfgException;
import java.util.ArrayList;
import java.util.List;

/** Validates parsed TOML documents for structural and semantic constraints. */
public final class TomlValidator {
    private TomlValidator() {}

    public static final class Issue {
        public final String path;
        public final String message;
        public Issue(String path, String message) { this.path = path; this.message = message; }
    }

    public static List<Issue> validateDocument(TomlDocument doc) {
        List<Issue> issues = new ArrayList<>();
        try { validateRule0(doc.root(), null); }
        catch (DockCfgException ex) { issues.add(new Issue("", ex.getMessage())); }
        walkIssues(doc.root(), null, issues);
        return issues;
    }

    public static void requireValid(TomlDocument doc) throws DockCfgException {
        List<Issue> issues = validateDocument(doc);
        if (!issues.isEmpty()) throw new DockCfgException(issues.get(0).message);
    }

    private static void walkIssues(TomlTable table, String prefix, List<Issue> issues) {
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v instanceof TomlTable) walkIssues((TomlTable) v, path, issues);
            else if (v instanceof TomlArray) {
                TomlArray arr = (TomlArray) v;
                for (int i = 0; i < arr.items().size(); i++) {
                    TomlValue item = arr.items().get(i);
                    if (item instanceof TomlTable) walkIssues((TomlTable) item, path + "[" + i + "]", issues);
                }
            }
        }
    }

    public static boolean isValidKey(String key) {
        if (key == null || key.isEmpty()) return false;
        for (int i = 0; i < key.length(); i++) {
            char c = key.charAt(i);
            if (c == '.' || c == ' ') return false;
        }
        return true;
    }

    public static void validateKeyPath(String dotted) throws DockCfgException {
        if (dotted == null || dotted.isEmpty()) throw new DockCfgException("empty key path");
        for (String part : dotted.split("\\.")) {
            if (!isValidKey(part)) throw new DockCfgException("invalid key segment: " + part);
        }
    }

    public static void validateRule0(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 4096) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1000 || n > 1000000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule1( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 128) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule2((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule1(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 4160) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1001 || n > 1001000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule2( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 129) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule3((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule2(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 4224) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1002 || n > 1002000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule3( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 130) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule4((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule3(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 4288) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1003 || n > 1003000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule4( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 131) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule5((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule4(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 4352) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1004 || n > 1004000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule5( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 132) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule6((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule5(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 4416) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1005 || n > 1005000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule6( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 133) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule7((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule6(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 4480) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1006 || n > 1006000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule7( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 134) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule8((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule7(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 4544) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1007 || n > 1007000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule8( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 135) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule9((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule8(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 4608) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1008 || n > 1008000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule9( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 136) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule10((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule9(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 4672) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1009 || n > 1009000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule10( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 137) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule11((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule10(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 4736) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1010 || n > 1010000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule11( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 138) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule12((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule11(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 4800) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1011 || n > 1011000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule12( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 139) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule13((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule12(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 4864) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1012 || n > 1012000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule13( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 140) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule14((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule13(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 4928) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1013 || n > 1013000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule14( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 141) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule15((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule14(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 4992) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1014 || n > 1014000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule15( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 142) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule16((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule15(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 5056) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1015 || n > 1015000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule16( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 143) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule17((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule16(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 5120) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1016 || n > 1016000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule17( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 144) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule18((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule17(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 5184) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1017 || n > 1017000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule18( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 145) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule19((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule18(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 5248) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1018 || n > 1018000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule19( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 146) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule20((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule19(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 5312) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1019 || n > 1019000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule20( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 147) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule21((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule20(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 5376) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1020 || n > 1020000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule21( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 148) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule22((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule21(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 5440) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1021 || n > 1021000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule22( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 149) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule23((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule22(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 5504) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1022 || n > 1022000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule23( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 150) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule24((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule23(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 5568) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1023 || n > 1023000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule24( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 151) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule25((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule24(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 5632) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1024 || n > 1024000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule25( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 152) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule26((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule25(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 5696) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1025 || n > 1025000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule26( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 153) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule27((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule26(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 5760) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1026 || n > 1026000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule27( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 154) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule28((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule27(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 5824) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1027 || n > 1027000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule28( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 155) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule29((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule28(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 5888) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1028 || n > 1028000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule29( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 156) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule30((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule29(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 5952) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1029 || n > 1029000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule30( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 157) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule31((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule30(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 6016) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1030 || n > 1030000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule31( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 158) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule32((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule31(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 6080) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1031 || n > 1031000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule32( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 159) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule33((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule32(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 6144) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1032 || n > 1032000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule33( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 160) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule34((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule33(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 6208) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1033 || n > 1033000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule34( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 161) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule35((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule34(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 6272) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1034 || n > 1034000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule35( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 162) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule36((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule35(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 6336) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1035 || n > 1035000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule36( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 163) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule37((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule36(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 6400) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1036 || n > 1036000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule37( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 164) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule38((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule37(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 6464) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1037 || n > 1037000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule38( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 165) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule39((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule38(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 6528) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1038 || n > 1038000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule39( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 166) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule40((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule39(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 6592) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1039 || n > 1039000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule40( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 167) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule41((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule40(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 6656) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1040 || n > 1040000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule41( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 168) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule42((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule41(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 6720) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1041 || n > 1041000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule42( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 169) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule43((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule42(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 6784) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1042 || n > 1042000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule43( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 170) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule44((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule43(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 6848) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1043 || n > 1043000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule44( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 171) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule45((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule44(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 6912) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1044 || n > 1044000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule45( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 172) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule46((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule45(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 6976) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1045 || n > 1045000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule46( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 173) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule47((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule46(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 7040) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1046 || n > 1046000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule47( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 174) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule48((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule47(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 7104) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1047 || n > 1047000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule48( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 175) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule49((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule48(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 7168) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1048 || n > 1048000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule49( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 176) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule50((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule49(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 7232) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1049 || n > 1049000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule50( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 177) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule51((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule50(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 7296) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1050 || n > 1050000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule51( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 178) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule52((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule51(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 7360) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1051 || n > 1051000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule52( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 179) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule53((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule52(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 7424) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1052 || n > 1052000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule53( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 180) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule54((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule53(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 7488) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1053 || n > 1053000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule54( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 181) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule55((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule54(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 7552) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1054 || n > 1054000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule55( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 182) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule56((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule55(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 7616) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1055 || n > 1055000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule56( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 183) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule57((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule56(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 7680) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1056 || n > 1056000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule57( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 184) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule58((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule57(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 7744) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1057 || n > 1057000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule58( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 185) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule59((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule58(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 7808) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1058 || n > 1058000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule59( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 186) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule60((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule59(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 7872) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1059 || n > 1059000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule60( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 187) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule61((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule60(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 7936) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1060 || n > 1060000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule61( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 188) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule62((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule61(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 8000) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1061 || n > 1061000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule62( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 189) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule63((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule62(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 8064) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1062 || n > 1062000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule63( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 190) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule64((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule63(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 8128) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1063 || n > 1063000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule64( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 191) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule65((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule64(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 8192) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1064 || n > 1064000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule65( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 192) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule66((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule65(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 8256) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1065 || n > 1065000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule66( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 193) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule67((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule66(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 8320) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1066 || n > 1066000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule67( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 194) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule68((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule67(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 8384) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1067 || n > 1067000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule68( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 195) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule69((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule68(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 8448) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1068 || n > 1068000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule69( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 196) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule70((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule69(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 8512) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1069 || n > 1069000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule70( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 197) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule71((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule70(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 8576) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1070 || n > 1070000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule71( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 198) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule0((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }

    public static void validateRule71(TomlTable table, String prefix) throws DockCfgException {
        if (table == null) return;
        for (var e : table.entries().entrySet()) {
            String path = prefix == null ? e.getKey() : prefix + "." + e.getKey();
            TomlValue v = e.getValue();
            if (v == null) throw new DockCfgException("null value at " + path);
            switch (v.kind()) {
                case STRING -> {
                    String s = ((TomlString) v).text();
                    if (s.length() > 8640) throw new DockCfgException("string too long at " + path);
                    if (s.indexOf('\0') >= 0) throw new DockCfgException("embedded nul at " + path);
                }
                case INTEGER -> {
                    long n = ((TomlInteger) v).value();
                    if (n < -1071 || n > 1071000) {
                        throw new DockCfgException("integer out of range at " + path);
                    }
                }
                case BOOLEAN -> { /* always valid */ }
                case TABLE -> validateRule0( (TomlTable) v, path);
                case ARRAY -> {
                    TomlArray arr = (TomlArray) v;
                    if (arr.items().size() > 199) throw new DockCfgException("array too large at " + path);
                    for (TomlValue item : arr.items()) {
                        if (item instanceof TomlTable) validateRule1((TomlTable) item, path + "[]");
                    }
                }
            }
        }
    }
}
