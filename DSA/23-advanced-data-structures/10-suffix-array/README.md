# Suffix arrays, doubling ranks and LCP

## A — Purpose and contract

Index every nonempty suffix of a UTF-16 String in lexicographic order. Return start indices, not copied suffixes. LCP[i] compares suffix sa[i] with sa[i−1], and LCP[0]=0. LCP assumes a correctly sorted suffix array, while validating its permutation shape. Empty-pattern counting here counts n nonempty suffixes rather than n+1 text boundaries.

## B — Invariant and correctness

At doubling step k, ranks describe prefixes of length k. Sorting by (rank[i],rank[i+k]) orders prefixes of length2k; missing second halves get rank−1. Equal pairs receive equal new ranks. After covering the entire string or assigning unique ranks, order is the suffix order. Kasai’s LCP scan reuses h−1 because dropping a common first character leaves that many common characters in the next suffix comparison, yielding linear total extension work.

## C — Diagram

```text
banana suffix starts: [5,3,1,0,4,2]
suffixes: a, ana, anana, banana, na, nana
LCP: [0,1,3,0,0,2]
```

## D — Algorithm steps

Initialize ranks from code units. Repeatedly comparison-sort boxed indices by rank pairs and assign dense next ranks. Build inverse suffix positions and scan original starts to compute LCP. Search a pattern with lower/upper binary bounds on prefix comparison.

## E — Java implementation

[Complete Java source](../examples/SuffixStructures.java). Generated source has not been compiled or executed after the user’s testing waiver. Demonstration mains are examples, not recorded test results.

## F — Two normal and boundary traces

Normal banana: SA=[5,3,1,0,4,2], LCP=[0,1,3,0,0,2], count(ana)=2. Second normal aaaa: SA=[3,2,1,0], LCP=[0,1,2,3], count(aa)=3. Boundary: empty text gives empty arrays and zero indexed suffix matches, even for the empty pattern. A one-character text has SA[0], LCP[0].

## G — Baseline and optimized approaches

Copying/sorting suffix strings can use O(n²) character memory. Prefix doubling retains O(n) rank/index arrays. This educational implementation uses comparison sorting: O(n log² n), not the O(n log n) radix-sorted doubling bound. Induced sorting is an advanced alternative.

## H — Complexity

O(n log² n) construction, O(n) auxiliary arrays including sorting workspace; O(n) Kasai LCP; O(m log n) naive pattern bounds for length m. Code-unit comparisons are constant-cost. Boxed indices have substantial JVM overhead.

## I — Recognition

Repeated-substring and lexicographic-suffix questions suggest suffix arrays/LCP. Static storage is compact compared with pointer-heavy suffix trees.

## J — Mistakes and failures

Do not describe Java UTF-16 indices as code-point offsets. Use−1 for missing halves to order shorter suffixes first. Do not equate all empty-pattern conventions. Passing an arbitrary permutation to LCP violates its sorted-SA precondition.

## K — Practice

LC1044 Longest Duplicate Substring, LC28 Find the Index of the First Occurrence in a String, LC459 Repeated Substring Pattern provide related practice (Hard/Easy/Easy; 60/25/35 minutes). They require output-specific wrappers. Metadata/access unverified; Not Started.

## L — Worked reasoning

The maximum LCP for banana is3, identifying ana at starts1 and3. Every pair with a common prefix appears in a contiguous lexicographic interval, so a longest repeated substring is witnessed by adjacent suffixes.

## M — Exercises

10. Reproduce both ordinary cases and boundary cases above; derive the proof without reading it. Then solve the corresponding [exercise](../EXERCISES.md). [Separate answer](../SOLUTIONS.md#10-suffix-array).

## N — Interview checks

Why do adjacent suffixes suffice for a maximum shared prefix? Everything lexicographically between two matching prefixes shares that prefix. How could construction improve? Replace comparison sorting with stable counting sorts over dense ranks.

## O — Revision and references

Review on days 1, 3, 7, 14 and 30. Original manual reasoning; external metadata/access remain unverified. [Execution policy](../../VALIDATION_REPORT.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [307. Range Sum Query - Mutable](https://leetcode.com/problems/range-sum-query-mutable/) | Medium | Design, Binary Indexed Tree, Segment Tree, Array, Divide and Conquer, Sqrt Decomposition | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#307) | Not Started |
| [327. Count of Range Sum](https://leetcode.com/problems/count-of-range-sum/) | Hard | Binary Indexed Tree, Segment Tree, Array, Binary Search, Divide and Conquer, Ordered Set, Treap, Merge Sort | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#327) | Not Started |
| [406. Queue Reconstruction by Height](https://leetcode.com/problems/queue-reconstruction-by-height/) | Medium | Binary Indexed Tree, Segment Tree, Array, Sorting | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#406) | Not Started |

[Previous lesson](../09-interval-tree/README.md) · [Next lesson](../11-suffix-tree/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
