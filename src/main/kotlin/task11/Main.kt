package task11

// Task 11 — typealias for functions, and why an alias is not a new type
//
// Run with a@b.uz / secret123 -> E-mail: OK, Password: OK, Not blank: OK, plain: true, 2 valid e-mails.
// Run with abc / short        -> E-mail: INVALID, Password: INVALID, Not blank: OK, plain: false, 1.
//
// A plain lambda given to a Validator parameter: check("Not blank", email) { it.isNotBlank() }
// A Validator stored in a plain function type:   val plain: (String) -> Boolean = isEmail
// Both compile because the compiler REPLACES the alias by the type behind it: Validator IS
// (String) -> Boolean, so the two are interchangeable.
//
// roomDemo() with 4: "That is 13.12336 feet", then "Room width: 13.12336 m". That is wrong:
// feet passed as meters. The compiler doesn't complain because Meters and Feet are both just
// Double. An alias gives no type safety. A `@JvmInline value class Meters(val value: Double)`
// would be a real, separate type (with no runtime cost), and passing Feet would not compile.

typealias Validator = (String) -> Boolean
typealias Predicate<T> = (T) -> Boolean
typealias Rule = Predicate<String>

val notBlank: Validator = { it.isNotBlank() }
val isEmail: Validator = { '@' in it && '.' in it.substringAfter('@') }
val isStrongPassword: Validator = { it.length >= 8 && it.any(Char::isDigit) }
val startsWithCode: Rule = { it.startsWith("+998") }

fun check(label: String, input: String, validator: Validator) {
    println("$label: ${if (validator(input)) "OK" else "INVALID"}")
}

fun <T> countMatching(items: List<T>, rule: Predicate<T>): Int = items.count(rule)

typealias Meters = Double
typealias Feet = Double

fun toFeet(length: Meters): Feet = length * 3.28084

fun describeRoom(width: Meters) {
    println("Room width: $width m")
}

fun roomDemo() {
    print("Room width in meters: ")
    val width: Meters = readln().trim().toDouble()
    val feet: Feet = toFeet(width)
    println("That is $feet feet")
    describeRoom(feet)   // compiles, but it is a bug: feet are passed as meters
}

fun phoneDemo() {
    val phones = List(3) { i ->
        print("Phone ${i + 1}: ")
        readln().trim()
    }
    println("Uzbek numbers (+998): ${countMatching(phones, startsWithCode)} of ${phones.size}")
}

fun main() {
    print("E-mail: ")
    val email = readln().trim()
    print("Password: ")
    val password = readln()
    check("E-mail", email, isEmail)
    check("Password", password, isStrongPassword)
    check("Not blank", email) { it.isNotBlank() }
    val plain: (String) -> Boolean = isEmail
    println("Used as a plain function type: ${plain(email)}")
    println("Valid e-mails in the list: ${countMatching(listOf(email, "x@y.uz", "bad"), isEmail)}")
    roomDemo()
    phoneDemo()
}
