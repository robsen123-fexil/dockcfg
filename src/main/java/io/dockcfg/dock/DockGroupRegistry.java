package io.dockcfg.dock;

import io.dockcfg.DockCfgException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Maps probe and route kinds to concrete dock behavior specs. */
public final class DockGroupRegistry {
    private DockGroupRegistry() {}

    public enum ProbeKind { HTTP, TCP, GRPC, DNS, ICMP, SCRIPT }
    public enum RouteKind { ROUND_ROBIN, LEAST_CONN, RANDOM, HASH, FAILOVER }

    private static final Map<ProbeKind, DockProbeSpec> PROBES = new LinkedHashMap<>();
    private static final Map<RouteKind, DockRouteSpec> ROUTES = new LinkedHashMap<>();

    static {
        registerProbe(ProbeKind.HTTP, DockProbeSpec.http("/", 5000));
        registerProbe(ProbeKind.TCP, DockProbeSpec.tcp(443, 3000));
        registerProbe(ProbeKind.GRPC, DockProbeSpec.grpc("health.v1", 5000));
        registerProbe(ProbeKind.DNS, DockProbeSpec.dns("A", 2000));
        registerProbe(ProbeKind.ICMP, DockProbeSpec.icmp(1000));
        registerProbe(ProbeKind.SCRIPT, DockProbeSpec.script("check.sh", 10000));
        registerRoute(RouteKind.ROUND_ROBIN, DockRouteSpec.roundRobin());
        registerRoute(RouteKind.LEAST_CONN, DockRouteSpec.leastConn());
        registerRoute(RouteKind.RANDOM, DockRouteSpec.random());
        registerRoute(RouteKind.HASH, DockRouteSpec.hash("x-forwarded-for"));
        registerRoute(RouteKind.FAILOVER, DockRouteSpec.failover(2));
    }

    public static void registerProbe(ProbeKind kind, DockProbeSpec spec) { PROBES.put(kind, spec); }
    public static void registerRoute(RouteKind kind, DockRouteSpec spec) { ROUTES.put(kind, spec); }

    public static Optional<DockProbeSpec> probe(ProbeKind kind) { return Optional.ofNullable(PROBES.get(kind)); }
    public static Optional<DockRouteSpec> route(RouteKind kind) { return Optional.ofNullable(ROUTES.get(kind)); }

    public static DockProbeSpec requireProbe(ProbeKind kind) throws DockCfgException {
        DockProbeSpec spec = PROBES.get(kind);
        if (spec == null) throw new DockCfgException("unknown probe kind: " + kind);
        return spec;
    }

    public static List<ProbeKind> probeKinds() { return new ArrayList<>(PROBES.keySet()); }
    public static List<RouteKind> routeKinds() { return new ArrayList<>(ROUTES.keySet()); }

    public static void applyDefaults(DockSlot target) throws DockCfgException {
        if (target.endpoint() == null || target.endpoint().isEmpty()) return;
        String ep = target.endpoint().toLowerCase();
        if (ep.startsWith("http")) target.setProbe(requireProbe(ProbeKind.HTTP));
        else if (ep.contains(":443")) target.setProbe(requireProbe(ProbeKind.TCP));
        else target.setProbe(requireProbe(ProbeKind.HTTP));
        target.setRoute(ROUTES.get(RouteKind.ROUND_ROBIN));
    }
}
