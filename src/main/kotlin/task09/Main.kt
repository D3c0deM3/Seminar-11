package task09

// Task 9 — @PublishedApi: a logger that does not build the message
//
// With `private var debugEnabled`: "Public-API inline function cannot access non-public-API
// 'private var debugEnabled'". The body of `debug` is copied into callers (maybe in other
// modules), and that copy could not reach a private declaration.
// With `internal`: still an error (internal is not public API either).
// With `@PublishedApi internal`: compiles. The variable stays internal for normal code, but its
// bytecode is public, so the inlined copy can reach it.
//
// Run with "yes": "(building the report...)" then "[DEBUG] report with 1000 rows".
// Run with "no":  only "Program finished". The lambda is never called, so the report is never built.
//
// Step 4, the normal version debugEager(message: String), called as debugEager(buildReport()):
// with "no" it STILL prints "(building the report...)". A normal argument is evaluated BEFORE
// the function is called, so the expensive message is built even when it is thrown away. A
// lambda delays the work until (and unless) it is needed, and inline makes that lambda free.

@PublishedApi
internal var debugEnabled = false

inline fun debug(message: () -> String) {
    if (debugEnabled) println("[DEBUG] ${message()}")
}

/** Step 4: the eager version, for comparison. */
fun debugEager(message: String) {
    if (debugEnabled) println("[DEBUG] $message")
}

fun buildReport(): String {
    println("(building the report...)")
    return "report with 1000 rows"
}

fun main() {
    print("Enable debug logging? (yes/no): ")
    debugEnabled = readln().trim().equals("yes", ignoreCase = true)
    println("-- lazy (inline lambda):")
    debug { buildReport() }
    println("-- eager (String parameter):")
    debugEager(buildReport())
    println("Program finished")
}
