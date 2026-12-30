plugins {
    `java-library`
}

base {
    archivesName.set("dvzelib-api")
}

dependencies {
    api(project(":common"))
}