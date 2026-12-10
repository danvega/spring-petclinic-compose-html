import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    java
    jacoco
    checkstyle
    kotlin("jvm") version "2.4.21"
    id("org.jetbrains.kotlin.plugin.compose") version "2.4.21"
    id("org.jetbrains.compose.html.lowering") version "0.0.2+dev8"
    id("org.springframework.boot") version "4.2.0"
    id("io.spring.dependency-management") version "1.1.7"
    id("io.spring.javaformat") version "0.0.48"
    id("io.spring.nohttp") version "0.0.11"
}

group = "org.springframework.samples"
version = "4.0.0-SNAPSHOT"

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_17
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}

repositories {
    mavenCentral()
    google()
    maven("https://packages.jetbrains.team/maven/p/cmp/dev") {
        content {
            includeGroupByRegex("org\\.jetbrains\\.compose\\.html.*")
        }
    }
}

dependencies {
    implementation(platform("org.jetbrains.kotlin:kotlin-bom:2.4.21"))
    // Compose HTML EAP dependencies (equivalent to org.springframework.experimental:spring-compose-html-webmvc)
    implementation("androidx.compose.runtime:runtime:1.12.0")
    implementation("org.jetbrains.compose.html.eap:html-core-eap:0.0.2+dev8")
    implementation("org.jetbrains.compose.html:kotlinx-browser-common-subset:0.0.1+dev2")
    implementation("org.springframework.boot:spring-boot-starter-cache")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-webmvc")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("javax.cache:cache-api")
    implementation("jakarta.xml.bind:jakarta.xml.bind-api")

    runtimeOnly("org.springframework.boot:spring-boot-starter-actuator")
    runtimeOnly("com.github.ben-manes.caffeine:caffeine")
    runtimeOnly("com.h2database:h2")
    runtimeOnly("com.mysql:mysql-connector-j")
    runtimeOnly("org.postgresql:postgresql")

    developmentOnly("org.springframework.boot:spring-boot-devtools")

    testImplementation("org.springframework.boot:spring-boot-starter-data-jpa-test")
    testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
    testImplementation("org.springframework.boot:spring-boot-testcontainers")
    testImplementation("org.springframework.boot:spring-boot-docker-compose")
    testImplementation("org.testcontainers:testcontainers-junit-jupiter")
    testImplementation("org.testcontainers:testcontainers-mysql")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    checkstyle("io.spring.javaformat:spring-javaformat-checkstyle:0.0.48")
    checkstyle("com.puppycrawl.tools:checkstyle:14.5.0")
}

tasks.withType<JavaCompile>().configureEach {
    options.compilerArgs.addAll(listOf("-Xlint:deprecation", "-Xlint:unchecked"))
}

jacoco {
    toolVersion = "0.8.16"
}

tasks.test {
    useJUnitPlatform()
    // Enforce strict HTML5 validation on every Compose HTML render during tests
    environment("COMPOSE_HTML_VALIDATE_STRICTLY", "true")
    finalizedBy(tasks.jacocoTestReport)
}

tasks.jacocoTestReport {
    dependsOn(tasks.test)
    reports {
        xml.required = true
        html.required = true
    }
}

tasks.jacocoTestCoverageVerification {
    dependsOn(tasks.test)
    classDirectories.setFrom(
        files(
            classDirectories.files.map {
                fileTree(it) {
                    include("org/springframework/samples/petclinic/**")
                    exclude(
                        "org/springframework/samples/petclinic/PetClinicApplication*",
                        "org/springframework/samples/petclinic/PetClinicRuntimeHints*",
                        "org/springframework/samples/petclinic/view/*Styles*",
                    )
                }
            },
        ),
    )
    violationRules {
        rule {
            limit {
                counter = "LINE"
                value = "COVEREDRATIO"
                minimum = "0.75".toBigDecimal()
            }
        }
    }
}

val checkstyleConfigDir = file("src/checkstyle")
val checkstyleConfigFile = file("src/checkstyle/nohttp-checkstyle.xml")

checkstyle {
    configDirectory = checkstyleConfigDir
    configFile = checkstyleConfigFile
}

tasks.named<Checkstyle>("checkstyleNohttp") {
    configDirectory = checkstyleConfigDir
    configFile = checkstyleConfigFile
    setSource(
        fileTree(rootDir) {
            exclude("build/**")
            exclude("target/**")
            exclude(".git/**")
            exclude(".gradle/**")
            exclude(".idea/**")
            exclude("assets/**")
            exclude("**/*.class")
            exclude("**/*.jar")
            exclude("**/*.png")
            exclude("**/*.svg")
            exclude("**/spring.handlers")
            exclude("**/spring.schemas")
            exclude("**/spring.tooling")
        },
    )
}

tasks.check {
    dependsOn(tasks.jacocoTestCoverageVerification)
}
