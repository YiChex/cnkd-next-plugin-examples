[中文说明](README-CN.md)

# CNKD NEXT minimal V2 plugin

This repository is the smallest complete Java V2 plugin project. It registers one in-game command, `.hello`, and replies with a message. The API is compile-only, the JAR does not bundle host or engine classes, and the bytecode target is Java 11.

## Prerequisites

- JDK 17
- The Gradle version declared by this repository's Wrapper
- The CNKD Plugin API 1.3.0 JAR from a matching CNKD NEXT release
- The release's `cnkd-plugin-tool.jar` for descriptor validation and plugin lock generation

The matching API JAR is included at `minimal-plugin/libs/server-plugin-api-1.3.0.jar`. The validator can be run directly from a downloaded server package.

## Build and validate

From this repository root:

```powershell
.\gradlew.bat :minimal-plugin:clean :minimal-plugin:jar
java -jar tools/cnkd-plugin-tool.jar validate .\minimal-plugin\build\libs\cnkd-minimal-command-plugin-1.0.0.jar --server-api 1.3.0
java -jar tools/cnkd-plugin-tool.jar inspect .\minimal-plugin\build\libs\cnkd-minimal-command-plugin-1.0.0.jar
```

## Install in a test instance

1. Stop the server and back up its JAR, plugin directory, and `plugin-lock.json`.
2. Copy the example JAR to `data/plugins/`.
3. Run the release plugin tool's `matrix` command over the complete plugin directory.
4. Generate a new lock to a separate file and review that it retains every existing plugin, including EIRS.
5. Install the reviewed lock as `plugin-lock.json`, start the server, and confirm `plugins example.minimal` reports `ACTIVE`.
6. Join the lobby and send `.hello`.

Release ZIPs, Gradle output, local engine binaries, and instance data stay outside the source tree. The `java-minimal` and `kotlin-minimal` directories preserve the fuller SDK starter templates for examples.

## API boundary

V2 plugins run as trusted code in the server JVM. They are restart-loaded and must use only declared public API capabilities. This minimal sample does not access player state, native units, raw packets, or game command interception.

<!-- pr-shared smoke test -->
