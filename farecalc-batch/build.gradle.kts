plugins {
    alias(libs.plugins.kotlin.jvm)
    application
}

application {
    mainClass = "SeedKt"
}

dependencies {
    implementation(project(":farecalc-core"))
    testImplementation(libs.kotlin.test.junit)
}