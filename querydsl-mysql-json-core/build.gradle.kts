plugins {
    `java-library`
}

dependencies {
    // OpenFeign QueryDSL Core (maintained fork)
    api(libs.querydsl.core)

    // JetBrains Annotations
    compileOnly(libs.jetbrains.annotations)

    // JSON Processing (for utilities)
    implementation(libs.jackson.databind)

    // Testing
    testImplementation(platform(libs.junit.bom))
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.platform.launcher)

    // Testcontainers
    testImplementation(platform(libs.testcontainers.bom))
    testImplementation(libs.testcontainers.core)
    testImplementation(libs.testcontainers.junit.jupiter)
    testImplementation(libs.testcontainers.mysql)

    // MySQL for Tests
    testImplementation(libs.mysql.connector)

    // QueryDSL SQL for test infrastructure
    testImplementation(libs.querydsl.sql)

    // Assertions
    testImplementation(libs.assertj.core)
}
