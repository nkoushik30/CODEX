# Foundations exercise solutions

Work through [the detailed lessons](README.md#detailed-foundation-lessons) before using these answers. [FoundationsExercises.java](examples/FoundationsExercises.java) contains executable copy accounting, parser summation and all-value-pair methods. Job/generic/dynamic-array examples are in [FoundationsLab.java](examples/FoundationsLab.java); numeric parsing is in [FastIO.java](examples/FastIO.java).

## Analysis 1 — Doubling-copy totals

With initial capacity1, resizing copies1,2,4,… only when the array is full. Counts for1,2,3,8,9,16 appends are respectively0,1,3,7,15,15. The eighth append fills capacity8 without resizing; the ninth triggers the copy of8. `doublingCopies` drives the actual example array and reads its counter, so values can be checked rather than inferred from a timing benchmark. Empty input makes0 copies.

## Analysis 2 — Fixed-increment growth

When growing from capacity0 by k, copied capacities are k,2k,…,qk where q=floor((n−1)/k) for n>0. Sum=kq(q+1)/2; for fixed k this is Θ(n²/k), hence Θ(n²) in n. `fixedIncrementCopies` computes this formula; `simulateFixedIncrement` independently walks each append and accumulates only when full. They are compared across300 counts and10 increments. The simulation counts operations without allocating payload arrays; it does not measure runtime. For n9,k1, copies36; k2 gives20. Negative count/nonpositive increment is rejected.

## Java ordering 1 — Equal-priority jobs

Natural Job ordering compares priority using Integer.compare, then name. Jobs (4,c),(4,a),(4,b) sort to a,b,c. A TreeSet with a comparator comparing priority alone considers all three equal as keys and keeps one representative; that differs from a list sort, which preserves all elements. If distinct identity matters, include the fields representing identity or use a count/list per priority. The lab’s record includes both fields in compareTo and equals.

## Java arithmetic 2 — Promotion and checked overflow

`(long)50000*50000` is2500000000; int multiplication occurs too early in `(long)(50000*50000)`. `Math.addExact(Long.MAX_VALUE,1)` throws ArithmeticException. Generic Integer fields can be null; either reject null at the contract boundary or explicitly handle it before unboxing. Do not use object identity to compare wrapper numeric values. These language examples accompany the implementation tests rather than claiming benchmark results.

## Fast I/O 1 — Mixed-sign whitespace sum

`sumInput` reads a nonnegative count and exactly that many long values through the shared parser. `3 +0 -0 7` sums to7, including tabs/CRLF in place of spaces and EOF immediately after7. The method uses checked addition and reports malformed/missing/overflowing tokens rather than inventing zero values. Extra tokens after the requested count are not consumed by this sum task; a stricter format checker would explicitly require EOF.

## Fast I/O 2 — Refill and EOF boundaries

The parser test builds1000 arbitrary signed-long values, separated by spaces/newlines, exceeding4096 bytes. It parses each exactly, covering many refill boundaries. Long.MIN_VALUE/MAX_VALUE are included explicitly. Additional tests reject missing/sign-only/overflow/invalid tokens, verify int narrowing, read42 terminated directly by EOF, and repeat missing reads twice; each must throw EOFException. The fixed parser stores the negative EOF state so stale buffer bytes cannot be read on a later call.

## Problem method 1 — All distinct value pairs

The changed contract returns unordered value pairs, not original indices or every index combination. `allValuePairs` keeps prior values in a set and, when a complement exists, normalizes the pair as (min,max) in another set. Query before insertion ensures (3,3) requires two occurrences. Sort the distinct output pairs for deterministic display. On `[3,3,2,4,4,2]` target6 the result is `(2,4),(3,3)` exactly once each. Singleton3 yields no pair.

For n values and m output pairs: expected O(n+m log m) time including sorted output, O(n+m) retained storage. Complement arithmetic is long-range checked before narrowing to int. If output were all index pairs instead, m could be Θ(n²), and emitting that many answers itself costs Ω(m); do not carry over the distinct-value-pair output bound blindly.

## Problem method 2 — Timed mock and review

A sample20-minute agenda is5 minutes contract/examples/baseline,10 minutes implementation/tests and5 minutes proof/complexity/tradeoffs. Record whether a hint was used, one incorrect assumption and a concrete next revision date. Reattempt after1,3,7 days without viewing code, then extend to14/30 days. This is learner work: no session or mastery checkbox is pre-marked complete. An acceptable explanation ties query-before-insert to distinct indices, expected hash-table cost to the stated assumptions, and numeric promotion to valid complement lookup.

## Execution evidence

`FoundationsChecks` tests actual dynamic-array behavior, formula versus operation simulation, comparator extremes/ties, numeric promotion/overflow, parser boundaries and all-pair contract changes. Run the root verification script with a Java17 home for actual platform checks; the dated validation report records executed assertion counts.
