plugins {
    `java-library`
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(21))
}

repositories {
    mavenCentral()
}

dependencies {
    api("com.fasterxml.jackson.core:jackson-databind:2.23.0")
    implementation("io.netty:netty-all:4.2.21.Final")
    implementation("org.slf4j:slf4j-api:2.0.20")
}
