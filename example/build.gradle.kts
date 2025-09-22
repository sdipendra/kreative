plugins {
    application
    kotlin("jvm")
}

dependencies {
    implementation(projects.editor)
}

application {
    mainClass.set("kreative.example.BlankKt")
}
