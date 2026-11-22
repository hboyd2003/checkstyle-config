plugins {
    `java-library`
    `maven-publish`
    checkstyle
    alias(libs.plugins.indra)
    alias(libs.plugins.indraPublishing)
    alias(libs.plugins.gitSimpleSemver)
}

description = "Shared Checkstyle configuration for hboyd2003 projects"

dependencies {
    implementation(libs.checkstyle)
}

indra {
    javaVersions {
        target(21)
    }

    github("hboyd2003", "checkstyle") {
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

checkstyle {
    toolVersion = libs.versions.checkstyle.get()
    config = resources.text.fromFile("src/main/resources/dev/hboyd/checkstyle/checkstyle.xml")
    configDirectory = layout.projectDirectory.dir("src/fixtures")
    maxWarnings = 0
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
