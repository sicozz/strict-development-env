# Multi-Module Java 21 Project Template

A production-ready, multi-module Java 21 project template adhering to critical software industry standards. This template includes comprehensive build tooling, code formatting, linting, testing, IDE configuration, and version control setup using Gradle with Kotlin DSL.

## Features

- **Java 21** with Gradle Kotlin DSL
- **Multi-module architecture** (core, service)
- **Code formatting** with Spotless and Google Java Format
- **Linting** with Checkstyle and SpotBugs
- **Testing** with JUnit 5, AssertJ, and Mockito
- **Code coverage** with JaCoCo
- **IntelliJ IDEA** configuration
- **Spring Boot** integration in service module

## Project Structure

```
java-multimodule-template/
├── build.gradle.kts                 # Root build configuration
├── settings.gradle.kts               # Multi-module setup
├── gradle/                          # Gradle configuration files
│   ├── license-header.txt           # License header template
│   ├── checkstyle.xml              # Checkstyle rules
│   └── spotbugs-exclude.xml         # SpotBugs exclusions
├── core/                            # Core business logic module
│   ├── build.gradle.kts
│   └── src/
│       ├── main/java/               # Core implementation
│       └── test/java/               # Core tests
├── service/                         # Service layer module
│   ├── build.gradle.kts
│   └── src/
│       ├── main/java/               # Service implementation
│       └── test/java/               # Service tests
├── .idea/                           # IntelliJ IDEA configuration
├── .gitignore                       # Git ignore rules
└── README.md                        # This file
```

## Quick Start

### Prerequisites

- **Java 21** (JDK 21 or later)
- **Git** (for version control)

### Clone and Setup

1. **Clone this template:**
   ```bash
   git clone <repository-url> your-project-name
   cd your-project-name
   ```

2. **Customize for your project:**
   - Update `settings.gradle.kts`: Change `rootProject.name`
   - Update `build.gradle.kts`: Change `group` property
   - Rename packages in `src/` directories from `com.palantir.template` to your organization
   - Update license header in `gradle/license-header.txt`

3. **Verify setup:**
   ```bash
   ./gradlew clean build
   ```

## Available Gradle Tasks

### Build Tasks
```bash
./gradlew clean          # Clean build directories
./gradlew build          # Full build with tests and checks
./gradlew test           # Run all tests
./gradlew check          # Run all verification tasks
```

### Code Formatting
```bash
./gradlew format         # Apply code formatting to all files
./gradlew formatCheck    # Check if code is properly formatted (fails build if not)
```

### Linting
```bash
./gradlew lint           # Run all linting checks (Checkstyle + SpotBugs)
./gradlew checkstyleMain # Run Checkstyle on main sources
./gradlew checkstyleTest # Run Checkstyle on test sources
./gradlew spotbugsMain   # Run SpotBugs on main sources
./gradlew spotbugsTest   # Run SpotBugs on test sources
```

### Testing and Coverage
```bash
./gradlew test                    # Run tests
./gradlew jacocoTestReport        # Generate coverage reports per module
./gradlew aggregateTestReport     # Generate aggregated coverage report
```

### Performance Analysis
```bash
./gradlew build --profile         # Generate detailed build performance report
./gradlew dependencies            # Show dependency tree
./gradlew dependencyInsight --dependency <name>  # Analyze specific dependency
```

### Module-Specific Tasks
```bash
./gradlew :core:build            # Build only core module
./gradlew :service:build         # Build only service module
./gradlew :service:bootRun       # Run Spring Boot application
```

## Code Quality Standards

### Formatting
- **Palantir Java Format** for consistent code style
- **Automatic import organization**
- **License headers** on all source files
- **Warnings treated as errors** for maximum code stability

### Linting Rules
- **Checkstyle**: Comprehensive style checking with industry standards
- **SpotBugs**: Static analysis for bug detection
- **Maximum method length**: 150 lines
- **Maximum parameter count**: 7

