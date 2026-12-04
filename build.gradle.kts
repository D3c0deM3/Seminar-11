plugins {
    kotlin("jvm") version "2.2.10"   // Task 5 needs Kotlin 2.2+ (break/continue inside inline lambdas)
}

kotlin {
    jvmToolchain(17)
}

// Run one task from a terminal (or just press the green arrow next to `fun main` in the IDE):
//   ./gradlew -q --console=plain runTask -Ptask=05
tasks.register<JavaExec>("runTask") {
    group = "application"
    val task = (project.findProperty("task") as String?) ?: "01"
    classpath = sourceSets["main"].runtimeClasspath
    mainClass.set("task${task.padStart(2, '0')}.MainKt")
    standardInput = System.`in`
}
