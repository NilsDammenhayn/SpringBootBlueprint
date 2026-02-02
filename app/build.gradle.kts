plugins {
  alias(libs.plugins.springBoot)
}

tasks {
  bootJar {
    archiveClassifier.set("boot")
    enabled = true
  }

  jar {
    enabled = false
  }

  withType<Test> {
    useJUnitPlatform()
  }
}

dependencies {
  implementation(libs.bundles.springBootStarterApp)

  implementation(libs.bundles.groovyApp)

  developmentOnly(libs.springBootDevTools)
  annotationProcessor(libs.springBootConfigurationProcessor)
}
