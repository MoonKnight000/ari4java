plugins {
    `java-library`
    `maven-publish`
}

group = "uz.murodjon"
// Release version comes from the git tag (see .github/workflows/publish.yml); local builds are snapshots.
version = providers.gradleProperty("ari4javaVersion").orElse("0.1.0-SNAPSHOT").get()

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(21))
    withSourcesJar()
}

repositories {
    mavenCentral()
}

dependencies {
    api("com.fasterxml.jackson.core:jackson-databind:2.23.0")
    implementation("io.netty:netty-all:4.2.21.Final")
    implementation("org.slf4j:slf4j-api:2.0.20")
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            artifactId = "ari4java"
            from(components["java"])
        }
    }
    repositories {
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/MoonKnight000/ari4java")
            credentials {
                username = providers.gradleProperty("gpr.user").orElse(providers.environmentVariable("GITHUB_ACTOR")).orNull
                password = providers.gradleProperty("gpr.key").orElse(providers.environmentVariable("GITHUB_TOKEN")).orNull
            }
        }
    }
}
