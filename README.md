# Multi-Module Java 21 Enterprise Template

A state-of-the-art, production-ready Java 21 project template designed for critical software development. This template provides enterprise-grade tooling, security, automation, and development infrastructure following industry best practices.

## Key Features

### **Core Technologies**

- **Java 21** with preview features enabled
- **Gradle Kotlin DSL** with performance optimizations
- **Multi-module architecture** (core, service)
- **Spring Boot 3.3.4** with security and validation
- **Latest dependency versions** with security updates

### **Code Quality & Standards**

- **Spotless** code formatting (Palantir Java Format)
- **Checkstyle** comprehensive linting rules
- **SpotBugs** static analysis with SARIF reporting
- **JaCoCo** code coverage with aggregated reports
- **Warnings as errors** for maximum code stability

### **Security & DevOps**

- **GitHub Actions CI/CD** with multi-Java version testing
- **OWASP Dependency Check** vulnerability scanning
- **Docker support** with multi-stage builds and security hardening
- **Gradle wrapper validation** and security checks
- **Container-optimized JVM settings**

### **Performance & Monitoring**

- **Gradle build caching** and parallel execution
- **JVM performance tuning** (G1GC, container-aware)
- **Spring Boot Actuator** with health checks and metrics
- **Prometheus metrics** integration
- **Build performance insights** with Gradle Enterprise/Develocity

### **Development Experience**

- **IntelliJ IDEA** pre-configured settings
- **Multi-environment profiles** (local, docker, production)
- **Docker Compose** for local development
- **Comprehensive documentation** and troubleshooting guides

## Project Structure

```
java-multimodule-template/
├── build.gradle.kts                 # Root build configuration with performance opts
├── settings.gradle.kts              # Multi-module setup with Gradle Enterprise
├── gradle.properties                # Build performance and JVM tuning
├── .jvmopts                         # JVM optimization flags for Java 21
├── Dockerfile                       # Multi-stage Docker build
├── docker-compose.yml               # Local development environment
├── .github/workflows/ci.yml         # CI/CD pipeline with security scanning
├── gradle/                          # Gradle configuration files
│   ├── license-header.txt           # License header template
│   ├── checkstyle.xml               # Comprehensive Checkstyle rules
│   ├── spotbugs-exclude.xml         # SpotBugs exclusions with examples
│   └── dependency-suppression.xml   # OWASP dependency check suppressions
├── core/                            # Core business logic module
│   ├── build.gradle.kts             # Core dependencies with validation API
│   └── src/
│       ├── main/java/               # Core implementation
│       └── test/java/               # Core tests
├── service/                         # Service layer module
│   ├── build.gradle.kts             # Spring Boot with security & validation
│   └── src/
│       ├── main/java/               # Service implementation
│       └── main/resources/
│           └── application.yml      # Multi-profile configuration
├── .idea/                           # IntelliJ IDEA configuration (Java 21)
├── .dockerignore                    # Docker build optimization
├── scripts/                         # Utility scripts
│   └── check-port.sh                # Port conflict troubleshooting script
└── README.md                        # This documentation
```

## Quick Start

### Prerequisites

- **Java 21** (JDK 21 or later) - Required for preview features
- **Docker** (optional) - For containerization and local development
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
   - Rename packages in `src/` directories from `com.example.template` to your organization
   - Update license header in `gradle/license-header.txt`
   - Modify `service/src/main/resources/application.yml` with your app settings

3. **Verify setup:**

   ```bash
   # Full build with all quality checks
   ./gradlew clean build

   # Run with Spring Boot
   ./gradlew :service:bootRun

   # Build and run with Docker
   docker-compose up --build
   ```

## Available Gradle Tasks

### Build Tasks

```bash
./gradlew clean          # Clean build directories
./gradlew build          # Full build with tests and checks
./gradlew test           # Run all tests
./gradlew check          # Run all verification tasks (includes security scans)
```

### Code Quality & Formatting

```bash
./gradlew format         # Apply code formatting to all files
./gradlew formatCheck    # Check if code is properly formatted
./gradlew lint           # Run all linting checks (Checkstyle + SpotBugs)
./gradlew checkstyleMain # Run Checkstyle on main sources
./gradlew spotbugsMain   # Run SpotBugs static analysis
```

### Security & Dependencies

```bash
./gradlew dependencyCheckAnalyze  # Run OWASP dependency vulnerability scan
./gradlew dependencies            # Show dependency tree
./gradlew dependencyInsight --dependency <name>  # Analyze specific dependency
```

### Testing and Coverage

```bash
./gradlew test                    # Run tests with Java 21 preview features
./gradlew jacocoTestReport        # Generate coverage reports per module
./gradlew aggregateTestReport     # Generate aggregated coverage report
```

### Docker & Deployment

