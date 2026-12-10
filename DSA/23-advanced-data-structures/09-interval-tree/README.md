# Augmented AVL interval trees

## A — Purpose and contract

An insert-only set of closed intervals [lo,hi] supports finding one overlapping interval. Endpoints may be extreme long values. Duplicate intervals are ignored. The AVL key is (lo,hi), and every subtree stores its maximum high endpoint. This API does not implement deletion or report all overlaps.

## B — Invariant and correctness

AVL rotations preserve the lexicographic interval order. Pull recomputes height and maximum high after every change. If a left subtree has maxHigh<query.lo, none of its intervals can overlap. Otherwise search left after ruling out the current node. If that promising left branch contains no overlap, all its candidate starts must exceed query.hi, which also rules out the ordered right subtree. This justifies a single-branch search for one overlap.

## C — Diagram

```text
node [5,8], max8
left [1,3], max3
query [3,4] descends left: max3 >= query.lo3
```

## D — Algorithm steps

Insert by (lo,hi), update metadata, and rotate on AVL imbalance. For overlap, first check the current interval using lo≤other.hi and other.lo≤hi. Otherwise choose the left subtree if its max reaches the query’s low endpoint; if not, choose right.

## E — Java implementation

[Complete Java source](../examples/OrderedProbabilistic.java). Generated source has not been compiled or executed after the user’s testing waiver. Demonstration mains are examples, not recorded test results.

## F — Two normal and boundary traces

Normal: insert [5,8] and [1,3]; query [3,4] finds [1,3] because touching counts. Query [6,7] finds [5,8]. Boundary: query [9,10] finds nothing; point interval [3,3] can overlap at3; an empty tree returns empty. Reversed endpoints reject and duplicate insertion changes no represented interval.

## G — Baseline and optimized approaches

Scanning all intervals is O(n). An unaugmented BST cannot prune by high endpoints. An AVL tree supplies logarithmic height and maxHigh pruning. A start-sorted map suffices for nonoverlapping calendar bookings, but arbitrary overlapping stored intervals require stronger indexing.

## H — Complexity

O(log n) insertion and one-overlap search, O(n) storage. Recursive insertion uses O(log n) stack; search is iterative. Reporting every overlap is a separate output-sensitive traversal, not this method.

## I — Recognition

Dynamic intersection existence among arbitrary closed intervals suggests max-end augmentation. Define whether touching endpoints overlap; half-open calendar intervals use a different predicate.

## J — Mistakes and failures

Do not forget maxHigh pulls after rotations. Do not change closed intervals to half-open without changing comparisons. Do not promise deletion or complete overlap enumeration from a one-result API.

## K — Practice

Original interval tasks below are exact API matches. LC729 My Calendar I is useful contrast: it uses nonoverlapping half-open bookings. Metadata/access unverified; Not Started.

## L — Worked reasoning

For query [3,4], [5,8] itself fails because5>4. The left max equals3, which is enough for closed contact, so [1,3] is a valid answer. Replacing >= with > would incorrectly discard it.

## M — Exercises

9. Reproduce both ordinary cases and boundary cases above; derive the proof without reading it. Then solve the corresponding [exercise](../EXERCISES.md). [Separate answer](../SOLUTIONS.md#9-interval-tree).

## N — Interview checks

Why augment maximum high rather than minimum high? The key question is whether any endpoint can reach the query’s low boundary. What metadata must a rotation repair? Both moved nodes, bottom-up.

## O — Revision and references

Review on days 1, 3, 7, 14 and 30. Original manual reasoning; external metadata/access remain unverified. [Execution policy](../../VALIDATION_REPORT.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)
