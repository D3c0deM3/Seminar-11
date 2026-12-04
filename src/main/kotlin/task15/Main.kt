package task15

import kotlin.system.exitProcess

// Task 15 — Nothing: a calculator that runs until exit
//
// Run with: (coupon) student, add 5, sub 2, show, foo, exit
//   Discount: 20%
//   Total = 3
//   Unknown command 'foo'
//   Bye, final total = 3
// With coupon "zzz" the program stops at once with IllegalStateException: Unknown coupon 'zzz'.
//
// runCalculator can return Nothing because it NEVER returns normally: the while(true) loop
// only ends through exitProcess(0), which itself returns Nothing (the process ends).
// The line println("This line is never reached") is never reached. The IDE greys it out with
// an "Unreachable code" warning.
//
// The type of the `when` in discountFor is Int: the branches are Int, Int and Nothing, and
// Nothing is a subtype of Int, so the common type is Int.
//
// List<Nothing> can be assigned to List<String> and List<Int> because List is covariant
// (List<out E>) and Nothing is a subtype of every type, so List<Nothing> is a subtype of every
// List<T>. An empty list has no elements, so it can safely be "a list of anything".

fun fail(message: String): Nothing = throw IllegalStateException(message)

fun discountFor(code: String): Int = when (code.uppercase()) {
    "STUDENT" -> 20
    "FRIEND" -> 10
    else -> fail("Unknown coupon '$code'")
}

fun runCalculator(): Nothing {
    var total = 0
    while (true) {
        print("> ")
        val parts = readln().trim().split(" ")
        val number = parts.getOrNull(1)?.toIntOrNull()
        when (parts[0]) {
            "add" -> total += number ?: 0
            "sub" -> total -= number ?: 0
            "mul" -> total *= number ?: 1
            "reset" -> total = 0
            "show" -> println("Total = $total")
            "exit" -> {
                println("Bye, final total = $total")
                exitProcess(0)
            }
            else -> println("Unknown command '${parts[0]}'")
        }
    }
}

fun main() {
    val none: List<Nothing> = emptyList()
    val names: List<String> = none
    val ages: List<Int> = none
    println("${names.size} names, ${ages.size} ages")

    print("Coupon: ")
    println("Discount: ${discountFor(readln().trim())}%")

    println("Commands: add N, sub N, mul N, reset, show, exit")
    runCalculator()
    println("This line is never reached")
}
