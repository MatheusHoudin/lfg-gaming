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
        maven("https://jitpack.io")
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven("https://jitpack.io")
    }
}

rootProject.name = "ChatAppMobile"
include(":app")
include(":core:datasource-contracts")
include(":core:domain")
include(":core:data")
include(":data:rawg")
include(":data:igdb")
include(":features:games")
include(":features:search")
include(":features:details")
include(":features:genres")
include(":features:common")
