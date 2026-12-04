package task10

// Task 10 — typealias: a gradebook
//
// Run with: Ali 85, Dilnoza 90, Ali 70, bad, Bobur x, end
//   "bad"     -> rejected by parts.size != 2 (only one word)
//   "Bobur x" -> rejected by grade == null ("x" is not a number)
//   Ali: 85, 70  average = 77.5
//   Dilnoza: 90  average = 90.0
//
// Hovering over `book` shows Gradebook /* = MutableMap<String, MutableList<Int>> */.
// Changing the receiver to MutableMap<String, MutableList<Int>>.addGrade still works: an alias
// is only another NAME for the same type, not a new type.

typealias Grades = MutableList<Int>
typealias Gradebook = MutableMap<String, Grades>

fun Gradebook.addGrade(student: String, grade: Int) {
    getOrPut(student) { mutableListOf() }.add(grade)
}

fun Grades.best(): Int? = maxOrNull()

fun main() {
    val book: Gradebook = mutableMapOf()
    println("Enter lines like: Ali 85   (type 'end' to stop)")
    while (true) {
        val line = readln().trim()
        if (line == "end") break
        val parts = line.split(" ")
        val grade = parts.getOrNull(1)?.toIntOrNull()
        if (parts.size != 2 || grade == null) {
            println("Use: name grade")
            continue
        }
        book.addGrade(parts[0], grade)
    }
    for ((name, grades) in book) {
        println("$name: ${grades.joinToString()}  average = ${"%.1f".format(grades.average())}  best = ${grades.best()}")
    }
}
