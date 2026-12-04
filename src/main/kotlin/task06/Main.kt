package task06

// Task 6 — reified: typed input
//
// Run 1: 25, 1.75, true, Samarkand -> age=25, height=1.75, subscribed=true, city=Samarkand
// Run 2: x, 1,75, yes, (empty)     -> age=null, height=null, subscribed=null, city=
//   "1,75" is not a Double (the decimal separator is '.'), toBooleanStrictOrNull() accepts
//   only "true"/"false". city is NOT null: for String the text is returned as it is, and an
//   empty line is still a String ("").
//
// Without `reified`: "Cannot use 'T' as reified type parameter. Use a class instead."
// T is used in two places: `when (T::class)` and `T::class.simpleName` in the error message.
// (The `as T?` casts compile either way, only as unchecked casts.)
//
// readValue<Char>("City: ") COMPILES. It fails at RUN time with
//   IllegalStateException: Unsupported type Char
// created by the line `else -> error("Unsupported type ${T::class.simpleName}")`.

inline fun <reified T> readValue(prompt: String): T? {
    print(prompt)
    val text = readln().trim()
    return when (T::class) {
        Int::class -> text.toIntOrNull() as T?
        Long::class -> text.toLongOrNull() as T?          // added in step 4
        Double::class -> text.toDoubleOrNull() as T?
        Boolean::class -> text.toBooleanStrictOrNull() as T?
        String::class -> text as T?
        else -> error("Unsupported type ${T::class.simpleName}")
    }
}

fun main() {
    val age = readValue<Int>("Age: ")
    val height = readValue<Double>("Height in meters: ")
    val subscribed = readValue<Boolean>("Newsletter (true/false): ")
    val city = readValue<String>("City: ")
    // val initial = readValue<Char>("City: ")   // compiles, but throws "Unsupported type Char" at run time
    val phone = readValue<Long>("Phone: ")       // try 998901234567 (too big for Int)
    println("age=$age, height=$height, subscribed=$subscribed, city=$city, phone=$phone")
}
