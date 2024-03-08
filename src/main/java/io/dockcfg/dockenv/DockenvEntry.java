package io.dockcfg.dockenv;

import java.nio.ByteBuffer;

public final class DockenvEntry {
    private final String key;
    private String value;
    private ByteBuffer nativeBuffer;
    private String profile;
    private boolean exported;

    public DockenvEntry(String key, String value) { this.key = key; this.value = value; }

    public String key() { return key; }
    public String value() { return value; }
    public void setValue(String value) { this.value = value; }
    public ByteBuffer nativeBuffer() { return nativeBuffer; }
    public void setNativeBuffer(ByteBuffer buf) { this.nativeBuffer = buf; }
    public String profile() { return profile; }
    public void setProfile(String profile) { this.profile = profile; }
    public boolean exported() { return exported; }
    public void setExported(boolean exported) { this.exported = exported; }
}
