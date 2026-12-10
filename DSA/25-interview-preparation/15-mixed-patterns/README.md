# Combining patterns without losing state

## A — Purpose and contract

Complex problems combine a generator, state summary and ordering rule. Identify each layer and the boundary information that must flow between layers.

## B — Why this matters

For substring segmentation, a trie enumerates dictionary prefixes while DP records which text positions are reachable. For a graph path with a stop bound, vertex alone is insufficient: remaining edges is part of the state. For top-k frequencies, hashing counts and a heap selects; neither alone solves both tasks.

## C — Case diagram

```text
contract -> baseline -> bottleneck -> invariant -> implementation -> review
```

## D — Step-by-step method

Trying every segmentation is exponential without memoization; trie+DP shares prefixes and positions. A heap’s comparison key must match count/tie requirements, not raw values.

## E — Java case study

[InterviewCases.java](../examples/InterviewCases.java) contains complete two-sum and access-order LRU examples. [Canonical algorithms](../../README.md) supply pattern-specific implementations. New case-study code is unexecuted.

## F — Two ordinary and boundary traces

Word break text applepenapple with words apple,pen reaches positions0→5→8→13. Top2frequencies of[1,1,1,2,2,3] are1and2 after count then selection. Boundary: empty text is segmentable by the empty decomposition; empty dictionary cannot segment nonempty text. Stop-bounded paths must not reuse a same-layer update as an extra allowed edge.

## G — Approaches and tradeoffs

Draw a pipeline: candidate generation→state transition→objective aggregation→witness reconstruction. Prove each interface: every candidate generated, every dependency available and every retained state sufficient.

## H — Complexity / measurement

Word-break bounds depend on explored trie prefixes/output and DP positions; top-k count+heap is expected O(n+d log k), d distinct values, with O(d+k) storage. State layered dimensions explicitly.

## I — Recognition cues

Use this playbook when the current phase matches its title. Tie each decision to a concrete constraint, operation or failed assumption rather than a memorized slogan.

## J — Common mistakes

For substring segmentation, a trie enumerates dictionary prefixes while DP records which text positions are reachable. For a graph path with a stop bound, vertex alone is insufficient: remaining edges is part of the state. For top-k frequencies, hashing counts and a heap selects; neither alone solves both tasks.

Do not report manual reasoning as execution or reading an answer as independent mastery.

## K — Practice

LC139 Word Break, LC347 Top K Frequent Elements and LC787 Cheapest Flights Within K Stops (35–60minutes). Metadata/access unverified; Not Started.

## L — Worked response

In-place same-layer relaxation can chain multiple newly relaxed edges and exceed the edge budget. A previous/next row enforces that every transition consumes exactly one allowed layer.

## M — Exercises

Exercise: explain why a cheapest-flight DP may need a fresh next row for each allowed edge count. [Separate answers](../SOLUTIONS.md#15-mixed-patterns).

## N — Interview checks

Draw a pipeline: candidate generation→state transition→objective aggregation→witness reconstruction. Prove each interface: every candidate generated, every dependency available and every retained state sufficient.

Explain the necessary assumptions and what would change if one were removed.

## O — Revision and references

All learner items remain Not Started. Review independently after1,3,7,14,30days. The case studies are original explanations. [Research/verification limits](../../REFERENCES.md) and [testing waiver](../../VALIDATION_REPORT.md) remain explicit.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../14-mock-interviews/README.md) · [Next lesson](../16-data-structure-design/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
