plugins {
  id("org.springframework.boot") version "3.5.11"
  id("io.spring.dependency-management") version "1.1.7"
  id("com.diffplug.spotless") version "7.0.2"
  java
}

group = "com.anasdidi.camunda"

version = "1.0.0-SNAPSHOT"

java { toolchain { languageVersion.set(JavaLanguageVersion.of(21)) } }

repositories { mavenCentral() }

dependencyManagement { imports { mavenBom("org.camunda.bpm:camunda-bom:7.24.0") } }

dependencies {
  implementation("org.camunda.bpm.springboot:camunda-bpm-spring-boot-starter-rest")
  implementation("org.camunda.bpm.springboot:camunda-bpm-spring-boot-starter-webapp")

  implementation("org.camunda.bpm:camunda-engine-plugin-spin")
  implementation("org.camunda.spin:camunda-spin-dataformat-all")

  implementation("org.springframework.boot:spring-boot-starter-jdbc")

  runtimeOnly("com.h2database:h2")
}

tasks.withType<JavaCompile> { options.encoding = "UTF-8" }

configure<com.diffplug.gradle.spotless.SpotlessExtension> {
  format("misc") {
    target(".gitattributes", ".gitignore")
    trimTrailingWhitespace()
    leadingTabsToSpaces(2)
    endWithNewline()
  }
  java {
    importOrder()
    removeUnusedImports()
    cleanthat()
    googleJavaFormat()
    formatAnnotations()
    licenseHeader("/* (C) Anas Juwaidi Bin Mohd Jeffry. All rights reserved. */")
  }
  // groovyGradle {
  //  target("*.gradle") // default target of groovyGradle
  //  greclipse()
  // }
  kotlinGradle {
    target("*.gradle.kts") // default target for kotlinGradle
    ktfmt()
    // ktlint() // or ktfmt() or prettier()
  }
}
