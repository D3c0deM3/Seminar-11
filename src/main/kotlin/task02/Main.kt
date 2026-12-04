package task02

// Task 2 — noinline: a reminder that outlives the call
//
// The original error (on `pending.add(reminder)`):
//   "Illegal usage of inline-parameter 'reminder' ... Add 'noinline' modifier to the
//    parameter declaration."
// An inlined lambda has no object, so it can't be put into a list. Fixed with `noinline reminder`.
//
// Run with "Write report":
//   Saved: Write report                       <- save() runs during the call
//   Pending reminders: 1
//   Reminder: finish 'Write report'           <- the stored object runs later
//
// Adding `pending.add(save)` gives the same "Illegal usage of inline-parameter 'save'" error:
// save is still inlined. It may be CALLED (its body is just pasted there) but not STORED,
// because there is no object to store.
//
// When pending.forEach { it() } runs, the code of `reminder` lives in a lambda OBJECT
// (a Function0 instance created by the noinline parameter), not in main. If it were inlined,
// there would be no object for the list to hold, so nothing could be run later.

val pending = mutableListOf<() -> Unit>()

inline fun addTask(save: () -> Unit, noinline reminder: () -> Unit) {
    save()
    pending.add(reminder)
    // pending.add(save)   // error: Illegal usage of inline-parameter 'save'
}

fun main() {
    print("Task name: ")
    val name = readln().trim()
    addTask(
        save = { println("Saved: $name") },
        reminder = { println("Reminder: finish '$name'") },
    )
    println("Pending reminders: ${pending.size}")
    pending.forEach { it() }
}
