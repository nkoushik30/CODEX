# Algorithm analysis: bounds, cases and amortization

## A — What analysis answers

An algorithm is a finite, effective sequence of unambiguous operations that maps valid inputs to the specified outputs. It has a contract: what inputs are accepted, what result is guaranteed and what mutation is allowed. Correctness and termination come before speed. A fast method that skips valid answers does not solve the problem.

Resource analysis asks how work/storage grow with input size, under a stated model. Define n, and other parameters such as graph edges E, numeric capacity C or output count K. Count primitive operations rather than treating every source line as equal work: `list.contains` may scan an entire list, and a string comparison may inspect many characters. Asymptotic bounds organize growth, while measurement addresses actual runtime on a particular workload and machine.

Prerequisites are loops, arrays and elementary algebra. Use bounds to reject an infeasible plan or compare alternatives; do not use them as exact millisecond predictions.

## B — Mathematical meanings and recurrences

### O, Ω and Θ

For nonnegative functions, f(n) is O(g(n)) if there exist constants c>0 and n₀ such that f(n)≤c·g(n) for every n≥n₀. It is Ω(g(n)) when f(n)≥c·g(n) eventually. It is Θ(g(n)) when both upper and lower bounds hold. For f(n)=3n+7, n≥7 gives 3n≤f(n)≤4n, proving Θ(n). An O(n²) bound on this same f is also true but less informative.

O is not a synonym for worst case, and Ω is not a synonym for best case. One may bound the best, expected or worst running-time function with any of these notations. Always identify the function being bounded.

### Best, average and worst cases

Linear search of n elements can find a match first (Θ(1)) or inspect all n (Θ(n)). If the target is guaranteed present and equally likely at each index, expected comparisons are (1+…+n)/n=(n+1)/2, still Θ(n). Changing that probability model changes the expectation. Uniform random input is an assumption, not a property of the algorithm.

### Space and output

Auxiliary space is working storage beyond the input, with output exclusion explicitly stated. Total memory includes input, output, working structures and recursion frames. An O(1)-workspace in-place routine can still return an O(n) result if it allocates one; count it separately. Recursion uses memory proportional to maximum simultaneous frame depth, not total calls. A balanced divide-and-conquer tree has many calls but only O(log n) active frames along one path.

### Recurrences and the Master Theorem

For T(n)=aT(n/b)+f(n), with constants a≥1,b>1 and regular subproblem sizes, let p=log_b(a):

| Condition | Bound | Required reasoning |
|---|---|---|
| f(n)=O(n^(p−ε)) for some ε>0 | Θ(n^p) | Leaves dominate. |
| f(n)=Θ(n^p) | Θ(n^p log n) | Each logarithmic level has comparable work. |
| f(n)=Ω(n^(p+ε)) and a·f(n/b)≤c·f(n), c<1 eventually | Θ(f(n)) | Root work dominates with regularity. |

Merge sort: 2T(n/2)+Θ(n), p=1, gives Θ(n log n). Binary search: T(n/2)+Θ(1), p=0, gives Θ(log n). T(n−1)+Θ(n) does not fit constant-factor shrinking; summing n+(n−1)+…+1 gives Θ(n²). Do not force irregular recurrences or borderline logarithmic factors into one of the three basic cases without checking an appropriate extension.

## C — Recursion-tree visualization

```mermaid
graph TD
  a["n merge work"] --> b["n/2"]
  a --> c["n/2"]
  b --> d["n/4"]
  b --> e["n/4"]
  c --> f["n/4"]
  c --> g["n/4"]
```

At each merge-sort level, subproblem sizes sum to n. There are about log₂ n merge levels, giving n log n work; leaf processing adds n.

## D — A repeatable analysis procedure

1. Define input parameters and the operation counted.
2. Identify loops, recursive calls and hidden library costs.
3. Bound each phase; add sequential phases and multiply genuinely nested independent ranges.
4. Track peak simultaneously live storage, including recursive frames.
5. State input assumptions and which case/probability model is analyzed.
6. Check edge cases and output size, then compare with constraints.

For nested loops `for i=0..n−1` and `for j=i+1..n−1`, do not count n² exactly: comparisons sum to n(n−1)/2, which is Θ(n²). For two pointers that only move forward, a nested-looking while loop can still make O(n) total moves.

## E — Executable operation accounting

[FoundationsLab.java](../examples/FoundationsLab.java) contains a doubling `DynamicIntArray` with an explicit copied-element counter, plus binary-search iteration counts. Its `append` implementation doubles capacity only when full, copies old contents, then writes the new value. No timings are claimed. Run `DSA_JAVA_HOME=/path/to/jdk17 bash DSA/scripts/verify.sh` from the repository root.

## F — Two dry runs: actual versus amortized cost

### Append values0 through4, initial capacity1