```bash
# Docker operations
docker build -t my-app .         # Build Docker image
docker-compose up --build        # Run with Docker Compose
docker-compose down               # Stop containers

# Spring Boot operations
./gradlew :service:bootRun        # Run Spring Boot application locally
./gradlew :service:bootJar        # Build executable JAR
```

### Performance Analysis

```bash
./gradlew build --profile         # Generate build performance report
./gradlew build --scan            # Generate build scan (requires --scan agreement)
./gradlew --parallel              # Enable parallel execution
```

### Module-Specific Tasks

```bash
./gradlew :core:build            # Build only core module
./gradlew :service:build         # Build only service module
./gradlew :service:bootRun       # Run Spring Boot application
```

## Security & Quality Standards

### Code Formatting & Style

- **Palantir Java Format** for consistent code style
- **Automatic import organization** and trailing whitespace removal
- **License headers** automatically applied to all source files
- **Warnings treated as errors** for maximum code stability
- **Java 21 preview features** enabled with proper compiler flags

### Static Analysis & Linting

- **Checkstyle**: Comprehensive style checking with industry standards
- **SpotBugs**: Advanced static analysis with SARIF output for GitHub integration
- **OWASP Dependency Check**: Vulnerability scanning with configurable CVSS thresholds
- **Maximum method length**: 150 lines
- **Maximum parameter count**: 7

### Security Measures

- **Dependency vulnerability scanning** with automated reporting
- **Docker security hardening** (non-root user, minimal attack surface)
- **Container security** optimizations and health checks
- **Secure dependency management** with latest versions
- **Gradle wrapper validation** in CI/CD pipeline

### Testing Standards

- **JUnit 5** with Java 21 preview feature support
- **AssertJ** for fluent and readable assertions
- **Mockito 5.x** with Jupiter integration
- **Testcontainers** for integration testing
- **Parallel test execution** for performance
- **Code coverage** with JaCoCo aggregated reporting

## CI/CD & DevOps

### GitHub Actions Pipeline

The template includes a comprehensive CI/CD pipeline with:

- **Multi-Java version testing** (Java 21 & 23)
- **Gradle wrapper validation** for security
- **Parallel job execution** for performance
- **Code quality checks** with SpotBugs SARIF integration
- **Security vulnerability scanning** with OWASP dependency check
- **Test reporting** with detailed failure analysis
- **Coverage reporting** with Codecov integration
- **Build artifact management** with retention policies

### Docker Support

- **Multi-stage builds** for optimized images
- **Security hardening** with non-root user and minimal dependencies
- **Health checks** and proper signal handling
- **JVM container optimization** with G1GC and memory management
- **Docker Compose** for local development with database examples

## IDE Configuration

### IntelliJ IDEA

The template includes pre-configured IntelliJ settings optimized for Java 21:

- **Java 21** project SDK with preview features enabled
- **Gradle** build system integration with performance optimizations
- **Code style** matching Palantir Java Format
- **Compiler settings** with preview features and parameter names
- **Import organization** rules and module structure recognition

To import:

1. Open IntelliJ IDEA
2. File → Open → Select project root directory
3. Trust the Gradle project when prompted
4. Gradle will automatically configure modules and dependencies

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

Run these commands to verify the complete template setup:

```bash
# Clean build with all optimizations
./gradlew clean
- [x] Expected: BUILD SUCCESSFUL
- [x] Parallel execution enabled
- [x] Build cache cleared

# Full build with security and quality checks
./gradlew build
- [x] Expected: BUILD SUCCESSFUL
- [x] All tests pass with Java 21 preview features
- [x] Code coverage reports generated
- [x] Checkstyle and SpotBugs checks pass
- [x] Dependency vulnerability scan completes
- [x] All modules built successfully

# Code formatting verification
./gradlew formatCheck
- [x] Expected: BUILD SUCCESSFUL
- [x] All files properly formatted with Palantir Java Format
- [x] License headers applied
- [x] Import organization correct

# Security and dependency analysis
./gradlew dependencyCheckAnalyze
- [x] Expected: BUILD SUCCESSFUL
- [x] No high-severity vulnerabilities
- [x] Dependency report generated

# Comprehensive quality checks
./gradlew check
- [x] Expected: BUILD SUCCESSFUL
- [x] All static analysis passes
- [x] No style violations
- [x] No SpotBugs issues
- [x] Test coverage meets standards

# Docker build verification
docker build -t template-test .
- [x] Expected: Image built successfully
- [x] Security hardening applied
- [x] Multi-stage build optimized

# Application startup test
./gradlew :service:bootRun &
curl -f http://localhost:8080/actuator/health
- [x] Expected: {"status":"UP"}
- [x] Spring Boot starts successfully
- [x] Actuator endpoints accessible
```

## Performance & Monitoring

### Build Performance Optimizations

