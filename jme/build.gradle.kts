plugins {
    id("java")
}

group = property("luaj_group") as String
version = property("luaj_version") as String

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(8))
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":core"))
    compileOnly("org.microemu:cldcapi11:2.0.4")
}