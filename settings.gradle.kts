
pluginManagement {
    repositories {
        gradlePluginPortal()
        maven("https://papermc.io/repo/repository/maven-public/")
        mavenCentral()
    }

    plugins {
        id("org.jetbrains.kotlin.jvm") version "1.6.10"
        id("com.github.johnrengelman.shadow") version "7.1.2"
        id("io.papermc.paperweight.userdev") version "1.3.8"
    }
}

rootProject.name = "xc-plugin"

include("xc", "xv")
