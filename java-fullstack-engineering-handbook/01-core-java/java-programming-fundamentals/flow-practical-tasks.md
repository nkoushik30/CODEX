# Practice: control flow, methods and arrays

Run `./verify.sh` from this module, then work in a scratch copy with a full JDK 21. Complete the independent tasks before opening their [solutions](solutions/flow-practical-tasks.md).

## Branches and switch expressions

**JAV-IF-01 · Guided.** Locate `switch` in `ShelfCli` and run the two summaries `sum` and `summary`. Predict the behavior of an unknown option, missing threshold and `locate 0`. Confirm a nonzero status and no successful stdout. Compare with an ordinary switch statement that explicitly uses `break`.

**JAV-IF-02 · Independent.** Create an enum `Grade` with `EMPTY`, `LOW`, `READY`, `UNAVAILABLE`. Classify `-1`, `0`, counts in `1..4` and counts ≥5. Reject smaller negative inputs. Give each bucket a switch-expression deployment label. Test exact boundaries and one impossible branch. Explain what happens when a new enum constant is added.

## Counted, enhanced and condition-first loops

**JAV-LOOP-01 · Guided.** Predict `nextAvailableIndex(new int[]{0,-1,3}, 0)`, starting at 3, and starting at 4. Print `index` on each step in a scratch copy, identify the invariant and compare with a single enhanced `for` traversal. Avoid reading index 3.

**JAV-LOOP-02 · Independent.** Given a valid `int[]` shelf, return the first run of exactly or at least `length` positive counts as its first index. Treat 0 and -1 as separators and reject a nonpositive requested length. Try an empty shelf, match beginning at first element and match at end. Use O(1) auxiliary state.

## Nested loops, break and continue

**JAV-NEST-01 · Guided.** Rework the nested locate loop first with an inner `break`, then through a helper return. Demonstrate a jagged room where a later match would overwrite the first if only the inner loop exits. Confirm expected row and column.

**JAV-NEST-02 · Independent.** Scan bins for the first location with at least 7 units, but skip an entire inaccessible row given its index. Return row and column or empty result, and demonstrate that invalid data in the skipped row is either intentionally unvisited or rejected by an earlier complete validation depending on the chosen contract.

## Parameters, scope and overloading

**JAV-METH-01 · Guided.** Call `availableUnits` with `new int[]{1,2}`, then `new int[][]{{1},{2}}`. Ask the compiler to resolve an uncast `null`. Replace it with a cast and check how ambiguity differs from runtime validation. Demonstrate local scope by printing the loop variable after its lexical block in a scratch file.

**JAV-METH-02 · Independent.** Define `inspect(long)`, `inspect(Integer)` and `inspect(int...)` with obvious labels. Determine result for `inspect(2)`, `inspect(Integer.valueOf(2))` and `inspect(1,2)`. Reduce the API surface to remove one surprising overload and explain why tests should capture rebuilt caller behavior.

## One and two dimensional array ownership

**JAV-ARR-01 · Guided.** Use a jagged array with an empty row. Clone the outer array, change a shared nonempty row, reassign one row in the clone and inspect what the original observes. Confirm a full scan rejects null rows even if other rows are valid.

**JAV-ARR-02 · Independent.** Write `snapshot(int[][])` that returns an independent copy, preserving empty rows and treating null according to a declared contract. Test changes to outer row references and inner elements after snapshot creation. State time and storage costs for jagged arrays.

## Full validation, contracts and regression checks

**JAV-CON-01 · Guided.** Compare a full summary and a prefix search on `{{7},{-2}}`. The locate with threshold 7 succeeds while the summary rejects. Write an application use case for each method and a measured check of the visited prefix and output.

**JAV-CON-02 · Independent.** An importer needs the total and the first qualifying bin only when every row is valid. Choose a two-pass or single-pass approach, prove that a qualifying early match does not admit later invalid data, and test no match, late failure, zero and unavailable.
