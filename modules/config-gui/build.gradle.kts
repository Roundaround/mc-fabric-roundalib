plugins {
  id("roundalib-gradle") version "1.2.0"
}

roundalib {
  configureForLibrary()
}

dependencies {
  implementation(project(":config"))
  implementation(project(":gui"))
  implementation(project(":observables"))
}
