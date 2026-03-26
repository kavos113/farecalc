plugins {
    alias(libs.plugins.kotlin.jvm)
    application
}

application {
    mainClass = "com.example.kavos113.SeedKt"
}

dependencies {
    implementation(project(":farecalc-core"))
    testImplementation(libs.kotlin.test.junit)
}

tasks.jar {
    manifest {
        attributes["Main-Class"] = application.mainClass
    }
}