- **Gradle daemon** enabled with optimized JVM settings
- **Parallel execution** across modules and tasks
- **Build caching** for faster incremental builds
- **Gradle Enterprise/Develocity** integration for build insights
- **Optimized dependency resolution** with version catalogs

### Application Monitoring

- **Spring Boot Actuator** with comprehensive health checks
- **Prometheus metrics** endpoint for monitoring integration
- **Multi-profile configuration** (local, docker, production)
- **Structured logging** with configurable levels
- **JVM performance tuning** for container environments

## Generated Artifacts

After running builds, you'll find:

```
your-project-name/
├── build/                           # Root build artifacts
│   ├── reports/
│   │   ├── checkstyle/             # Style violation reports
│   │   ├── spotbugs/               # Security and bug analysis (HTML + SARIF)
│   │   ├── jacoco/                 # Code coverage reports
│   │   ├── dependency-check/       # Vulnerability scan results
│   │   └── profile/                # Build performance analysis
├── core/build/                      # Core module artifacts
│   ├── libs/core.jar               # Core library JAR
│   └── jacoco/                     # Module-specific coverage
├── service/build/                   # Service module artifacts
│   ├── libs/service.jar            # Spring Boot executable JAR
│   └── distributions/              # Distribution packages
└── .gradle/                         # Gradle cache and metadata
```

## Troubleshooting

### Common Issues

1. **Port 8080 already in use:**
   ```bash
   # Check what's using the port
   lsof -i :8080

   # Use the provided script for automated cleanup
   ./scripts/check-port.sh

   # Or manually kill the process
   kill <PID>

   # Alternative: Use a different port
   SERVER_PORT=8081 ./gradlew :service:bootRun
   ```

2. **Java version mismatch:**
   ```bash
   ./gradlew --version
   # Ensure Gradle is using Java 21+ with preview features
   java --version  # Verify system Java version
   ```

3. **Permission denied on gradlew:**
   ```bash
   chmod +x gradlew
   ```

4. **IDE not recognizing modules:**
   - Refresh Gradle project in IDE (Ctrl+Shift+O in IntelliJ)
   - Verify `.idea/gradle.xml` includes all modules
   - Re-import Gradle project if needed

5. **Preview feature compilation errors:**
   ```bash
   # Ensure Java 21+ is used and preview features are enabled
   ./gradlew clean build --info
   ```

6. **Docker build issues:**
   ```bash
   # Check Docker daemon and build context
   docker system info
   docker build --no-cache -t template-test .
   ```

7. **Security scan false positives:**
   - Review `gradle/dependency-suppression.xml`
   - Add specific CVE suppressions for false positives
   - Update dependency versions to resolve known vulnerabilities

8. **Application startup failures:**
   ```bash
   # Check application logs
   ./gradlew :service:bootRun --info

   # Verify configuration
   ./gradlew :service:bootRun --debug

   # Test with different profile
   SPRING_PROFILES_ACTIVE=local ./gradlew :service:bootRun
   ```

### Performance Optimization

1. **Build performance:**

   ```bash
   ./gradlew build --profile --parallel
   # Review build/reports/profile/profile-*.html
   ```

2. **Memory optimization:**
   ```bash
   # Adjust gradle.properties for your system
   org.gradle.jvmargs=-Xmx4g -XX:MaxMetaspaceSize=1g
   ```

## What's Included Out of the Box

This template provides everything needed for enterprise Java development:

### **Infrastructure & Automation**

- Complete CI/CD pipeline with GitHub Actions
- Docker containerization with security best practices
- Dependency vulnerability scanning and reporting
- Build performance optimization and monitoring
- Multi-environment configuration management

### **Code Quality & Security**

- Comprehensive linting and static analysis
- Automated code formatting and license management
- Security-hardened dependency management
- Test automation with coverage reporting
- Java 21 optimization with preview features

### **Developer Experience**

- Pre-configured IDE settings for immediate productivity
- Comprehensive documentation and troubleshooting guides
- Performance-optimized build system
- Local development environment with Docker Compose
- Extensive Gradle task automation

## License & Contributing

### License

Update the license header in `gradle/license-header.txt` according to your organization's requirements. The template uses a placeholder that should be customized.

### Contributing Guidelines

1. **Code Style**: Follow Palantir Java Format (automatically enforced by Spotless)
2. **Testing**: Ensure all tests pass with `./gradlew test`
3. **Quality Gates**: Run full verification with `./gradlew check`
4. **Security**: Address any vulnerability scan findings
5. **Documentation**: Update relevant documentation for changes
6. **Preview Features**: Leverage Java 21 features appropriately

### Getting Help

- Check the troubleshooting section above
- Review build reports in `build/reports/`
- Use `./gradlew --help` for Gradle assistance
- Enable `--info` or `--debug` flags for detailed build output

---

**Ready to build enterprise-grade Java applications with confidence!**

