#!/bin/bash -eu
# Offline build: no Maven/network - compile sources with javac, then Jazzer harnesses.

cd "${SRC:-.}"

mkdir -p "${OUT}/classes"

mapfile -t MAIN_SOURCES < <(find src/main/java -name '*.java' | sort)
if [[ ${#MAIN_SOURCES[@]} -eq 0 ]]; then
  echo "no Java sources under src/main/java" >&2
  exit 1
fi

javac -encoding UTF-8 -source 17 -target 17 \
  "${MAIN_SOURCES[@]}" \
  -d "${OUT}/classes"

( cd "${OUT}/classes" && jar cf "${OUT}/dockcfg.jar" . )

if declare -F compile_java_fuzzer >/dev/null 2>&1; then
  for class in DockenvFuzzer TomlFuzzer TomlMergeFuzzer TomlFormatFuzzer DockPipelineFuzzer; do
    compile_java_fuzzer "io.dockcfg.fuzz.${class}"
  done
  exit 0
fi

BUILD_CLASSPATH="${OUT}/dockcfg.jar:${JAZZER_API_PATH}"
RUNTIME_CLASSPATH="\$this_dir/dockcfg.jar:\$this_dir"

mapfile -t FUZZ_SOURCES < <(find fuzz -name '*Fuzzer.java' | sort)
javac -encoding UTF-8 -source 17 -target 17 \
  -cp "${BUILD_CLASSPATH}" \
  -d "${OUT}/classes" \
  "${FUZZ_SOURCES[@]}"

for fuzzer in fuzz/*Fuzzer.java; do
  fuzzer_basename="$(basename -s .java "${fuzzer}")"
  echo "#!/bin/sh
# LLVMFuzzerTestOneInput for fuzzer detection.
this_dir=\$(dirname \"\$0\")
LD_LIBRARY_PATH=\"\${JVM_LD_LIBRARY_PATH:-}\":\"\$this_dir\" \\
\$this_dir/jazzer_driver --agent_path=\$this_dir/jazzer_agent_deploy.jar \\
  --cp=${RUNTIME_CLASSPATH}:\$this_dir/classes \\
  --target_class=io.dockcfg.fuzz.${fuzzer_basename} \\
  --jvm_args=\"-Xmx2048m:-Djava.awt.headless=true\" \\
  \"\$@\"" > "${OUT}/${fuzzer_basename}"
  chmod +x "${OUT}/${fuzzer_basename}"
done
