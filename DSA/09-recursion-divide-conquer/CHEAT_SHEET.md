# Recursion — compact reference

Always specify contract, correct base, decreasing measure, pending continuation, child sizes/local work, output and live stack. Direct versus indirect describes the call graph; functional versus accumulator describes answer flow; tail syntax is not a Java constant-stack guarantee.

| Shape | Time model | Live control/state |
|---|---|---|
| Linear n−1 chain | O(n) word work | O(n) recursive frames |
| Balanced sum two halves | O(n),2n−1 calls for n≥1 | O(log n) frames |
| One-half binary | O(log n) | O(log n) recursive frames |
| Merge two halves+linear combine | O(n log n) worst | O(n) buffer+log frames |
| Quick partition tree | Expected/balanced n log n,worst n² | Canonical smaller-side stack O(log n) |
| Pick/not-pick n−1 twice | O(n2^n) explicit copied output | O(n) path+retained outputs |
| Balanced explicit sum frames | O(n) processing | O(log n) live heap frames/returns, O(1) JVM recursion |
| Iterative accumulator | Same useful updates | O(1) control references; numeric/output space separate |

BigInteger multiplication and retained values have bit costs. Empty sum0/product factorial0=1/subsets one empty result. OptionalInt distinguishes empty maximum from valid MIN. Unit reverse/palindrome can split surrogate pairs. Bounds avoid copying suffixes. Snapshot mutable paths at leaves, restore after include, check output budget before exponential traversal.

Explicit multi-child simulation needs phase plus returned values; push combine/right/left for left-first LIFO evaluation. Safe recursion depth is environment/method dependent; use iterative/balanced alternatives for long chains, not guessed limits or StackOverflowError control flow.

[Lessons](README.md) · [Exercises](EXERCISES.md) · [Answers](SOLUTIONS.md)
