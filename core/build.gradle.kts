plugins {
    id("java-library")
}

description = "Core business logic and domain models"

dependencies {
    api("com.google.guava:guava:33.0.0-jre")
    api("org.slf4j:slf4j-api:2.0.12")
    
    implementation("org.apache.commons:commons-lang3:3.14.0")
    implementation("com.fasterxml.jackson.core:jackson-core:2.16.1")
    implementation("com.fasterxml.jackson.core:jackson-databind:2.16.1")
    
    testImplementation("ch.qos.logback:logback-classic:1.4.14")
}