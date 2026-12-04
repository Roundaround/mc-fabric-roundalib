plugins {
  id("roundalib-gradle") version "1.2.0"
}

roundalib {
  configureForLibrary()
}

dependencies {
  implementation(project(":core"))
  implementation(project(":config"))
  implementation(project(":gui"))
}
