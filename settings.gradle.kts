pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "loop"

include(":shared")
include(":server")

// Docker build serveru nastavuje LOOP_SKIP_ANDROID=true, aby nepotřeboval Android SDK.
if (System.getenv("LOOP_SKIP_ANDROID") != "true") {
    include(":androidApp")
}
