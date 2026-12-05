plugins {
    `java-library`
    id("com.vanniktech.maven.publish") version "0.37.0"
}

// Maven Central needs a verified namespace; io.github.<user> is verified through the GitHub account.
// The Java packages stay uz.murodjon.ari4kava: the groupId and the package names are independent.
group = "io.github.moonknight000"
// Release version comes from the git tag (see .github/workflows/publish.yml); local builds are snapshots.
version = providers.gradleProperty("ari4javaVersion").orElse("0.1.0-SNAPSHOT").get()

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

// Central requires a javadoc jar; the generated ARI models are not worth failing a release over doclint.
tasks.withType<Javadoc>().configureEach {
    (options as StandardJavadocDocletOptions).addStringOption("Xdoclint:none", "-quiet")
}

mavenPublishing {
    // Uploads to the Central Portal; the deployment is released by hand in the portal until it is trusted.
    publishToMavenCentral()
    signAllPublications()

    coordinates("io.github.moonknight000", "ari4java", version.toString())

    pom {
        name.set("ari4java")
        description.set("Asterisk ARI and AMI client for Java: ARI REST/WebSocket models, call-control helpers, AMI.")
        inceptionYear.set("2026")
        url.set("https://github.com/MoonKnight000/ari4java")
        licenses {
            license {
                name.set("GNU Lesser General Public License, Version 3.0")
                url.set("https://www.gnu.org/licenses/lgpl-3.0.txt")
                distribution.set("repo")
            }
        }
        developers {
            developer {
                id.set("MoonKnight000")
                name.set("Murodjon Bobobekov")
                url.set("https://github.com/MoonKnight000")
            }
        }
        scm {
            url.set("https://github.com/MoonKnight000/ari4java")
            connection.set("scm:git:https://github.com/MoonKnight000/ari4java.git")
            developerConnection.set("scm:git:ssh://git@github.com/MoonKnight000/ari4java.git")
        }
    }
}
