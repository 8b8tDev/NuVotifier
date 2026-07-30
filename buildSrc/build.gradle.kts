import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    `kotlin-dsl`
}

java {
    sourceCompatibility = JavaVersion.VERSION_24
    targetCompatibility = JavaVersion.VERSION_24
}

kotlin {
    compilerOptions {
        // Gradle 9.1 embeds Kotlin 2.2, whose highest build-script target is JVM 24.
        // NuVotifier itself is compiled for Java 25 in CommonJavaConfig.
        jvmTarget.set(JvmTarget.JVM_24)
    }
}

repositories {
    mavenCentral()
    gradlePluginPortal()
}

dependencies {
    implementation(gradleApi())
    implementation("com.gradleup.shadow:shadow-gradle-plugin:9.1.0")
    implementation("org.jfrog.buildinfo:build-info-extractor-gradle:6.0.4")
}
