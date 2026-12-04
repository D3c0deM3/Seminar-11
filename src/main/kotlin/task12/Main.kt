package task12

// Task 12 — Any: when are two contacts equal?
//
// FIRST version (class Contact(val name: String, val phone: String) with nothing overridden),
// input Ali / 991234567 and Ali K / 991234567:
//   task12.Contact@1b6d3586        <- Any.toString(): class name + '@' + hash code in hex
//   a == b: false
//   a === b: false
//   book contains b: false
// a == b is false because == calls equals(), and Any.equals() compares REFERENCES (the same as
// ===). a and b are two different objects, even though their data is equal.
// === always compares references (is it the very same object?).
//
// THIS version (all three overridden), same input:
//   Ali (991234567)                <- our toString()
//   a == b: true                   <- our equals(): same phone = same contact
//   a === b: false                 <- still two different objects
//   book contains b: true          <- HashSet finds b because hashCode AND equals agree
//
// Without the hashCode override, `b in book` prints false (almost always): HashSet first goes
// to the bucket of b.hashCode(). a and b have different default hash codes, so it looks in the
// wrong bucket and never even calls equals. Rule: equal objects MUST have equal hash codes.
//
// equals takes Any? because it OVERRIDES Any.equals(other: Any?): anything (even null) can be
// compared with anything. `other is Contact` is false when other is null, so equals returns
// false and the smart cast makes other.phone safe.

class Contact(val name: String, val phone: String) {
    override fun toString(): String = "$name ($phone)"

    override fun equals(other: Any?): Boolean =
        other is Contact && other.phone == phone

    override fun hashCode(): Int = phone.hashCode()
}

fun readContact(): Contact {
    print("Name: ")
    val name = readln().trim()
    print("Phone: ")
    val phone = readln().trim()
    return Contact(name, phone)
}

fun main() {
    println("--- first contact ---")
    val a = readContact()
    println("--- second contact ---")
    val b = readContact()
    println(a)
    println("a == b: ${a == b}")
    println("a === b: ${a === b}")
    val book = hashSetOf(a)
    println("book contains b: ${b in book}")
}
