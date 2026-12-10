pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
        maven("https://packages.jetbrains.team/maven/p/cmp/dev") {
            content {
                includeGroupByRegex("org\\.jetbrains\\.compose\\.html.*")
            }
        }
    }
}

rootProject.name = "spring-petclinic-compose-html"
