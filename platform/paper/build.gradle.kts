plugins {
    `java-library`
}

base {
    archivesName.set("dvzelib-platform-paper")
}

dependencies {
    api(project(":api"))
    implementation(project(":core"))

    compileOnlyApi(
        "io.papermc.paper:paper-api:26.3.build.+"
    )
}