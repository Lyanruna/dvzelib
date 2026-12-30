plugins {
    base
}

allprojects {
    group = "io.github.lyanruna.dvzelib"
    version = "0.1.0-SNAPSHOT"
}

subprojects {
    plugins.withId("java-library") {
        extensions.configure<JavaPluginExtension> {
            toolchain.languageVersion.set(JavaLanguageVersion.of(25))
            withSourcesJar()
        }

        tasks.withType<JavaCompile>().configureEach {
            options.encoding = "UTF-8"
            options.release.set(25)
        }

        tasks.withType<Test>().configureEach {
            useJUnitPlatform()
        }

        dependencies {
            add("testImplementation",
                platform("org.junit:junit-bom:5.12.2"))

            add("testImplementation",
                "org.junit.jupiter:junit-jupiter")

            add("testRuntimeOnly",
                "org.junit.platform:junit-platform-launcher")
        }
    }
}