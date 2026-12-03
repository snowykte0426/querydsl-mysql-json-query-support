import com.diffplug.gradle.spotless.SpotlessExtension
import com.vanniktech.maven.publish.DeploymentValidation
import com.vanniktech.maven.publish.MavenPublishBaseExtension

plugins {
    id("com.vanniktech.maven.publish") version "0.36.0" apply false
    id("com.diffplug.spotless") version "8.2.1" apply false
}

allprojects {
    group = "io.github.snowykte0426"
    version = "0.2.5"
}

subprojects {
    apply(plugin = "java-library")
    apply(plugin = "com.vanniktech.maven.publish")
    apply(plugin = "com.diffplug.spotless")

    dependencies {
        "testImplementation"("ch.qos.logback:logback-classic:1.4.14")
    }

    configure<JavaPluginExtension> {
        toolchain {
            languageVersion = JavaLanguageVersion.of(System.getProperty("java.toolchain.version", "25"))
        }
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    tasks.withType<JavaCompile> {
        options.encoding = "UTF-8"
        options.release.set(17)
    }

    tasks.withType<Test> {
        useJUnitPlatform()
        systemProperty("test.mysql.image", System.getProperty("test.mysql.image", "mysql:8.0.33"))
    }

    configure<MavenPublishBaseExtension> {
        publishToMavenCentral(true, DeploymentValidation.PUBLISHED)
        if (System.getenv("JITPACK") == null) {
            signAllPublications()
        }

        pom {
            name.set("QueryDSL MySQL JSON Query Support - ${project.name}")
            description.set("A QueryDSL extension for MySQL JSON query support - ${project.name} module")
            url.set("https://github.com/snowykte0426/querydsl-mysql-json-query-support")
            inceptionYear.set("2026")

            licenses {
                license {
                    name.set("MIT License")
                    url.set("https://opensource.org/licenses/MIT")
                }
            }

            developers {
                developer {
                    id.set("snowykte0426")
                    name.set("Kim Tae Eun")
                    email.set("snowykte0426@naver.com")
                }
            }

            scm {
                connection.set("scm:git:git://github.com/snowykte0426/querydsl-mysql-json-query-support.git")
                developerConnection.set("scm:git:ssh://github.com:snowykte0426/querydsl-mysql-json-query-support.git")
                url.set("https://github.com/snowykte0426/querydsl-mysql-json-query-support")
            }
        }
    }

    configure<SpotlessExtension> {
        java {
            target("src/**/*.java")
            eclipse().configFile(rootProject.file("config/formatter/eclipse-formatter.xml"))
            removeUnusedImports()
            trimTrailingWhitespace()
            endWithNewline()
        }
        kotlinGradle {
            target("*.kts", "gradle/**/*.kts")
            ktlint("1.2.1")
            trimTrailingWhitespace()
            endWithNewline()
        }
    }
}
