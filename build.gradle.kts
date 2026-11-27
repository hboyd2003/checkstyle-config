import net.kyori.indra.IndraExtension

plugins {
    `java-library`
    `maven-publish`
    checkstyle
    alias(libs.plugins.indra)
    alias(libs.plugins.indraPublishing)
    alias(libs.plugins.indraPublishingGradlePlugin) apply false
    alias(libs.plugins.gitSimpleSemver)
}

description = "Shared Checkstyle configuration for hboyd2003 projects"

dependencies {
    implementation(libs.checkstyle)
}

val sharedConfig = file("src/main/resources/dev/hboyd/checkstyle/checkstyle.xml")
val checkstyleVersion = libs.versions.checkstyle.get()

allprojects {
    plugins.withId("net.kyori.indra") {
        extensions.configure<IndraExtension> {
            javaVersions {
                target(21)
            }

            github("hboyd2003", "checkstyle-config") {
                ci(true)
                publishing(false)
            }

            publishReleasesTo("hboydDev", "https://repo.hboyd.dev/releases")
            publishSnapshotsTo("hboydDev", "https://repo.hboyd.dev/snapshots")

            lgpl3OrLaterLicense()

            signWithKeyFromPrefixedProperties("hboyd")

            configurePublications {
                pom {
                    developers {
                        developer {
                            id = "hboyd"
                            timezone = "America/New_York"
                        }
                    }
                }
            }
        }
    }

    // Every project is checked with the configuration it publishes
    plugins.withId("checkstyle") {
        extensions.configure<CheckstyleExtension> {
            toolVersion = checkstyleVersion
            config = resources.text.fromFile(sharedConfig)
            maxWarnings = 0
        }
    }
}

checkstyle {
    configDirectory = layout.projectDirectory.dir("src/fixtures")
}

// Validates the Checkstyle against a known good source
val checkstyleFixtures = tasks.register<Checkstyle>("checkstyleFixtures") {
    description = "Checks the fixture sources with the shared configuration."
    group = LifecycleBasePlugin.VERIFICATION_GROUP
    source("src/fixtures/java")
    include("**/*.java")
    classpath = files()
    configProperties = mapOf("configDirectory" to file("src/fixtures").absolutePath)
}

tasks.check {
    dependsOn(checkstyleFixtures)
}
