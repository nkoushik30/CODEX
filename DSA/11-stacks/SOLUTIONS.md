# Stack worked answers — separate from exercises

## 1. Stack contracts

Fixed invariant is the live prefix[0,size). Check full before writes; check empty before decrement. Linked invariant is head=newest, next=older, so a pop only changes head to its successor. All int values are data; use OptionalInt for absence. Capacity1:pushMIN succeeds,push9 fails without changes,pop givesMIN,next pop empty. Capacity0 never changes. ArrayDeque push/pop/peek consistently use the head; addLast/pop would instead remove at opposite ends. [Complete source](examples/StackStructures.java), [independent ArrayList models](tests/StackChecks.java), [proof/traces](01-stack-contracts/README.md).

## 2. Delimiters and minimum

For `([)]`, newest unmatched opening before`)` is`[`, so reject. Independent per-type counts lose that order. A value/minimum record stores min(value,oldMinimum) with every push. push3,push1,push1,pop leaves minimum1; another pop restores3. A separate-minimum stack must push when value≤oldMinimum, and pop one minimum occurrence when the corresponding value is removed. Omitting equal minima breaks rollback. Comparison preserves MIN/MAX without overflow. [Source](examples/StackStructures.java), [exhaustive reduction/rescan tests](tests/StackChecks.java), [lesson](02-delimiters-minimum/README.md).

## 3. Expressions

`12-3*(2+1)` gives postfix `12 3 2 1 + * -`, prefix `- 12 * 3 + 2 1`, fully parenthesized `(12 - (3 * (2 + 1)))`,value3. `8-3-2` gives `8 3 - 2 -` / `- - 8 3 2`,value3. `2^3^2` gives `2 3 2 ^ ^` / `^ 2 ^ 3 2`,value512; only operators strictly higher than a new^pop, preserving right associativity. Postfix pops right then left; backward prefix pops left then right. Require exactly one completed tree/value at end. Conversion can succeed even when checked evaluation later overflows or divides by zero. Negative core values are constructed through binary subtraction; signed input tokens belong to the separate150 contract. [Complete parser/evaluators/six conversions](examples/StackExpressions.java), [BigInteger/tree round-trip tests](tests/StackExpressionChecks.java), [signed150 adapter](leetcode-solutions/150/Solution.java), [paired traces/proof](03-expressions/README.md).

## 4. Monotonic neighbors

For[2,1,2,4,3], next greater[3,2,3,−1,−1], previous greater[−1,0,−1,−1,3], next smaller[1,−1,−1,4,−1], previous smaller[−1,−1,1,2,2]. Query right by scanning backward; query previous by scanning forward. Pop≤current for strict greater; pop≥current for strict smaller. Popped candidates are dominated by the closer new index, so cannot improve a future answer. Stock span=i−previousGreater; equals are included, giving[1,2,3] for[5,5,5]. Temperature equals do not qualify, giving[0,0] for[30,30]. Every index enters/leaves once, totalO(n). [Source](examples/MonotonicStacks.java), [direct scan oracle](tests/StackChecks.java), [lesson](04-monotonic-neighbors/README.md).

## 5. Rectangles

For[2,1,5,6,2,3],i1 pops2 at width1→area2;i4 pops6 at width1→6,then5 at width2→10; final flush yields3,8,6,so best10. Width=i−left−1 excludes both blockers. Equal[2,2] pops first at width1,then final representative width2→4. Matrix row histograms are[1,0,1,0,0],[2,0,2,1,1],[3,1,3,2,2],[4,0,0,3,0]. Maxima1,3,6,4; rows1..2/columns2..4 witness six1cells. Every rectangle has a bottom row, proving completeness. Cast height to long before multiplication. Core storageO(C), whereas85's explicit input copy addsO(RC). [Source](examples/MonotonicStacks.java), [range/cell enumeration tests](tests/StackChecks.java), [lesson](05-rectangles/README.md).

## 6. Simulations and decoding

[10,2,−5]:−5defeats2,then loses to10→[10]. [8,−8]→empty. [MAX,MIN]→[MIN] because negate after widening to long. Only last positive survivor and negative newcomer can approach. Repeated adjacent reduction is an independent quadratic model of the same encounter rule; production stack work isO(n).

3[a2[c]] saves("",3),then("a",2); first close yieldsacc,secondaccaccacc. Check long combined length against budget before append:9passes,8rejects.2147483647[] skips empty-piece repetition and returns empty with budget0. Nested repeat1 can copy an already long body at every level, so total time counts all materialized lengths, not just encoded+final length. Explicit frames prevent recursive call-depth failure, while output budgets separately control each builder. [Source](examples/StackSimulations.java), [collision tests](tests/StackChecks.java), [independent encoding expectations/deep tests](tests/StackExpressionChecks.java), [lesson](06-simulations-decoding/README.md).

[Exercises](EXERCISES.md) · [Chapter](README.md)
