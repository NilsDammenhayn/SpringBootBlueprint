buildscript {
  repositories {
    mavenCentral()
    gradlePluginPortal()
  }

  extra["dependencyVersions"] = listOf(
      "jakarta.activation:jakarta.activation-api:2.1.1",
      "jakarta.annotation:jakarta.annotation-api:2.1.1",
      "jakarta.xml.bind:jakarta.xml.bind-api:4.0.4",
      "net.bytebuddy:byte-buddy:1.17.7",
      "net.minidev:json-smart:2.5.2",
      "org.apache.commons:commons-lang3:3.20.0",
      "org.hamcrest:hamcrest:3.0",
      "org.jboss.logging:jboss-logging:3.5.0.Final",
      "org.junit:junit-bom:5.10.2"
  )
  extra["dependencyGroupVersions"] = mapOf(
      "io.micrometer" to "1.16.1",
      "org.apache.groovy" to libs.versions.groovy.get(),
      "org.junit.jupiter" to "6.0.1",
      "org.junit.platform" to "6.0.1",
      "org.slf4j" to "2.0.17",
      "org.springframework" to "6.2.15"
  )

  configurations.classpath {
    resolutionStrategy {
      failOnVersionConflict()
      force(rootProject.extra["dependencyVersions"] as List<String>)
      eachDependency {
        val forcedVersion = (rootProject.extra["dependencyGroupVersions"] as Map<String, String>)[requested.group]
        if (forcedVersion != null) {
          useVersion(forcedVersion)
        }
      }
      cacheDynamicVersionsFor(0, "seconds")
    }
  }
}

val javaVersion: JavaVersion = JavaVersion.VERSION_21

plugins {
  alias(libs.plugins.springBoot)
}

subprojects {
  project.apply(plugin = "groovy")

  repositories {
    mavenCentral()
  }

  configure<JavaPluginExtension> {
    sourceCompatibility = javaVersion
    targetCompatibility = javaVersion
  }

  configurations {
    all {
      resolutionStrategy {
        failOnVersionConflict()
        force(rootProject.extra["dependencyVersions"] as List<String>)
        eachDependency {
          val forcedVersion = (rootProject.extra["dependencyGroupVersions"] as Map<String, String>)[requested.group]
          if (forcedVersion != null) {
            useVersion(forcedVersion)
          }
        }
        cacheDynamicVersionsFor(0, "seconds")
      }
    }
  }
}

tasks {
  wrapper {
    gradleVersion = "9.3.1"
    distributionType = Wrapper.DistributionType.ALL
  }
}
