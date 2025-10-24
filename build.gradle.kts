plugins {
    `kotlin-dsl`
    `java-gradle-plugin`
    `maven-publish`
    kotlin("jvm") version "2.2.20"
}

group = "studio.mevera.qprotect"
version = "2.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("me.lucko:jar-relocator:1.7")
}

kotlin {
    jvmToolchain(8)
}

gradlePlugin {
    plugins {
        create("qprotect-gradle-plugin") {
            id = "studio.mevera.qprotect"
            displayName = "qProtect Plugin"
            implementationClass = "studio.mevera.qprotect.QProtect"
            description = "A Gradle plugin for qProtect 2.0 obfuscation."
            tags.set(listOf())
        }
    }
}

publishing {
    repositories {
        maven {
            name = "GraveMC"
            url = uri("https://repo.gravemc.net/releases")
            credentials {
                username = findProperty("gravemc.repo.user") as String? ?: System.getenv("REPO_USER")
                password = findProperty("gravemc.repo.password") as String? ?: System.getenv("REPO_PASSWORD")
            }
        }
    }
}
