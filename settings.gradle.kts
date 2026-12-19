pluginManagement {
    repositories {
        google()
        maven {
            name = "GoogleMavenAlias"
            url = uri("https://maven.google.com")
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        maven {
            name = "GoogleMavenAlias"
            url = uri("https://maven.google.com")
        }
        mavenCentral()
    }
}

rootProject.name = "ToneEq"
include(":app")
