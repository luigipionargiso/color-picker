// :core:color: color science in pure Kotlin (no Android), unit-tested on the JVM.

plugins {
    // No version and no catalog alias: the root build.gradle.kts already puts the Kotlin Gradle
    // plugin on the classpath, and Gradle refuses a version for a plugin that is already there.
    // This module uses the same Kotlin version as :app.
    id("org.jetbrains.kotlin.jvm")
    alias(libs.plugins.detekt)
}

kotlin {
    // Compile with JDK 17 on every machine, like :app.
    jvmToolchain(17)
    // Public declarations must say `public` and declare their types, so the API is deliberate.
    explicitApi()
}

// Static analysis, configured as in :app (see docs/BUILD.md).
detekt {
    buildUponDefaultConfig = true
    config.setFrom(rootProject.file("config/detekt/detekt.yml"))
}

// By default `check` runs the plain `detekt` task, which skips type resolution.
tasks.named("check") {
    setDependsOn(dependsOn.filterNot { it is TaskProvider<*> && it.name == "detekt" })
    dependsOn("detektMain", "detektTest")
}

// Run tests on the JUnit Platform (JUnit 6), not the old JUnit 4 runner.
tasks.test {
    useJUnitPlatform()
}

dependencies {
    testImplementation(platform(libs.junit.bom))
    testImplementation(libs.junit.jupiter)
    testImplementation(libs.truth)
    // Gradle 9 no longer provides the JUnit Platform launcher by itself.
    testRuntimeOnly(libs.junit.platform.launcher)
}
