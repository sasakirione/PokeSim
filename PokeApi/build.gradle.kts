plugins {
    kotlin("jvm")
    kotlin("plugin.serialization")
}

dependencies {
    implementation(project(":Core"))
    testImplementation(libs.kotlin.test)
    // Ktor client for HTTP requests
    implementation(libs.bundles.ktor.client)
    // Kotlinx serialization for JSON parsing
    implementation(libs.kotlinx.serialization.json)
}

kotlin {
    jvmToolchain(20)
}
