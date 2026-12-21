plugins {
    `java-library`
    kotlin("jvm") version "2.3.20"
    `maven-publish`
}

group = "com.github.Jasky-WK"
version = "1.0.0"

repositories { mavenCentral() }

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
    withSourcesJar()
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

dependencies {
    testImplementation("junit:junit:4.13.2")
}

publishing {
    publications {
        create<MavenPublication>("release") {
            from(components["java"])
            groupId = "com.github.Jasky-WK"
            artifactId = "lumo-ledger-core"
            version = project.version.toString()
        }
    }
}