| Append | Size before | Capacity before | Copied this time | New capacity | Total copies |
|---:|---:|---:|---:|---:|---:|
| 0 | 0 | 1 | 0 | 1 | 0 |
| 1 | 1 | 1 | 1 | 2 | 1 |
| 2 | 2 | 2 | 2 | 4 | 3 |
| 3 | 3 | 4 | 0 | 4 | 3 |
| 4 | 4 | 4 | 4 | 8 | 7 |

A single append can copy Θ(n), but copies over n appends form 1+2+4+…<2n, plus n value writes. Total work is Θ(n), so append is O(1) amortized. This is a bound on an operation sequence, without randomness.

### Ninth append and empty structure

After eight values, size=8, capacity=8 and total copies=7. Appending the ninth copies8, gives capacity16 and total copies15, still <2·9. By contrast an empty structure has size0 and capacity1; `get(0)` is rejected. Reserved capacity differs from logical size, so never report capacity as the number of stored values.

## G — Compare representations

A fixed array has no automatic append beyond its length. Growing by one slot each append copies 1+2+…+n=Θ(n²) values. Geometric growth gives linear total copies while reserving unused slots. A linked structure avoids whole-array copies but incurs node/reference overhead and O(n) indexed access. These are different access and memory tradeoffs, not a universal ranking.

A potential proof uses Φ=2·size−capacity. Without resize, append has actual work1 and potential increase2, amortized3. With full capacity m, copying m plus the write costs m+1; potential changes from m to2, giving amortized(m+1)+(2−m)=3. Account for the initial potential when summing. This proves a sequence guarantee while permitting expensive individual operations.

## H — Complexity derivation

Dynamic append: O(1) amortized time, O(n) worst per resizing operation, and O(n) backing capacity after n>0 appends; indexed get is O(1). The copy operation temporarily retains old and new arrays, still O(n) peak memory. Binary search needs O(log n) iterations in the worst case, O(1) best for a middle match, O(1) iterative workspace. Space counts array capacity, not only assigned cells. No meaningful probabilistic average append bound is needed because amortization already applies to every legal sequence under this growth rule.

## I — Constraint-based estimation

At n=100,000, all pairs are about5 billion comparisons; sorting involves roughly n log₂ n≈1.7 million comparison-scale steps, before accounting for constants. This is a rejection/selection heuristic, not a time-limit guarantee. A DP with n=100 and C=10^9 still has an infeasible nC state space; numeric values and encoded bit lengths matter. Include test-case counts and output size in the budget.

## J — Mistakes

Big-O does not prove correctness. Worst-case and average-case analyses are different functions. A nested library operation can change a loop's bound. An O(n) output sets an Ω(n) output-time floor in an ordinary sequential model. Doubling overflows can break capacity calculations; the lab uses checked multiplication and remains bounded by Java array and heap limits. Runtime benchmarks must include warmup/measurement methodology and cannot be inferred from operation counters.

## K — Practice

Use original tasks here rather than attaching unrelated LeetCode problems to notation. For later concrete patterns, [the problem index](../../PROBLEM_INDEX.md) supplies candidate links with honest metadata status.

## L — Worked analysis

Compare fixed increment versus doubling for nine appends. Incrementing capacity by one copies0+1+…+8=36 elements; doubling copies1+2+4+8=15. Both store the same values and perform nine writes, but the sequence growth differs: Θ(n²) versus Θ(n). The table in F matches the doubling source exactly. Neither number is a measured elapsed-time result.

## M — Exercises

1. Sum copied-element counts for 1,2,3,8,9,16 appends and compare with the executable counter.
2. Derive the cost of increasing capacity by a fixed positive constant k instead of doubling; test a small n by simulation.

Expected normal count for9 is15; empty input gives0 copies. Separate answers are in [SOLUTIONS.md](../SOLUTIONS.md).

## N — Interview questions

**Can O(1) amortized hide O(n) latency?** Yes, a resize is still linear. **Is Ω best case?** No; it is a lower-bound relation for whichever case function is specified. **Why not call merge sort O(n²)?** That upper bound is true but loose; Θ(n log n) is more informative. **Follow-up:** how would a strict per-operation latency requirement affect array growth design?

## O — Revision

Define n/model/case; use correct upper/lower/tight bounds; distinguish average from amortized; include auxiliary/output/stack space; verify recurrence assumptions. Five checks: prove3n+7 is Θ(n), derive linear-search expectation under a model, sum geometric copies, solve merge-sort recurrence, explain why T(n−1)+n is outside the basic Master form.

References: [Princeton Algorithms analysis materials](https://algs4.cs.princeton.edu/14analysis/) (direct page not yet retrieved), [research status](../../REFERENCES.md). All prose and lab code here are original.

[Previous: chapter home](../README.md) · [Chapter home](../README.md) · [Main handbook](../../README.md) · [Next: Java essentials](../02-java-collections/README.md) · [Practice](../PROBLEMS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Start](../../README.md) · [Next lesson](../02-java-collections/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
