package task01

// Task 1 — inline: ask until the input is valid
//
// Run with: abc, 200, 35  ->  "Age accepted: 35 after 3 attempt(s)"
// The lambda returns null for "abc" (toIntOrNull() fails) and for "200" (takeIf { it in 0..120 }
// fails), so ask() prints "Invalid input, try again." and asks again.
//
// Bytecode (Tools → Kotlin → Show Kotlin Bytecode → Decompile):
//  - WITH inline: main has NO call to ask(...) and NO Ref.IntRef. The loop and the lambda body
//    were copied into main, so `attempts` is an ordinary local int.
//  - WITHOUT inline: main calls ask(...) and passes a lambda OBJECT (a Function1). Because the
//    lambda changes `attempts`, a local of another function, the compiler boxes the variable in
//    a Ref.IntRef so the lambda object and main can share it (a closure).
//
// Answer to the friend: inlining pays off for SMALL functions that take lambdas (no lambda
// object, no closure, no extra call). A 200-line body is copied into every call site, so the
// bytecode (and the APK) grows, for almost no gain, since the call itself is cheap.

inline fun <T> ask(prompt: String, parse: (String) -> T?): T {
    while (true) {
        print(prompt)
        val value = parse(readln().trim())
        if (value != null) return value
        println("Invalid input, try again.")
    }
}

fun main() {
    var attempts = 0
    val age = ask("Your age (0-120): ") { text ->
        attempts++
        text.toIntOrNull()?.takeIf { it in 0..120 }
    }
    println("Age accepted: $age after $attempts attempt(s)")
}
