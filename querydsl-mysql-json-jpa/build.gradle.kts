plugins {
    `java-library`
}

// Spring Boot version used for the JPA integration tests; CI overrides it with -PspringBootVersion.
val springBootVersion = providers.gradleProperty("springBootVersion").orElse(libs.versions.spring.boot)

dependencies {
    // Core module
    api(project(":querydsl-mysql-json-core"))

    // OpenFeign QueryDSL JPA (maintained fork, Jakarta-based)
    api(libs.querydsl.jpa)

    // Jakarta Persistence API
    compileOnly(libs.jakarta.persistence.baseline)

    // JetBrains annotations (for @Nullable)
    compileOnly(libs.jetbrains.annotations)

    // Spring Data JPA (for QuerydslRepositorySupport).
    // Compile against the lowest supported Spring Data API; CI verifies the oldest and newest supported Boot lines.
    compileOnly(libs.spring.data.jpa.baseline)

    // Hibernate (for FunctionContributor SPI), lowest supported version
    compileOnly(libs.hibernate.core.baseline)

    // Code Generation (for annotation processing)
    annotationProcessor(variantOf(libs.querydsl.apt) { classifier("jakarta") })
    annotationProcessor(libs.jakarta.persistence.baseline)

    // Test annotation processing (for Q-classes from test entities)
    testAnnotationProcessor(variantOf(libs.querydsl.apt) { classifier("jakarta") })
    testAnnotationProcessor(libs.jakarta.persistence.baseline)

    // Spring Boot BOM manages the test runtime (Hibernate, Jakarta Persistence, JUnit, ...)
    // so each CI leg runs against the stack that Boot version actually ships.
    testImplementation(platform("org.springframework.boot:spring-boot-dependencies:${springBootVersion.get()}"))
    testImplementation(libs.spring.boot.starter.data.jpa)
    testImplementation(libs.spring.boot.starter.test)
    testImplementation(libs.hibernate.core)
    testImplementation(libs.jakarta.persistence)
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.platform.launcher)

    // Testcontainers for integration tests
    testImplementation(platform(libs.testcontainers.bom))
    testImplementation(libs.testcontainers.core)
    testImplementation(libs.testcontainers.mysql)
    testImplementation(libs.testcontainers.junit.jupiter)

    // MySQL for Tests
    testImplementation(libs.mysql.connector)

    // Assertions
    testImplementation(libs.assertj.core)
}
