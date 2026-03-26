plugins {
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.ktor) apply false
}

allprojects {
    repositories {
        mavenCentral()
    }
}

group = "com.github.kavos113"
version = "0.0.1"


