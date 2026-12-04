package task13

// Task 13 — Any: is, as and as? with a settings map
//
// ratio was handled by the `else` branch ("an unknown type: Double") until the Double branch
// below was added.
//
// What each kind of cast does (all three are tried below, each inside try/catch):
// | key      | value as String                               | as? String | as String?            |
// |----------|-----------------------------------------------|------------|-----------------------|
// | volume   | ClassCastException: Integer -> String         | null       | ClassCastException    |
// | darkMode | ClassCastException: Boolean -> String         | null       | ClassCastException    |
// | username | Dilnoza                                       | Dilnoza    | Dilnoza               |
// | theme    | NullPointerException: null cannot be cast to  | null       | null                  |
// |          |   non-null type kotlin.String                 |            |                       |
// | ratio    | ClassCastException: Double -> String          | null       | ClassCastException    |
// as  = "trust me": throws when wrong. as? = safe: null when wrong. as String? only allows null.
//
// typeName() is an extension of Any, and every class inherits from Any, so it can be called on
// every non-null value: 5.typeName() = "Int", "x".typeName() = "String".

fun Any.typeName(): String = this::class.simpleName ?: "anonymous"

fun describe(value: Any?): String = when (value) {
    null -> "no value"
    is Int -> "a number, doubled it is ${value * 2}"
    is Double -> "a decimal number, half of it is ${value / 2}"
    is Boolean -> if (value) "switched ON" else "switched OFF"
    is String -> "a text of ${value.length} characters"
    else -> "an unknown type: ${value.typeName()}"
}

fun main() {
    val settings: Map<String, Any?> = mapOf(
        "volume" to 7,
        "darkMode" to true,
        "username" to "Dilnoza",
        "theme" to null,
        "ratio" to 1.5,
    )
    println("Settings: ${settings.keys}")
    println("5.typeName() = ${5.typeName()}, \"x\".typeName() = ${"x".typeName()}")
    print("Setting name: ")
    val key = readln().trim()
    if (key !in settings) {
        println("No such setting")
        return
    }
    val value = settings[key]
    println("$key is ${describe(value)}")

    val asNumber = value as? Int
    println("as? Int gives: $asNumber")

    try {
        val asText = value as String
        println("as String gives: $asText")
    } catch (e: RuntimeException) {
        println("as String throws: ${e::class.simpleName}: ${e.message}")
    }
    println("as? String gives: ${value as? String}")
    try {
        println("as String? gives: ${value as String?}")
    } catch (e: ClassCastException) {
        println("as String? throws: ClassCastException: ${e.message}")
    }
}
