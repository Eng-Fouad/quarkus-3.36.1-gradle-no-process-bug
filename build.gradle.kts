plugins {
    java
    alias(libs.plugins.quarkus)
}

group = "io.fouad"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation(platform(libs.quarkus.bom))
    implementation(libs.quarkus.arc)
}