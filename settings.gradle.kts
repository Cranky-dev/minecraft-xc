
pluginManagement {
    repositories {
        gradlePluginPortal()
        maven("https://mvn.lumine.io/repository/maven-public/")
        maven("https://repo.papermc.io/repository/maven-public/")
        mavenCentral()
    }

    resolutionStrategy {
        eachPlugin {
            if (requested.id.id == "io.papermc.paperweight.userdev") {
                useModule(
                    "io.papermc.paperweight:paperweight-userdev:${requested.version}"
                )
            }
        }
    }

    plugins {
        id("org.jetbrains.kotlin.jvm") version "1.6.10"
        id("com.github.johnrengelman.shadow") version "7.1.2"
        id("io.papermc.paperweight.userdev") version "1.3.8"
    }
}

rootProject.name = "minecraft-xc"

include("xc", "xv")
