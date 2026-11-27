plugins {
    java
}

group = "net.cnkd.next.examples"
version = "1.0.0"

val apiJar = file(
    providers.gradleProperty("cnkdPluginApiJar")
        .orElse("libs/server-plugin-api-1.3.0.jar")
        .get()
)

if (!apiJar.isFile) {
    throw GradleException("Missing Plugin API 1.3.0 JAR: $apiJar")
}

dependencies {
    compileOnly(files(apiJar))
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(17))
}

tasks.withType<JavaCompile>().configureEach {
    options.release.set(11)
    options.encoding = "UTF-8"
}

tasks.jar {
    archiveBaseName.set("cnkd-minimal-command-plugin")
    archiveVersion.set(project.version.toString())
}
