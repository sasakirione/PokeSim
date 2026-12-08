plugins {
    kotlin("jvm") version "2.5.0"
}

dependencies {
    implementation(libs.clikt)
    implementation(project(":Core"))
    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.bundles.arrow)
    testImplementation(libs.kotlin.test)
}

kotlin {
    jvmToolchain(20)
}
