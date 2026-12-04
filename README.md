# Seminar 11 — Kotlin Special Keywords (15 console tasks)

Each task is one package with its own `Main.kt` (`src/main/kotlin/task01` … `task15`). Each file is the
**finished version**, after every step of the task. The lines that are meant to fail are left in as
comments, and **the answers to the task's questions are in the comment at the top of each `Main.kt`**.

**Run:** open the folder in IntelliJ IDEA (or Android Studio), press the green arrow next to `fun main()` in
a task's file, click into the Run window and type the inputs. From a terminal:
`./gradlew -q --console=plain runTask -Ptask=05`.

Kotlin 2.2.10 is used, so Task 5 (`break`/`continue` inside inline lambdas) works without extra flags.

| Task | Keyword | What changed from the worksheet's starting code |
|---|---|---|
| 01 | inline | (as given; bytecode answers in the comment) |
| 02 | noinline | `noinline reminder` |
| 03 | non-local return | `inline` on `each`, and `findWithEach` is called |
| 04 | crossinline | `crossinline action`, command "4" |
| 05 | break/continue in lambdas | `inline fun orSkip` replaces `run { }` |
| 06 | reified | `Long` support plus a phone prompt |
| 07 | reified | Booleans in `parseToken`, a `filterIsInstance` line |
| 08 | inline properties | `Int.kilobytes` |
| 09 | @PublishedApi | `@PublishedApi internal`, plus an eager `debugEager` for comparison |
| 10 | typealias | `Grades` alias and `Grades.best()` |
| 11 | typealias (functions) | `Rule`, `startsWithCode`, `roomDemo()` and `phoneDemo()` |
| 12 | Any | `toString`/`equals`/`hashCode` overridden |
| 13 | is / as / as? | `Double` branch; all three casts shown, each inside try/catch |
| 14 | Nothing | (as given) |
| 15 | Nothing | coupon, `List<Nothing>`, `reset` and `mul N` |
