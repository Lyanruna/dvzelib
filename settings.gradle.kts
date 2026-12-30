rootProject.name = "dvzelib"

include(
    "common",
    "api",
    "core",
    "platform:paper"
)

dependencyResolutionManagement {
    repositories {
        mavenCentral()
        maven(url = "https://repo.papermc.io/repository/maven-public/") {
            name = "papermc"
        }
    }
}