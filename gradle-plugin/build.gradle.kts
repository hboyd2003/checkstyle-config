plugins {
    `kotlin-dsl`
    id("net.kyori.indra")
    id("net.kyori.indra.publishing.gradle-plugin")
}

description = "Gradle plugin that applies the shared dev.hboyd Checkstyle configuration"

gradlePlugin {
    website = "https://github.com/hboyd2003/checkstyle-config"
    vcsUrl = "https://github.com/hboyd2003/checkstyle-config"
    plugins.named("dev.hboyd.checkstyle") {
        displayName = "dev.hboyd Checkstyle"
        description = project.description
    }
}

val generateTemplates = tasks.register<Sync>("generateTemplates") {
    val configVersion = providers.provider { project.version.toString().substringBefore('+') }
    val checkstyleVersion = libs.versions.checkstyle.get()
    inputs.property("configVersion", configVersion)
    inputs.property("checkstyleVersion", checkstyleVersion)

    from("src/main/templates")
    into(layout.buildDirectory.dir("generated/sources/templates/kotlin/main"))
    filesMatching("**/*.kt") {
        expand("configVersion" to configVersion.get(), "checkstyleVersion" to checkstyleVersion)
    }
}

kotlin.sourceSets.main {
    kotlin.srcDir(generateTemplates)
}
