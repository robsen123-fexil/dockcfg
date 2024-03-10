package io.dockcfg.dock;

public final class DockRouteSpec {
    public enum Type { ROUND_ROBIN, LEAST_CONN, RANDOM, HASH, FAILOVER }
    private final Type type;
    private final String hashKey;
    private final int maxFailures;

    private DockRouteSpec(Type type, String hashKey, int maxFailures) {
        this.type = type; this.hashKey = hashKey; this.maxFailures = maxFailures;
    }

    public static DockRouteSpec roundRobin() { return new DockRouteSpec(Type.ROUND_ROBIN, null, 0); }
    public static DockRouteSpec leastConn() { return new DockRouteSpec(Type.LEAST_CONN, null, 0); }
    public static DockRouteSpec random() { return new DockRouteSpec(Type.RANDOM, null, 0); }
    public static DockRouteSpec hash(String key) { return new DockRouteSpec(Type.HASH, key, 0); }
    public static DockRouteSpec failover(int maxFailures) { return new DockRouteSpec(Type.FAILOVER, null, maxFailures); }

    public Type type() { return type; }
    public String hashKey() { return hashKey; }
    public int maxFailures() { return maxFailures; }
}
