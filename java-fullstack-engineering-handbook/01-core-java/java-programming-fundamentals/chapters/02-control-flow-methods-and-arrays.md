# Java control flow, methods and arrays

**Prerequisite:** [program structure, types and operators](01-program-structure-types-and-operators.md). **Outcome:** choose control flow that reflects a contract, reason about scope and method dispatch at a call site, and traverse an irregular array without confusing dimensions or inventing a missing value. The project is a local warehouse bin scan. It deliberately separates a full validation pass from an early lookup.

## Selection and branching

Java `if` requires a boolean expression. Use braces consistently so an `else` attaches where readers expect. A guard clause can return directly for an invalid or completed path and leave the main path easier to follow. Check null and index bounds before access. For example, `row != null && index >= 0 && index < row.length` protects the read. Reversing predicate order can expose a failure before the intended check. If multiple cases can apply, order them by the contract and test overlaps. Independent `if` statements may run multiple bodies, whereas `if`/`else if` selects at most one.

A traditional switch statement can use colon labels with fall-through, and `break` prevents the following group from running. The arrow-style rule handles one selected arm without ordinary fall-through. A switch expression produces a value and must be exhaustive. A block arm returns the expression value with `yield`. A `return` exits a method, not just its expression arm. Group synonyms with `case "summary", "sum" -> ...`, as in [ShelfCli](../examples/src/handbook/fundamentals/ShelfCli.java). A `String` switch without a null case cannot safely use a null selector. When interpreting input, validate the representation and provide a default rejection or empty response. For closed enum domains, omit a default when exhaustive labels are preferable to noticing unexpected variants only at runtime. Java 21's pattern features have separate typing and dominance rules. This lesson uses labels on a simple `String` selector.

```java
return switch (name) {
    case "summary", "sum" -> 0;
    case "locate" -> {
        if (threshold < 1) yield 2;
        yield 0;
    }
    default -> 2;
};
```

## Choosing loops and keeping progress visible

A `for` loop groups initialization, termination condition and update. Use a counted loop when you need indices. An enhanced `for` reads each value, and over an array does not provide its index. Assigning to an enhanced loop variable does not replace that array element. It can still mutate a referenced element's object if reached through a reference. A `while` checks its condition first. A `do-while` runs its body at least once, useful in bounded menu or retry logic where at least one operation is intended. A counted loop can also change its traversal manually, but hide fewer increments in conditional paths so review can detect stalls and skips.

An invariant is a condition before and after each iteration. For `nextAvailableIndex`, indices smaller than `index` and not less than `start` have already been checked without finding a positive count. The loop increases `index` until a match or array length, so it makes progress. Always handle empty data and the one-past-end sentinel. Avoid `i <= data.length` when you access `data[i]`. `continue` resumes the next iteration, including the update in an ordinary `for`. An unlabelled `break` ends the innermost applicable loop, or switch statement. A labelled break can leave a larger statement, while a labelled continue targets a labelled loop. A helper method returning a value can make nested-loop escape simpler than flags or labels. Choose based on which state the caller needs after the search.

## Methods, scope and overload resolution

A method has a name, typed parameters, result or `void`, modifiers and body. Its declaration describes a contract, but preconditions must still be validated at the appropriate boundary. A small method gives the caller one stable responsibility to test. `summarize(int[][])` returns an immutable `Summary` of total units, empty bins and unavailable bins. `firstAtLeast(int[][], int)` returns an `Optional<Position>` because absence is a normal outcome. `nextAvailableIndex` uses `-1` with a clearly documented array index domain. Either representation requires the caller to handle absence.

Java passes every argument by value. Passing an `int[][]` copies the outer-array reference, so edits through either reference can affect the other. Reassigning a parameter does not rebind the caller's local. A `static` method belongs to its class and has no `this`; it can use static state or references received from the caller. An instance method can access its receiver and can participate in overriding. Avoid accidental cross-call state by choosing immutable constants or instance ownership with explicit lifecycle. A local's scope generally runs from declaration through its enclosing block. A loop variable declared in its initializer has loop scope. A static field may be visible where its name is not hidden by a local. Qualify or rename names when shadowing would make the code unclear. Static habit does not magically make methods thread-safe when they mutate shared objects.

