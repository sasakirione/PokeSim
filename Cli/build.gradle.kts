plugins {
    kotlin("jvm")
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
