package io.dockcfg.cluster;

import io.dockcfg.DockCfgException;
import io.dockcfg.dock.DockSlot;
import io.dockcfg.toml.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Node label affinity/anti-affinity for dock placement. */
public final class DockPlacementConstraint extends DockTableLoader {
    public enum Operator { IN, NOT_IN, EXISTS, GT, LT }

    private String labelKey;
    private Operator operator;
    private String labelValue;
    private boolean required;
    private int weight;

    public static DockPlacementConstraint defaults() {
        DockPlacementConstraint c = new DockPlacementConstraint();
        c.labelKey = "zone";
        c.operator = Operator.IN;
        c.labelValue = "us-east-1a";
        c.required = true;
        c.weight = 100;
        return c;
    }

    public static DockPlacementConstraint fromTable(TomlTable table) throws DockCfgException {
        if (table == null) throw new DockCfgException("DockPlacementConstraint: null table");
        DockPlacementConstraint c = defaults();
        c.labelKey = readString(table, "key", c.labelKey);
        String op = readString(table, "operator", "in");
        c.operator = Operator.valueOf(op.toUpperCase(Locale.ROOT));
        c.labelValue = readString(table, "value", c.labelValue);
        c.required = readBool(table, "required", c.required);
        c.weight = readInt(table, "weight", c.weight);
        return c;
    }

    public boolean matches(String nodeLabelValue) {
        return switch (operator) {
            case IN -> labelValue.equals(nodeLabelValue);
            case NOT_IN -> !labelValue.equals(nodeLabelValue);
            case EXISTS -> nodeLabelValue != null && !nodeLabelValue.isBlank();
            case GT -> compareNumeric(nodeLabelValue) > 0;
            case LT -> compareNumeric(nodeLabelValue) < 0;
        };
    }

    private int compareNumeric(String actual) {
        try {
            long a = Long.parseLong(actual);
            long b = Long.parseLong(labelValue);
            return Long.compare(a, b);
        } catch (NumberFormatException ex) {
            return actual.compareTo(labelValue);
        }
    }

    public void annotate(DockSlot slot) {
        slot.setEndpoint("placement:" + labelKey + operator.name());
    }

    public TomlTable toTable() {
        TomlTable t = new TomlTable();
        t.put("key", new TomlString(labelKey));
        t.put("operator", new TomlString(operator.name().toLowerCase()));
        t.put("value", new TomlString(labelValue));
        t.put("required", new TomlBoolean(required));
        t.put("weight", new TomlInteger(weight, Integer.toString(weight)));
        return t;
    }
}