Overloading chooses among methods with a shared name and differing applicable parameter types at compile time. It uses static argument types, applicability rules such as conversions, and specificity. There is no overload based only on result type. With `availableUnits(int[])` and `availableUnits(int[][])`, a typed variable selects the one-dimensional or room traversal. An uncast `null` argument is ambiguous because it can match two unrelated array types. In a method family `inspect(long)` and `inspect(Integer)`, `inspect(3)` can choose primitive widening before boxing. A proper override, by contrast, is selected from the receiver's runtime class when a method is invoked under the applicable dispatch rules. Use different names when two overloads would have unrelated effects. Introducing a new overload can alter recompiled callers even when old binaries keep their linked method signature.

## Arrays, irregular rows and ownership

An array is an object with a fixed length and indexed elements. A newly created primitive array has zero-initialized elements. A reference array starts with null entries where not initialized. An `int[][]` is an array of row references. It can have rows with different lengths, empty rows or null rows unless validation rejects null entries. Its outer array length gives the row count, never the length of every row. A direct primitive array access uses an index checked at runtime. Check both row and column before reading a room entry. Assigning or passing an outer array reference shares the entire reachable structure. `room.clone()` copies the row references. Deep copy each row when the caller requires a detached snapshot.

Array covariance in reference arrays can lead to a runtime store failure when a wide reference points to a narrower array. For example, an `Object[]` reference can refer to a `String[]`, but storing an `Integer` into that actual array causes `ArrayStoreException`. Primitive arrays do not have that element-type relationship. Java does not promise a portable low-level object layout. At the language level, using primitive `int[]` avoids wrapper references for each element, while an `int[][]` has separate row objects. For a measured tight numerical workload, profile locality and allocation before picking a flattened representation. Complete scans are generally O(number of rows + number of bins) time. Empty rows still have traversal cost. The scalar summary and row-major search each use constant extra storage aside from their returned results.

## Full scan versus first match

Every bin count is nonnegative or `-1` for unavailable. A zero count is an empty bin. A null row and a count below `-1` are invalid if visited. The [full scan](../examples/src/handbook/fundamentals/ShelfScan.java) visits each row and each bin, validates it, and computes a `long` total. `availableUnits(int[])` does equivalent one-row traversal, using enhanced `for`. `firstAtLeast` uses nested counted `for` loops to retain coordinates, with early return after the first row-major match. A search may not see corrupt rows past its match. It is legitimate to expose that distinction as two methods with different contracts. Never substitute a successful early query for a completed validation gate. When callers need both validated data and a lookup, validate before search or construct an immutable validated representation initially.

```mermaid
flowchart TD
  Input[Irregular row references] --> Validate[Validate each visited row and count]
  Validate --> Scan[Summary visits all bins]
  Validate --> Search[First match visits a prefix]
  Scan --> Counts[Units, empty bins, unavailable bins]
  Search --> Position[Optional row and column]
```

With `{{0,-1,3},{},{2,8}}`, summary is 13 units, 1 empty and 1 unavailable. The first bin with at least 4 is `(row=2, column=1)` at 8 units. The verifier checks these outputs and demonstrates that `{{7},{-2}}` can return a prefix match for 7 but rejects a full scan. Status `2` means a bad CLI invocation. The CLI loads its own valid synthetic array by design. It is not an importer that handles malformed data files. Run `./verify.sh` from the module root, compare [ShelfChecks](../tests/handbook/fundamentals/ShelfChecks.java), and solve the [practice](../flow-practical-tasks.md) and [assessment](../flow-assessment.md).

## KEY NOTES FOR REVISION

- Decide whether an operation visits every element or can exit on a prefix.
- Use short-circuit guards, stable branch ordering and small methods to isolate exact behavior.
- A switch statement and expression have different result responsibilities. Use `yield` inside a block arm.
- Overloads are selected from compile-time argument types. Array references alias until deliberately copied.
- An outer array stores row references. Read each actual row's length and define your null/empty policy.
- Keep accumulation wide enough for more than one primitive input and test edge cases of array lengths.

## Research notes

Checked on 2026-12-08 against OpenJDK source and executed Java 21 examples. The direct JLS statements chapter returned HTTP tunnel 403. [OpenJDK compiler flow and definite assignment](https://github.com/openjdk/jdk21u/blob/master/src/jdk.compiler/share/classes/com/sun/tools/javac/comp/Flow.java) · [Method resolution implementation](https://github.com/openjdk/jdk21u/blob/master/src/jdk.compiler/share/classes/com/sun/tools/javac/comp/Resolve.java) · [Arrays implementation](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/util/Arrays.java) · [JLS statements](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html)
