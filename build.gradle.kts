plugins {
    kotlin("jvm") version "2.4.0-Beta2"
    id("application")
}

dependencies {
    implementation(kotlin("reflect"))
    implementation(localGroovy())
}

application {
    mainClass.set("ReproKt")
}

kotlin {
    jvmToolchain(17)
}