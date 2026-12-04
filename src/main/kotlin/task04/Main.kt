package task04

// Task 4 — crossinline: a menu of commands
//
// The original error (on `action()` inside Runnable { }):
//   "Can't inline 'action' here: it may contain non-local returns. Add 'crossinline'
//    modifier to parameter declaration 'action'."
// Fixed with `crossinline action`.
//
// Run with 2 -> "Goodbye!". Run with 9 -> "Unknown command".
//
// command { println("Hello!"); return } -> error: "'return' is not allowed here".
// In Task 3 the lambda ran directly inside the inline function, during the call, so a return
// could leave the caller. Here the lambda runs LATER, inside a Runnable object, after
// command() has already returned. There is no caller left to return from. crossinline is the
// promise that the lambda contains no non-local return.

inline fun command(crossinline action: () -> Unit): Runnable =
    Runnable { action() }

fun main() {
    val commands = mapOf(
        "1" to command { println("Hello!") },
        "2" to command { println("Goodbye!") },
        "3" to command { println("Time to rest.") },
        "4" to command { println("Settings opened") },
    )
    print("Choose 1, 2, 3 or 4: ")
    val chosen = commands[readln().trim()]
    if (chosen == null) println("Unknown command") else chosen.run()
}
