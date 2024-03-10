package io.dockcfg.dock;

public final class DockProbeSpec {
    public enum Type { HTTP, TCP, GRPC, DNS, ICMP, SCRIPT }
    private final Type type;
    private final String path;
    private final int port;
    private final int timeoutMs;
    private final String service;

    private DockProbeSpec(Type type, String path, int port, int timeoutMs, String service) {
        this.type = type; this.path = path; this.port = port; this.timeoutMs = timeoutMs; this.service = service;
    }

    public static DockProbeSpec http(String path, int timeoutMs) {
        return new DockProbeSpec(Type.HTTP, path, 80, timeoutMs, null);
    }
    public static DockProbeSpec tcp(int port, int timeoutMs) {
        return new DockProbeSpec(Type.TCP, null, port, timeoutMs, null);
    }
    public static DockProbeSpec grpc(String service, int timeoutMs) {
        return new DockProbeSpec(Type.GRPC, null, 50051, timeoutMs, service);
    }
    public static DockProbeSpec dns(String rrType, int timeoutMs) {
        return new DockProbeSpec(Type.DNS, rrType, 53, timeoutMs, null);
    }
    public static DockProbeSpec icmp(int timeoutMs) {
        return new DockProbeSpec(Type.ICMP, null, 0, timeoutMs, null);
    }
    public static DockProbeSpec script(String path, int timeoutMs) {
        return new DockProbeSpec(Type.SCRIPT, path, 0, timeoutMs, null);
    }

    public Type type() { return type; }
    public String path() { return path; }
    public int port() { return port; }
    public int timeoutMs() { return timeoutMs; }
    public String service() { return service; }
}
