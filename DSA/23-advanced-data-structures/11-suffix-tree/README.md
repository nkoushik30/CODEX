# Suffix trees through explicit compressed insertion

## A — Purpose and contract

This is a compressed suffix trie, a suffix tree built by naive suffix insertion. It answers substring membership and exact-suffix membership. Edge labels are [start,end) references into immutable source text; terminal flags distinguish suffix endings, including the empty suffix at the root. It is deliberately not an Ukkonen implementation.

## B — Invariant and correctness

Every suffix is a root path ending at a terminal vertex. An edge stores a maximal shared prefix until branching or a terminal boundary. Insertion either follows a complete edge, adds a new leaf, or splits an edge at the first mismatch/end. Splitting preserves the old edge remainder and adds only the new suffix remainder, so all previously represented suffixes remain. Substrings are prefixes of suffixes and may finish inside an edge; exact suffixes must end at a terminal vertex.

## C — Diagram

```text
aba:
root --a--> terminal (suffix a) --ba--> terminal (suffix aba)
root --ba--> terminal (suffix ba)
```

## D — Algorithm steps

Insert suffix starts from0 through n−1. Compare directly along edge-label ranges. At an interior mismatch, create a split vertex and reattach the old remainder and new remainder. At an interior suffix ending, split and mark the new parent terminal. Membership traverses edges; suffix membership also checks the terminal flag at an edge boundary.

## E — Java implementation

[Complete Java source](../examples/SuffixStructures.java). Generated source has not been compiled or executed after the user’s testing waiver. Demonstration mains are examples, not recorded test results.

## F — Two normal and boundary traces

Normal aba: contains(ab)=true but isSuffix(ab)=false; isSuffix(ba)=true and isSuffix(a)=true. Second normal banana: contains(nan)=true, isSuffix(nan)=false, isSuffix(ana)=true. Boundary: empty text contains and ends with the empty pattern; no nonempty pattern matches. Repeated aaaa creates terminal boundaries along a compressed chain rather than losing shorter suffixes.

## G — Baseline and optimized approaches

An uncompressed suffix trie can have O(n²) nodes. Compressed edge labels reduce tree nodes/edges to O(n), but naive insertion still does O(n²) character comparisons on repetitive inputs. Ukkonen achieves linear construction under suitable alphabet lookup assumptions using active points, suffix links, shared leaf ends and amortized extension rules; those mechanisms are not claimed by this implementation.

## H — Complexity

O(n²+n log σ) construction under TreeMap child lookup, O(n) nodes/edge references and O(n) original text storage; O(m log σ) pattern lookup in the general ordered-map bound. No recursive construction. Explicit text cap5000 reflects quadratic work, not a performance measurement.

## I — Recognition

Membership for many patterns against one indexed text and branching substring structure motivate suffix trees. Use suffix arrays for a simpler static index if tree navigation is unnecessary.

## J — Mistakes and failures

Do not copy every edge substring, omit terminal suffix boundaries without a unique sentinel, or advertise naive insertion as linear Ukkonen. A pattern ending inside an edge is a substring but not necessarily a suffix.

## K — Practice

Original substring/suffix distinction tasks below. LC28 is related membership practice but expects the first occurrence index; this tree does not return that index directly. Metadata/access unverified; Not Started.

## L — Worked reasoning

For aba, inserting suffix a stops inside the existing aba edge after one unit. Split into a terminal a vertex and ba child. Without the split/terminal marker, exact suffix(a) would be incorrectly rejected or every prefix incorrectly accepted.

## M — Exercises

11. Reproduce both ordinary cases and boundary cases above; derive the proof without reading it. Then solve the corresponding [exercise](../EXERCISES.md). [Separate answer](../SOLUTIONS.md#11-suffix-tree).

## N — Interview checks

Why does compression save space but not automatically time? Long shared prefixes may still be rescanned for every suffix. How does a unique sentinel help? It makes suffix endings explicit leaves, but requires an alphabet representation with an unused symbol.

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

[Previous lesson](../10-suffix-array/README.md) · [Next lesson](../12-suffix-automaton/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
