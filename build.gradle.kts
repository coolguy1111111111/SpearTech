plugins {
    id("net.fabricmc.fabric-loom-remap") version "1.14-SNAPSHOT"
}

group = "babou.speartech"
version = "2.0.0"

base {
    archivesName = "spear-tech"
}

repositories {
    maven("https://maven.meteordev.org/releases") {
        name = "Meteor Releases"
    }

    maven("https://maven.meteordev.org/snapshots") {
        name = "Meteor Snapshots"
    }
}

dependencies {
    minecraft("com.mojang:minecraft:1.21.11")
    mappings(loom.officialMojangMappings())
    modImplementation("net.fabricmc:fabric-loader:0.18.2")
    modImplementation("meteordevelopment:meteor-client:1.21.11-SNAPSHOT")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

tasks.processResources {
    val values = mapOf(
        "version" to project.version,
        "minecraft_version" to "~1.21.11",
        "jdk_version" to "21"
    )

    inputs.properties(values)

    filesMatching("fabric.mod.json") {
        expand(values)
    }
}
