plugins {
    `kotlin-dsl`
    `maven-publish`
    `java-gradle-plugin`
}

group = "com.thussey"
version = "1.0.0"

gradlePlugin {
    plugins {
        create("notesConvention") {
            id = "com.thussey.notes-convention"
            implementationClass = "com.thussey.NotesConventionPlugin"
        }
    }
}

publishing {
    repositories {
        mavenLocal()
    }
}

dependencies {
    compileOnly("com.android.tools.build:gradle:8.4.1")
    compileOnly("org.jetbrains.kotlin:kotlin-gradle-plugin:2.0.0")
}
