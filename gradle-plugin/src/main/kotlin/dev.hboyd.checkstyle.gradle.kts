import dev.hboyd.checkstyle.gradle.CheckstyleConfigVersions

/*
 * Applies Gradle's checkstyle plugin with the shared dev.hboyd configuration.
 *
 * Project specific suppressions are read from .checkstyle/suppressions.xml when that file exists.
 */

plugins {
    checkstyle
}

val checkstyleConfig = configurations.dependencyScope("hboydCheckstyleConfig") {
    description = "The shared dev.hboyd Checkstyle configuration artifact."
}

val checkstyleConfigFiles = configurations.resolvable("hboydCheckstyleConfigFiles") {
    description = "Resolves the shared dev.hboyd Checkstyle configuration artifact."
    extendsFrom(checkstyleConfig.get())
    isTransitive = false
}

dependencies {
    checkstyleConfig(CheckstyleConfigVersions.CONFIG_DEPENDENCY)

    checkstyle(CheckstyleConfigVersions.CONFIG_DEPENDENCY)
}

checkstyle {
    toolVersion = CheckstyleConfigVersions.CHECKSTYLE_VERSION
    config = resources.text.fromArchiveEntry(checkstyleConfigFiles, CheckstyleConfigVersions.CONFIG_PATH)
    configProperties = mapOf("configDirectory" to file(".checkstyle").absolutePath)
    maxWarnings = 0
}
