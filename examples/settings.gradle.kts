pluginManagement {
    repositories {
        maven {
            name = "GoogleMirror"
            url = uri("https://maven-central.storage-download.googleapis.com/maven2")
        }
        gradlePluginPortal()
        maven { url = uri("https://maven.fabricmc.net") }
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version ("1.0.0")
}

dependencyResolutionManagement {
    versionCatalogs {
        create("libs") {
            from(files("../gradle/libs.versions.toml"))
        }
    }
}

include("26.1.2")
include("26.2.0")
include("26.3.0")
include("26.4.1")
