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
    implementation("org.apache.bcel:bcel:6.14.1")
}
