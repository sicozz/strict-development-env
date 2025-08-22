plugins {
    id("java")
    id("com.diffplug.spotless") version "6.25.0"
    id("checkstyle")
    id("com.github.spotbugs") version "6.0.7"
    id("jacoco")
    id("jacoco-report-aggregation")
}

allprojects {
    group = "com.palantir.template"
    version = "1.0.0"
}

subprojects {
    apply(plugin = "java")
    apply(plugin = "com.diffplug.spotless")
    apply(plugin = "checkstyle")
    apply(plugin = "com.github.spotbugs")
    apply(plugin = "jacoco")

    java {
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(21))
        }
    }

    tasks.withType<JavaCompile> {
        options.compilerArgs.addAll(listOf("-Werror", "-Xlint:all", "-Xlint:-processing"))
    }

    dependencies {
        testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
        testImplementation("org.assertj:assertj-core:3.25.3")
        testImplementation("org.mockito:mockito-core:5.11.0")
        testImplementation("org.mockito:mockito-junit-jupiter:5.11.0")
    }

    tasks.test {
        useJUnitPlatform()
        finalizedBy(tasks.jacocoTestReport)
    }

    tasks.jacocoTestReport {
        dependsOn(tasks.test)
        reports {
            xml.required.set(true)
            html.required.set(true)
        }
    }

    // Spotless configuration for code formatting
    spotless {
        java {
            target("src/**/*.java")
            palantirJavaFormat("2.50.0")
            removeUnusedImports()
            trimTrailingWhitespace()
            endWithNewline()
            importOrder("java", "javax", "org", "com", "")
            licenseHeaderFile(rootProject.file("gradle/license-header.txt"))
        }
    }

    // Checkstyle configuration
    checkstyle {
        toolVersion = "10.12.7"
        configFile = rootProject.file("gradle/checkstyle.xml")
        isIgnoreFailures = false
        maxWarnings = 0
        maxErrors = 0
    }

    configurations.checkstyle {
        resolutionStrategy.capabilitiesResolution.withCapability("com.google.collections:google-collections") {
            select("com.google.guava:guava:0")
        }
    }

    // SpotBugs configuration
    spotbugs {
        effort.set(com.github.spotbugs.snom.Effort.MAX)
        reportLevel.set(com.github.spotbugs.snom.Confidence.LOW)
        excludeFilter.set(rootProject.file("gradle/spotbugs-exclude.xml"))
        ignoreFailures.set(false)
    }

    tasks.spotbugsMain {
        reports.create("html") {
            required.set(true)
            outputLocation.set(layout.buildDirectory.file("reports/spotbugs/main.html"))
        }
    }

    tasks.spotbugsTest {
        reports.create("html") {
            required.set(true)
            outputLocation.set(layout.buildDirectory.file("reports/spotbugs/test.html"))
        }
    }

    // Custom tasks
    tasks.register("format") {
        dependsOn("spotlessApply")
        group = "formatting"
        description = "Applies code formatting to all source files"
    }

    tasks.register("formatCheck") {
        dependsOn("spotlessCheck")
        group = "verification"
        description = "Checks that all source files are properly formatted"
    }

    tasks.register("lint") {
        dependsOn("checkstyleMain", "checkstyleTest", "spotbugsMain", "spotbugsTest")
        group = "verification"
        description = "Runs all linting checks"
    }

    // Ensure formatting and linting run with check
    tasks.check {
        dependsOn("formatCheck", "lint")
    }

    // Ensure clean build
    tasks.build {
        dependsOn("clean")
    }
}

tasks.register("aggregateTestReport", JacocoReport::class) {
    dependsOn(subprojects.map { it.tasks.named("test") })
    additionalSourceDirs.setFrom(subprojects.map { it.sourceSets.main.get().allSource.srcDirs })
    sourceDirectories.setFrom(subprojects.map { it.sourceSets.main.get().allSource.srcDirs })
    classDirectories.setFrom(subprojects.map { it.sourceSets.main.get().output })
    executionData.setFrom(subprojects.map { it.tasks.jacocoTestReport.get().executionData })
    reports {
        html.required.set(true)
        xml.required.set(true)
    }
}