plugins {
    `java-library`
}

dependencies {
    // Core module
    api(project(":querydsl-mysql-json-core"))

    // OpenFeign QueryDSL SQL (maintained fork)
    api(libs.querydsl.sql)

    // JetBrains Annotations
    compileOnly(libs.jetbrains.annotations)

    // Testing
    testImplementation(platform(libs.junit.bom))
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.platform.launcher)

    // Testcontainers for integration tests
    testImplementation(platform(libs.testcontainers.bom))
    testImplementation(libs.testcontainers.core)
    testImplementation(libs.testcontainers.mysql)
    testImplementation(libs.testcontainers.junit.jupiter)

    // MySQL for Tests
    testImplementation(libs.mysql.connector)

    // OpenFeign QueryDSL SQL Codegen
    testImplementation(libs.querydsl.sql.codegen)

    // Assertions
    testImplementation(libs.assertj.core)

    // HikariCP for connection pooling in tests
    testImplementation(libs.hikaricp)
}
