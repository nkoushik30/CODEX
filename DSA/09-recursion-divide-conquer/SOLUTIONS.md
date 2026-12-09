# Recursion — separate worked answers

Attempt [EXERCISES.md](EXERCISES.md) first. Full original Java17 methods are in [RecursionLab.java](examples/RecursionLab.java); shared search/sort references retain canonical sources/tests. Local validation is not online acceptance.

## 1. Base, progress and frame semantics

Factorial0=1, and factorial(n)=n*factorial(n−1) for n≥1. Negative input rejects rather than moving away from the base. Functional factorial3 descends3→2→1→0 and returns1,1,2,6. Accumulator invariant acc*remaining! stays constant through(3,1)→(2,3)→(1,6)→(0,6). The loop performs the same updates without recursive invocations. All three give factorial5=120 and use exact BigInteger arithmetic.

Ordinary Java does not guarantee tail-call elimination. Functional and accumulator variants retain O(n) conceptual pending frames; large exact numbers also have bit-dependent arithmetic/storage, and tail frames may retain growing accumulators. Iteration uses constant control references but still growing numeric memory. [Actual compiled bytecode](../research/recursion-bytecode.txt) records local invokes/returns, not a promise about all JIT behavior. Tests independently multiply factorials0..60.

Mutual even3→odd2→even1→odd0=false; even0=true/odd0=false. n decreases across the method cycle, proving termination. Recursion costs O(n) time/stack; the provided bit-based alternative O(1) word work. A method calling another method is not infinite recursion merely because the call graph has a cycle; the state measure matters.

## 2. Trees, recurrence and live memory

Linear sum T(n)=T(n−1)+O(1): n+1 calls, O(n) depth. Balanced sum T(n)=T(floor n/2)+T(ceil n/2)+O(1): for n≥1, n leaves+n−1 internal nodes=2n−1, logarithmic depth and linear work. Empty has its own one-call base. Recursive binary follows one half, logarithmic calls/depth. Merge has linear combine at logarithmic levels, O(n log n) worst plus buffer. Canonical quicksort has partition-size-dependent time, and smaller-side recursion/tail loops limit live stack independently of time.

Subsets have2^(n+1)−1 call nodes and2^n outputs with only O(n) current path depth. Explicit copied outputs cost O(n2^n), not just O(2^n) empty calls. Example n8 sum has15 calls/depth4; subsets have511 calls/depth9/256 leaves. A tree is total work, a stack one simultaneous path. Arbitrary-precision factorial costs require operand-bit analysis beyond a unit-multiply recurrence. [Detailed derivation](02-trees-recurrences/README.md).

## 3. Arrays, bounds and text units

Functional array sum at i returns the suffix total; parameterized version carries the processed-prefix total. [3,−2,4] is3+(−2+(4+0))=5, or accumulator0→3→1→5. Empty0; two MAX ints sum4294967294L. Recursive maximum returns OptionalInt.empty on empty and present MIN for[MIN], preserving every valid int payload. Loops independently verify these results.

Recursive reverse works on a copied char array, swaps outside units and recurses inward. abc→cba, empty unchanged. Palindrome abba compares a/a,b/b→true; abca fails b/c; empty true. A supplementary emoji's raw surrogate units reverse to invalid pair order under this explicitly unit-based contract; code-point/grapheme reversal is a different task. Direct unit-oracle construction uses result[i]=text[n−1−i], not StringBuilder.reverse, which preserves surrogate pairs.

Bounds prevent O(n²) suffix copying. Linear recursive sum/max/reverse/palindrome need O(n) frames in ordinary Java; iterative sums use O(1) control, iterative string reverse O(n) output with O(1) control. Text remains immutable, arrays unmodified by these sum/max methods. The conversion adapter344 instead mutates a supplied char[] iteratively and avoids long recursion.

## 4. Pick/not-pick and output contracts

At i, path contains choices before i. Exclude first without mutation; include by append, recurse, then restore old length/remove last. At i=n copy the output, preventing later undo from altering previous results. The two branches partition all positional choices by current inclusion. ab gives[empty,b,a,ab]; [1,2] gives[[],[2],[1],[1,2]]. Empty input yields one empty result. aa or[1,1] has two equal single-item contents because input positions differ; the method does not deduplicate.

Guard safe doubling against maximumResults/2 before multiplication; n10 requires1024, so budget1000 rejects before traversal. Empty still needs positive budget1. Any admitted int budget has n≤30, but a large budget can still exhaust actual output memory. Returned inner/outer lists are immutable; string paths snapshot at leaves. Independent mask enumeration maps input i to bit(n−1−i) to reproduce exclude-first order while using a different control algorithm.

Time/output O(n2^n), current path/recursion O(n) excluding output. A lazy visitor saves retention, not emitted output work; unique value subsets need a different duplicate rule. [Adapter78](leetcode-solutions/78/Solution.java) uses a documented1,048,576-output guard (admits length≤20); conventional distinct inputs avoid positional duplicate contents. It does not claim online acceptance or support unbounded output.

## 5. Divide/conquer and canonical ranges

Balanced sum[3,−2,4] solves[0,1)=3 and[1,3)=2, combines5; empty0/single value bases, O(n) work/log depth. [Recursive binary](../07-searching/examples/SearchExtensions.java) retains one half-open boundary region; [1,2,2,2,5],2 follows[0,5)→[0,2)→[0,1)→[1,1), returning first1. Empty returns−1 after checking the boundary, not a false match at0.

[Merge sort](../08-sorting/examples/SortingAlgorithms.java) sorts both index halves then combines stably, left ties first, with O(n) buffer and worst O(n log n) work. [Quicksort](../08-sorting/examples/PartitionSorts.java) partitions by value first; Lomuto excludes its finalized pivot, Hoare retains both[lo,split]/[split+1,hi], three-way excludes its equal band. Shared seed/normal/edge traces are in [Sorting lessons](../08-sorting/03-quick-partitions/README.md). Smaller-side recursion bounds actual stack O(log n) even when partition work is quadratic.

[OrderPairCounts](../08-sorting/examples/OrderPairCounts.java) shows a richer combine: original-index left/right/cross categories, sorted-half cross predicates, then merge. Simply sorting the input before counting would lose index relationships. Reuse canonical methods with their contracts rather than drifting duplicate copies. Their suites are run by root validation.

## 6. Explicit continuations and safe conversion

For tail state, a loop retains only the changing parameters/accumulator. For multi-child balanced sum, frame(low,high,expanded) represents its continuation. Push combine, right, left so left executes first under LIFO. Leaves push a returned value; expanded frame pops right then left and pushes sum. This reproduces recursive return order and keeps pending state explicit.

[3,−2,4]: left returns3; right leaves−2,4 combine to2; root combines3+2=5. There are5 logical calls plus2 combine-frame visits=7 processing steps. Empty frame returns one0, singleton its value. A20,000-ones array sums20,000 using explicit frames, balanced recursion and loop; iterative reverse handles20,001 units. Tests deliberately avoid asserting an environment-specific point at which a linear recursive method overflows.

sumWithFrames O(n) work/O(log n) live heap frames/results for its balanced tree and constant JVM recursive depth. It allocates O(n) objects over time, not simultaneously. Conversion can move required state to the heap rather than remove it; output and BigInteger memory remain. StackOverflowError is not normal flow control, and a larger finite stack cannot prove arbitrary-depth safety. [Full conversion lesson](06-iteration-stack/README.md), [independent RecursionChecks](tests/RecursionChecks.java).

[Lessons](README.md) · [Exercises](EXERCISES.md) · [Adapters](leetcode-solutions/README.md)
