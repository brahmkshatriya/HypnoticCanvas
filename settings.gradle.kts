pluginManagement {
    repositories {
        if (providers.gradleProperty("useLocalNativeStack").orNull == "true") {
            mavenLocal {
                content { includeGroup("dev.brahmkshatriya.compose") }
            }
        }
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
    @Suppress("UnstableApiUsage")
    repositories {
        mavenLocal {
            content {
                includeGroup("com.materialkolor")
                if (providers.gradleProperty("useLocalNativeStack").orNull == "true") {
                    includeGroupByRegex("""dev\.brahmkshatriya\.(androidx|compose)(\..+)?""")
                }
            }
        }
        google()
        mavenCentral()
    }
}

rootProject.name = "multiplatform-library-template"
include(":lib")
include(":examples:jvm")
include(":examples:multiplatform")
include(":examples:web")
