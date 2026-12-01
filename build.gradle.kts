plugins {
    kotlin("jvm") version "2.4.21"
}

group = "nl.tiemenschut"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("io.github.tschut:aoc-dsl:0.4.0")
}

kotlin {
    jvmToolchain(25)
}