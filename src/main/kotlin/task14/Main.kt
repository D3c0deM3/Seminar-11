package task14

// Task 14 — Nothing: a function that never returns
//
// 20  -> "You will be 21 next year"
// abc -> "Input error: Age must be a whole number"
// -5  -> "Input error: Age cannot be negative"
// The exception is thrown in fail() and caught by the try/catch in main.
//
// Type of `readln().trim().toIntOrNull() ?: fail(...)`: Int (not Int?). The left side is Int?,
// the right side is Nothing. Nothing is a subtype of every type and fail() never returns, so
// whenever the expression produces a value it comes from the left side and is not null.
//
// With `: Unit` instead of `: Nothing`, the type of age becomes Any (the common supertype of
// Int and Unit), so `age < 0` and `return age` no longer compile.
//
// fail("always") followed by println("after fail"): the IDE greys out the println and warns
// "Unreachable code". After a call that returns Nothing, execution can never continue.
//
// TODO() and error() both have the return type Nothing.

fun fail(message: String): Nothing = throw IllegalArgumentException(message)

fun readAge(): Int {
    print("Age: ")
    val age = readln().trim().toIntOrNull() ?: fail("Age must be a whole number")
    if (age < 0) fail("Age cannot be negative")
    return age
}

fun main() {
    try {
        val age = readAge()
        println("You will be ${age + 1} next year")
    } catch (e: IllegalArgumentException) {
        println("Input error: ${e.message}")
    }
}
