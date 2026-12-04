package task03

// Task 3 — Non-local return: search the contacts
//
// Run with "ali":
//   First match: Ali Karimov          <- findFirst: the bare `return` leaves findFirst at once
//   Match: Ali Karimov                <- findAll: return@forEach only skips this element
//   Match: Aliyah Smith
//   Match: Bobur Aliev
//   First match: Ali Karimov          <- findWithEach (added below)
//   Search finished
// Run with "xyz": "No contact contains 'xyz'" and then only "Search finished".
//
// return@forEach is a LOCAL return: it leaves only the lambda for this element, like
// `continue` in a for loop.
// After a match, "No contact contains ..." is never printed: the non-local `return` left
// findFirst. "Search finished" is still printed because that return leaves findFirst, not main.
//
// `each` without inline: "'return' is not allowed here". The standard forEach is INLINE, so
// its lambda is copied into findFirst and a `return` there returns from findFirst. A normal
// function's lambda is a separate object and can't make the caller return.
// Rule: a bare `return` is allowed in a lambda when the lambda is passed to an INLINE
// function (and the parameter is not crossinline).

val contacts = listOf("Ali Karimov", "Dilnoza Yusupova", "Aliyah Smith", "Bobur Aliev")

fun findFirst(query: String) {
    contacts.forEach {
        if (it.contains(query, ignoreCase = true)) {
            println("First match: $it")
            return
        }
    }
    println("No contact contains '$query'")
}

fun findAll(query: String) {
    contacts.forEach {
        if (!it.contains(query, ignoreCase = true)) return@forEach
        println("Match: $it")
    }
}

inline fun each(items: List<String>, action: (String) -> Unit) {   // `inline` makes the return below legal
    for (item in items) action(item)
}

fun findWithEach(query: String) {
    each(contacts) {
        if (it.contains(query, ignoreCase = true)) {
            println("First match: $it")
            return
        }
    }
}

fun main() {
    print("Search: ")
    val query = readln().trim()
    findFirst(query)
    findAll(query)
    findWithEach(query)
    println("Search finished")
}
