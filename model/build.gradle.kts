buildscript {
  repositories {
    mavenCentral()
  }
}

plugins {
  alias(libs.plugins.jsonSchema2Pojo)
}

tasks {
  compileGroovy {
    dependsOn("generateJsonSchema2Pojo")
  }
}

configure <org.jsonschema2pojo.gradle.JsonSchemaExtension> {
  targetVersion = "21"
  removeOldOutput = true
  setSource(files("${projectDir}/schema/"))
  targetDirectory = file("${layout.buildDirectory.get()}/generated-sources/java")
  targetPackage = "de.hypoport.ratenkredit.ruv.tarifrechner.api"
  usePrimitives = true
}

dependencies {
  implementation(libs.commonsLang)
  implementation(libs.jacksonAnnotations)
}
