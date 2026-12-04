package task05

// Task 5 — break and continue inside lambdas: a cash register (Kotlin 2.2+)
//
// Run 1: 10, abc, 25.5, done
//   'abc' is not a number, skipped
//   Items: 2, total: 35.5
// Run 2: 10, abc, 20000, 5
//   'abc' is not a number, skipped
//   Price 20000.0 is too large, stopping
//   Items: 1, total: 10.0          <- the 5 is never read: break left the while loop
//
// `continue` is in the lambda of run { } (originally) / orSkip { } (now): it skips to the next
// round of the while loop. `break` is in the lambda of let { }: it leaves the while loop.
// Both run and let are inline functions, so their lambdas are copied into main, inside the loop.
//
// orSkip WITHOUT inline -> error: break/continue are not allowed here (they would jump across
// a function boundary, out of a lambda object). With `inline` the error disappears. Lecture 11:
// break and continue work in a lambda when it is passed to an INLINE function and the call is
// inside a loop, just like a non-local return.

inline fun orSkip(text: String?, onNull: () -> Double): Double = text?.toDoubleOrNull() ?: onNull()

fun main() {
    val prices = mutableListOf<Double>()
    println("Enter prices, one per line. Type 'done' to finish.")
    while (true) {
        val line = readln().trim()
        if (line == "done") break
        val price = orSkip(line) {
            println("'$line' is not a number, skipped")
            continue
        }
        price.takeIf { it > 10_000 }?.let {
            println("Price $it is too large, stopping")
            break
        }
        prices.add(price)
    }
    println("Items: ${prices.size}, total: ${prices.sum()}")
}
