package dev.hboyd.checkstyle.gradle

/**
 * Versions captured when the plugin was built, so the plugin always applies the configuration released with it.
 */
internal object CheckstyleConfigVersions {
    /** Coordinates of the configuration artifact released alongside this plugin. */
    const val CONFIG_DEPENDENCY = "dev.hboyd:checkstyle-config:${configVersion}"

    /** Checkstyle version the configuration was written for. */
    const val CHECKSTYLE_VERSION = "${checkstyleVersion}"

    /** Path of the Checkstyle configuration inside the configuration artifact. */
    const val CONFIG_PATH = "dev/hboyd/checkstyle/checkstyle.xml"
}
