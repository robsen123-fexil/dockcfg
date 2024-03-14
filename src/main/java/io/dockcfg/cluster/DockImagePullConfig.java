package io.dockcfg.cluster;

import io.dockcfg.DockCfgException;
import io.dockcfg.toml.*;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Locale;

/** Image pull policy and registry credentials. */
public final class DockImagePullConfig extends DockTableLoader {
    public enum PullPolicy { ALWAYS, IF_NOT_PRESENT, NEVER }

    private String registry;
    private String repository;
    private String tag;
    private PullPolicy policy;
    private String username;
    private String passwordB64;

    public static DockImagePullConfig defaults() {
        DockImagePullConfig c = new DockImagePullConfig();
        c.registry = "docker.io";
        c.repository = "library/alpine";
        c.tag = "latest";
        c.policy = PullPolicy.IF_NOT_PRESENT;
        return c;
    }

    public static DockImagePullConfig fromTable(TomlTable table) throws DockCfgException {
        if (table == null) throw new DockCfgException("DockImagePullConfig: null table");
        DockImagePullConfig c = defaults();
        c.registry = readString(table, "registry", c.registry);
        c.repository = readString(table, "repository", c.repository);
        c.tag = readString(table, "tag", c.tag);
        String pol = readString(table, "pull_policy", "if_not_present");
        c.policy = PullPolicy.valueOf(pol.toUpperCase(Locale.ROOT));
        c.username = readString(table, "username", null);
        c.passwordB64 = readString(table, "password_b64", null);
        return c;
    }

    public String imageRef() {
        return registry + "/" + repository + ":" + tag;
    }

    public boolean needsPull(boolean imagePresentLocally) {
        return switch (policy) {
            case ALWAYS -> true;
            case NEVER -> false;
            case IF_NOT_PRESENT -> !imagePresentLocally;
        };
    }

    public String authHeader() {
        if (username == null || passwordB64 == null) return null;
        String token = username + ":" + new String(Base64.getDecoder().decode(passwordB64));
        return "Basic " + Base64.getEncoder().encodeToString(token.getBytes());
    }

    public List<String> validate() {
        List<String> issues = new ArrayList<>();
        if (repository == null || repository.isBlank()) issues.add("repository required");
        if (tag == null || tag.isBlank()) issues.add("tag required");
        return issues;
    }

    public TomlTable toTable() {
        TomlTable t = new TomlTable();
        t.put("registry", new TomlString(registry));
        t.put("repository", new TomlString(repository));
        t.put("tag", new TomlString(tag));
        t.put("pull_policy", new TomlString(policy.name().toLowerCase()));
        return t;
    }
}
