# Pattern recognition from invariants

## A — Purpose and contract

Choose a technique from information and constraints rather than a memorized keyword. Record output type, contiguity, order, value signs and whether data change.

## B — Why this matters

“Contiguous” narrows possibilities to windows/prefixes but does not prove sliding-window monotonicity. Pair lookup suggests complements only when an earlier value can be summarized without losing required multiplicity or indices. State exactly what a candidate data structure retains and why discarded history cannot affect future answers.

## C — Case diagram

```text
contract -> baseline -> bottleneck -> invariant -> implementation -> review
```

## D — Step-by-step method

Use a four-column scratch table: observable constraint, plausible technique, necessary hypothesis, counterexample if absent. Reject a pattern when its proof fails, even if it resembles a familiar problem.

## E — Java case study

[InterviewCases.java](../examples/InterviewCases.java) contains complete two-sum and access-order LRU examples. [Canonical algorithms](../../README.md) supply pattern-specific implementations. New case-study code is unexecuted.

## F — Two ordinary and boundary traces

Two-sum [2,7,11,15],target9 returns(0,1); [3,3],target6 also works because lookup precedes insertion. Boundary: [3],target6 has no pair. Signed [2,−1,2],target3 demonstrates why a positive-only window argument needs replacement by prefix/deque reasoning.

## G — Approaches and tradeoffs

For two-sum, a map of earlier value→first index preserves the information needed for the next complement. For nonnegative shortest subarrays, enlarging the window cannot decrease its sum and removing its leftmost value cannot increase it. Signed values invalidate that second pattern.

## H — Complexity / measurement

The pair baseline is O(n²); expected-map lookup is O(n) time/O(n) memory. A correct window can be O(n), but an incorrectly assumed window has no valid complexity/correctness claim.

## I — Recognition cues

Use this playbook when the current phase matches its title. Tie each decision to a concrete constraint, operation or failed assumption rather than a memorized slogan.

## J — Common mistakes

“Contiguous” narrows possibilities to windows/prefixes but does not prove sliding-window monotonicity. Pair lookup suggests complements only when an earlier value can be summarized without losing required multiplicity or indices. State exactly what a candidate data structure retains and why discarded history cannot affect future answers.

Do not report manual reasoning as execution or reading an answer as independent mastery.

## K — Practice

Original pair/window contrast; related LC1 and LC209 (Easy/Medium,25/35 minutes). Metadata/access unverified; Not Started.

## L — Worked response

Use a prior-value map for two-sum; prefix sums plus a monotonic deque for arbitrary signed shortest-at-least queries; ordinary prefix sums for immutable range sums. The classification follows missing information/monotonicity, not the phrase “array problem”.

## M — Exercises

Exercise: classify two-sum, signed shortest subarray and static range sums; give the invariant and a counterexample to an unsuitable method. [Separate answers](../SOLUTIONS.md#1-pattern-recognition).

## N — Interview checks

For two-sum, a map of earlier value→first index preserves the information needed for the next complement. For nonnegative shortest subarrays, enlarging the window cannot decrease its sum and removing its leftmost value cannot increase it. Signed values invalidate that second pattern.

Explain the necessary assumptions and what would change if one were removed.

## O — Revision and references

All learner items remain Not Started. Review independently after1,3,7,14,30days. The case studies are original explanations. [Research/verification limits](../../REFERENCES.md) and [testing waiver](../../VALIDATION_REPORT.md) remain explicit.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../../24-advanced-algorithms/14-ntt/README.md) · [Next lesson](../02-constraints/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
