# Suffix automata, clones and end-position classes

## A — Purpose and contract

An immutable built suffix automaton recognizes text substrings, counts overlapping occurrences and counts distinct nonempty substrings. It operates on UTF-16 units. Empty pattern has n+1 boundary occurrences here. States store longest represented length, suffix link and ordered transition map.

## B — Invariant and correctness

Each state represents substrings sharing an end-position set. Its represented lengths are len(link)+1 through len(state). Extending with c adds a state for the new prefix and fills missing c transitions along suffix links. If an existing transition q has excessive length, clone q at len(p)+1, copy its transitions/link and redirect precisely the affected transitions. Both q and the new state link to the clone. Clones add no new ending occurrence. Summing terminal-prefix counts through suffix links in descending length gives each class its occurrence count.

## C — Diagram

```text
aba distinct substrings: a,b,ab,ba,aba =5
Each state contributes len(state)−len(link(state)).
Clones split length ranges without inventing new text endpoints.
```

## D — Algorithm steps

Begin with root length0 and link−1. Extend each code unit, create a state, redirect missing transitions and clone if required. After construction, counting-sort states by length and propagate counts from longer to linked shorter states. Walk transitions for patterns; sum length differences for distinct substrings.

## E — Java implementation

[Complete Java source](../examples/SuffixStructures.java). Generated source has not been compiled or executed after the user’s testing waiver. Demonstration mains are examples, not recorded test results.

## F — Two normal and boundary traces

Normal aba: occurrences(a)=2, occurrences(aba)=1, distinctSubstrings=5. Second normal banana: occurrences(ana)=2 and distinctSubstrings=15. Boundary: empty text has0 nonempty substrings, occurrences(empty)=1 and no nonempty matches. For aaaa, distinct nonempty substrings are a,aa,aaa,aaaa and occurrences(aa)=3, counting overlaps.

## G — Baseline and optimized approaches

Enumerating all substrings has O(n²) candidates and copying can increase character work. A suffix automaton shares end-position behavior in O(n) states/transitions for fixed alphabet. A suffix array/LCP gives distinct count n(n+1)/2−sum(LCP) with another static representation.

## H — Complexity

O(n) states and total transitions in the standard SAM bound; TreeMap lookup/update adds log σ factors to ordinary transition operations. Copying a clone’s ordered map additionally costs O(d log(d+1)) for its d copied transitions; under fixed UTF-16 alphabet this is bounded by an alphabet-dependent constant per state, while a variable-alphabet analysis must retain these copying costs. O(n) length ordering/count propagation and O(m log σ) lookup. Counts fit long under the200000-unit input cap.

## I — Recognition

Online substring-language construction, distinct substring counting and occurrence statistics suggest SAM. It indexes substrings, whereas an ordinary dictionary trie indexes explicitly inserted words.

## J — Mistakes and failures

Never give clones count1: they do not represent new text endpoints. Propagate counts in descending length. Do not sum state lengths without subtracting suffix-link lengths. Empty-pattern occurrence semantics differ from the nonempty suffix-array index.

## K — Practice

LC1044 is related repeated-substring practice; a longest-duplicate output additionally needs representative positions. Original occurrence/distinct tasks match this API. Metadata/access unverified; Not Started.

## L — Worked reasoning

For aaaa, states have longest lengths1,2,3,4 and consecutive suffix links. Each contributes1 distinct string. Propagated counts are4,3,2,1, exactly the overlapping occurrence counts. This connects length intervals and end-position counts without enumerating all substrings.

## M — Exercises

12. Reproduce both ordinary cases and boundary cases above; derive the proof without reading it. Then solve the corresponding [exercise](../EXERCISES.md). [Separate answer](../SOLUTIONS.md#12-suffix-automaton).

## N — Interview checks

Why is a clone necessary? An existing state may combine lengths that acquire different end-position behavior after extension. Why does the root need special empty handling? Boundary positions count n+1, not merely the n nonempty prefix endpoints.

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

[Previous lesson](../11-suffix-tree/README.md) · [Next lesson](../13-bloom-filter/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
