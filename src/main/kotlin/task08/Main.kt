package task08

// Task 8 — Inline properties: price with VAT and word count
//
// Run with 100 and "the quick  brown fox" -> "Price with VAT: 112.00", "Words: 4"
// (split(" ") produces an empty string between the two spaces; count { it.isNotBlank() } skips it.)
//
// `withVat` is inline as a WHOLE property (inline val ...); `wordCount` only on its getter
// (inline get()). For a val with only a getter they work the same way: the getter body is
// copied into the call site.
//
// inline val taxRate: Double = 0.12  -> error: "Inline property cannot have backing field".
// A property with a field stores a value in an object; there is no code to copy, so it can't be
// inlined. Only accessors without a backing field can be.

const val VAT_RATE = 0.12

inline val Double.withVat: Double
    get() = this * (1 + VAT_RATE)

val String.wordCount: Int
    inline get() = split(" ").count { it.isNotBlank() }

inline val Int.kilobytes: Int
    get() = this * 1024

fun main() {
    print("Price without VAT: ")
    val price = readln().trim().toDoubleOrNull()
    if (price == null) {
        println("Not a number")
        return
    }
    println("Price with VAT: ${"%.2f".format(price.withVat)}")
    print("Write a sentence: ")
    val sentence = readln()
    println("Words: ${sentence.wordCount}")
    print("A size in KB: ")
    val kb = readln().trim().toIntOrNull()
    println(if (kb == null) "Not a whole number" else "$kb KB = ${kb.kilobytes} bytes")
}
