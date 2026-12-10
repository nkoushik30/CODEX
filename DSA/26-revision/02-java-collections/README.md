# Java Collections reference

## A — Purpose and contract

Retrieve the concept, its domain and proof before relying on a condensed template. Java Collections reference is a reference for applying already taught methods, with full canonical lessons linked from the chapter.

## B — Key invariant / reasoning

Pick the collection by required operations and ownership. Mutating a hash key’s equality fields after insertion can make it unreachable. Comparator return0 defines key equivalence in ordered sets, even when equals disagrees. Boxed arrays/collections have object overhead.

## C — Visual reference

| Need | Java17 tool | Operation cost / caveat |
|---|---|---|
| Indexed sequence | ArrayList | O(1)get, amortized O(1)append, O(n)middle shift |
| FIFO / stack | ArrayDeque | Amortized O(1)ends; no null |
| Key lookup | HashMap | Expected O(1); equals/hashCode must agree |
| Sorted keys | TreeMap/TreeSet | O(log n); comparator equality identifies keys |
| Extremum queue | PriorityQueue | O(log n)offer/poll, O(1)peek; iteration unsorted |
| Bit flags | BitSet | Mutable packed bits; clone for ownership |
| Stable key order | LinkedHashMap | Insertion or access order depending constructor |
| Counts | Map<Key,Long> | Remove zero entries; total differs from distinct |

## D — How to apply

State the contract, select a row/template, prove its hypothesis for the new input, manually trace the ordinary and boundary examples, then adapt the interface.

## E — Complete Java reference

[Complete Java source](../../25-interview-preparation/examples/InterviewCases.java). New templates are unexecuted; source comments state domains and ownership. [Full handbook](../../README.md) contains pattern-specific implementations.

## F — Two normal and boundary examples

Heap offers3,1,2 then successive polls return1,2,3, while its iterator is not sorted. TreeMap bag{1:1,4:2} has total3 and distinct2. Boundary:ArrayDeque rejects null; poll on empty returns null while remove throws. A null-value map cannot distinguish absence with get alone.

## G — Approach comparison

Compare the straightforward scan/enumeration baseline with the chosen indexed or summarized approach. The table and invariant above identify the condition that permits the improvement.

## H — Complexity

Use the exact bounds in the linked canonical lesson and [complexity table](../03-complexity-tables/README.md). Separate preprocessing, per-operation, auxiliary/output/stack and arbitrary-precision costs.

## I — Recognition

Use this reference when its operation/constraint matches the current task. Verify assumptions rather than matching only a title.

## J — Failure modes

Pick the collection by required operations and ownership. Mutating a hash key’s equality fields after insertion can make it unreachable. Comparator return0 defines key equivalence in ordered sets, even when equals disagrees. Boxed arrays/collections have object overhead.

Manual derivations are not execution results. Do not assume an unsupported input domain.

## K — Practice

Use the relevant chapter practice list and the [400-problem index](../../PROBLEM_INDEX.md). All learner statuses remain Not Started; official metadata/access unverified unless a dated official receipt says otherwise.

## L — Worked response

BFS uses ArrayDeque plus visited state. Ordered bag uses TreeMap<Key,count>. LRU needs lookup plus recency, either access-order LinkedHashMap or HashMap+doubly linked nodes. A PriorityQueue iterator cannot substitute for sorted traversal.

## M — Exercises

Exercise: choose containers for a BFS, ordered duplicate bag and least-recently-used cache. [Separate answer](../SOLUTIONS.md#2-java-collections).

## N — Interview checks

Explain the invariant in one sentence, give a counterexample when a premise is removed, and state time, auxiliary/output and stack costs.

## O — Revision and references

Review after1,3,7,14,30days. These summaries accompany the full lessons, not replace their proofs. [Validation policy](../../VALIDATION_REPORT.md) records the testing waiver.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../01-algorithm-cheats/README.md) · [Next lesson](../03-complexity-tables/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
