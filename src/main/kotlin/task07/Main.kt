package task07

// Task 7 — reified: sort the basket by type
//
// Run with: 10 apples 2.5 7 pears 0.75
//   All:     [10, apples, 2.5, 7, pears, 0.75]
//   Ints:    [10, 7]
//   Doubles: [2.5, 0.75]
//   Words:   [apples, pears]
// 7 is an Int because parseToken tries toIntOrNull() FIRST; only if that fails does it try
// toDoubleOrNull(). ("7".toDoubleOrNull() would also succeed, but it is never reached.)
//
// Without `reified`: "Cannot check for instance of erased type: T". Generic type arguments are
// ERASED at run time: inside a normal function T is just "some object", so `item is T` cannot
// be checked. reified + inline put the real type into every call site.
//
// items.filterIsInstance<Int>() gives the same output. Its declaration:
//   public inline fun <reified R> Iterable<*>.filterIsInstance(): List<R>
// The two modifiers are `inline` and `reified`.
//
// Step 4: run with "true 5 false x" -> Booleans: [true, false]

inline fun <reified T> List<Any>.onlyOfType(): List<T> {
    val result = mutableListOf<T>()
    for (item in this) {
        if (item is T) result.add(item)
    }
    return result
}

fun parseToken(token: String): Any =
    token.toIntOrNull() ?: token.toDoubleOrNull() ?: token.toBooleanStrictOrNull() ?: token

fun main() {
    print("Items separated by spaces (for example: 10 apples 2.5 7): ")
    val items: List<Any> = readln().trim().split(" ")
        .filter { it.isNotEmpty() }
        .map(::parseToken)
    println("All:      $items")
    println("Ints:     ${items.onlyOfType<Int>()}")
    println("Doubles:  ${items.onlyOfType<Double>()}")
    println("Words:    ${items.onlyOfType<String>()}")
    println("Booleans: ${items.onlyOfType<Boolean>()}")
    println("Ints via filterIsInstance: ${items.filterIsInstance<Int>()}")
}