### Testing Standards
- **JUnit 5** for unit testing
- **AssertJ** for fluent assertions
- **Mockito** for mocking
- **Minimum coverage**: Tracked but not enforced (configurable)

## IDE Configuration

### IntelliJ IDEA
The template includes pre-configured IntelliJ settings:
- **Java 21** project SDK
- **Gradle** build system integration
- **Code style** matching Google Java Format
- **Import organization** rules
- **Module structure** recognition

To import:
1. Open IntelliJ IDEA
2. File → Open → Select project root directory
3. Trust the Gradle project when prompted

## Customization Guide

### Adding New Modules
1. Create module directory: `mkdir new-module`
2. Add to `settings.gradle.kts`: `include("new-module")`
3. Create `new-module/build.gradle.kts` with module configuration
4. Update root `build.gradle.kts` dependencies if needed

### Modifying Code Style
- **Spotless configuration**: Edit `spotless` block in `build.gradle.kts`
- **Checkstyle rules**: Modify `gradle/checkstyle.xml`
- **SpotBugs exclusions**: Update `gradle/spotbugs-exclude.xml`
- **IntelliJ style**: Edit `.idea/codeStyles/Project.xml`

### Updating Dependencies
- **Version management**: Update version numbers in module `build.gradle.kts` files
- **New dependencies**: Add to appropriate module's `dependencies` block
- **Plugin versions**: Update in root `build.gradle.kts`

## Verification Commands

Run these commands to verify the template setup:

```bash
# Clean build
./gradlew clean
✓ Expected: BUILD SUCCESSFUL

# Full build with all checks
./gradlew build
✓ Expected: BUILD SUCCESSFUL
✓ All tests pass
✓ Code coverage reports generated
✓ Checkstyle and SpotBugs checks pass

# Code formatting check
./gradlew formatCheck
✓ Expected: BUILD SUCCESSFUL
✓ All files properly formatted

# Apply formatting
./gradlew format
✓ Expected: BUILD SUCCESSFUL
✓ Code formatted according to Google Java Format

# Run linting
./gradlew lint
✓ Expected: BUILD SUCCESSFUL
✓ No style violations
✓ No SpotBugs issues

# Run tests with coverage
./gradlew test aggregateTestReport
✓ Expected: BUILD SUCCESSFUL
✓ All tests pass
✓ Coverage report generated in build/reports/jacoco/aggregateTestReport/
```

## Directory Layout After Setup

```
your-project-name/
├── build/                           # Generated build artifacts
│   ├── reports/
│   │   ├── checkstyle/             # Checkstyle reports
│   │   ├── spotbugs/               # SpotBugs reports
│   │   ├── jacoco/                 # Coverage reports
│   │   └── profile/                # Build performance reports (--profile)
├── core/
│   └── build/                       # Core module build artifacts
├── service/
│   └── build/                       # Service module build artifacts
└── [all template files...]
```

## Troubleshooting

### Common Issues

1. **Java version mismatch:**
   ```bash
   ./gradlew --version
   # Ensure Gradle is using Java 21
   ```

2. **Permission denied on gradlew:**
   ```bash
   chmod +x gradlew
   ```

3. **IDE not recognizing modules:**
   - Refresh Gradle project in IDE
   - Verify `.idea/gradle.xml` includes all modules

4. **Formatting failures:**
   ```bash
   ./gradlew format  # Apply formatting first
   ./gradlew formatCheck  # Then verify
   ```

5. **Build performance issues:**
   ```bash
   ./gradlew build --profile  # Generate performance report
   # Check build/reports/profile/profile-*.html for analysis
   ```

## License

Update the license header in `gradle/license-header.txt` according to your organization's requirements.

## Contributing

1. Follow the established code style (enforced by Spotless)
2. Ensure all tests pass: `./gradlew test`
3. Run full verification: `./gradlew build`
4. Update documentation as needed