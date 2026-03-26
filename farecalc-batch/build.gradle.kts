plugins {
    alias(libs.plugins.kotlin.jvm)
    application
}

application {
    mainClass = "com.github.kavos113.farecalc.batch.SeedKt"
}

dependencies {
    implementation(project(":farecalc-core"))
    testImplementation(libs.kotlin.test.junit)
}

tasks.jar {
    manifest {
        attributes["Main-Class"] = application.mainClass
    }

    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    from(
        configurations.runtimeClasspath.get().map {
            if (it.isDirectory) it else zipTree(it)
        }
    )
}