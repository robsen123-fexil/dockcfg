# dockcfg

dockcfg is a Java library for parsing and composing **container dock
orchestration configuration**. It targets deployment manifests that describe
dock slots, port bindings, volume mounts, health probes, and runtime overlay
wiring for container orchestration agents.

The library reads a **TOML manifest** (slot groups, nested children, probe
intervals, endpoint URIs) and optionally merges a **dockenv overlay**
(`KEY=VALUE` assignments, quoted escapes, profile-prefixed keys). A composite
pipeline parses both layers, merges TOML tables, injects overlay values into
the in-memory dock document, and runs branch reconciliation over nested slot
trees before the result is returned to callers.

Cluster resource modules (`DockVolumeMount`, `DockPortBinding`,
`DockResourceLimit`, etc.) provide distinct parsers for dock-specific
orchestration policies.

## Features

- TOML parse, table merge, and document formatting
- dockenv KEY=VALUE lexer/parser with escape decoding
- Composite `DockPipeline.compose` entry point (manifest + overlay bytes)
- Nested `DockSlot` trees with probe/route specs, validation, serialize, merge, and diff
- Cluster resource types with unique field logic per module
- JUnit unit tests for valid parse/merge paths

## Build

Requirements: JDK 17+, Maven 3.8+.

```bash
mvn test
```

## Fuzzing (WSL / Linux)

ClusterFuzzLite/Jazzer harnesses exercise dockenv, TOML, merge, format, and
the full compose pipeline. The platform build uses offline `javac` (see
`.clusterfuzzlite/build.sh`); local development may use Maven:

```bash
bash build/wsl_build.sh
```

Harnesses: `DockenvFuzzer`, `TomlFuzzer`, `TomlMergeFuzzer`, `TomlFormatFuzzer`,
`DockPipelineFuzzer`

## Quick start

```java
import io.dockcfg.DockCfg;
import io.dockcfg.dock.DockDocument;

DockDocument doc = DockCfg.compose(tomlBytes, overlayBytes);
```

## License

MIT — see [LICENSE](LICENSE).
