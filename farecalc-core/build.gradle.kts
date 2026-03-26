plugins {
    alias(libs.plugins.kotlin.jvm)
}

dependencies {
    implementation(libs.neo4j.java.driver)
    testImplementation(libs.kotlin.test.junit)
}