plugins {
    `java-library`
}

base {
    archivesName.set("dvzelib-core")
}

dependencies {
    api(project(":api"))
}