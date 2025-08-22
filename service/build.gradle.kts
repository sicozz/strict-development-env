plugins {
    id("java-library")
    id("application")
}

description = "Service layer and application entry point"

dependencies {
    implementation(project(":core"))
    
    implementation("org.springframework.boot:spring-boot-starter:3.2.3")
    implementation("org.springframework.boot:spring-boot-starter-web:3.2.3")
    implementation("org.springframework.boot:spring-boot-starter-actuator:3.2.3")
    implementation("ch.qos.logback:logback-classic:1.4.14")
    
    testImplementation("org.springframework.boot:spring-boot-starter-test:3.2.3")
    testImplementation("org.testcontainers:junit-jupiter:1.19.6")
}

application {
    mainClass.set("com.palantir.template.service.Application")
}