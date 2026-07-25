plugins {
    kotlin("jvm") version "2.4.0"
    id("maven-publish")
}

group = "net.logiench"
version = "1.0.0"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))

    compileOnly(files(rootProject.file("libs/LogienchLib-api-3.0.0-SNAPSHOT.jar")))
}

kotlin {
    jvmToolchain(21)
}

tasks.test {
    useJUnitPlatform()
}

publishing {
    publications {
        create<MavenPublication>("DBA") {
            artifactId = "DBAccessor"

            from(components["java"])
        }
    }

    repositories {
        maven {
            name = "GitHubPages"

            url = uri(layout.projectDirectory.dir("docs"))
        }
    }
}