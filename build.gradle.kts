plugins {
    // this is necessary to avoid the plugins to be loaded multiple times
    // in each subproject's classloader
    alias(libs.plugins.kotlinJvm) apply false
    alias(libs.plugins.kotlinMultiplatform) apply false

    // Note: Enable this to find unused dependencies & plugins in the modules
    // Blocker: https://github.com/autonomousapps/dependency-analysis-gradle-plugin/issues/228
    // alias(libs.plugins.autonomousapps) apply false
}

// Note: Enable this to find unused dependencies & plugins in the modules
// Blocker: https://github.com/autonomousapps/dependency-analysis-gradle-plugin/issues/228
/*
allprojects {
    apply(plugin = "com.autonomousapps.dependency-analysis")
}

configure(
    listOf(
        project(":admin-view-compose"),
        project(":compose-util"),
        project(":customer-view-compose"),
        project(":image-viewer-ui"),
        project(":partner-app-ui"),
    )
) {
    tasks.withType<com.autonomousapps.tasks.CodeSourceExploderTask> {
        dependsOn("generateActualResourceCollectorsForAndroidMain")
    }
}
*/

allprojects {
    tasks.withType<Test> {
        testLogging {
            events("PASSED", "SKIPPED", "FAILED", "STANDARD_OUT", "STANDARD_ERROR")
        }
        jvmArgs("-Djava.awt.headless=true")
    }
}

tasks.register("findErrors") {
    val editorCleanAllTests = ":editor:cleanAllTests"
    val editorAllTests = ":editor:allTests"

    dependsOn(
        ":editor:compileKotlinJvm",
        editorCleanAllTests,
        editorAllTests,
    )

    tasks.findByPath(editorAllTests)!!.mustRunAfter(editorCleanAllTests)
}
