# Deriving a correct brute-force baseline

## A — Purpose and contract

Build the smallest complete search before optimizing. State the candidate space, validity condition and how a witness is returned. The baseline must actually solve the same contract.

## B — Why this matters

For distinct-index pair sum, enumerate0≤i<j<n and compare mathematical sums in long. Every valid unordered position pair occurs exactly once. Using i≤j would admit self-reuse; iterating only adjacent items would miss candidates.

## C — Case diagram

```text
contract -> baseline -> bottleneck -> invariant -> implementation -> review
```

## D — Step-by-step method

Only after the baseline is correct, identify repeated complement search. Replace the inner search by a map of earlier values while preserving distinct-position semantics.

## E — Java case study

[InterviewCases.java](../examples/InterviewCases.java) contains complete two-sum and access-order LRU examples. [Canonical algorithms](../../README.md) supply pattern-specific implementations. New case-study code is unexecuted.

## F — Two ordinary and boundary traces

[1,4,2],target3 checks(0,1)=5 then(0,2)=3, returns(0,2). [1,2,3],target6 checks3,4,5 and returns absent. Boundary: fewer than two elements have no pair; two MAX ints need widening before addition.

## G — Approaches and tradeoffs

Pseudocode: for i=0..n−1, for j=i+1..n−1, if (long)a[i]+a[j]==target return pair; otherwise absent after exhausting both loops. This baseline supplies a manual correctness oracle for examples without requiring execution here.

## H — Complexity / measurement

n(n−1)/2 candidate checks: Θ(n²) worst case, O(1) auxiliary space and O(1) output. A first-hit best case can be O(1), but worst-case remains quadratic.

## I — Recognition cues

Use this playbook when the current phase matches its title. Tie each decision to a concrete constraint, operation or failed assumption rather than a memorized slogan.

## J — Common mistakes

For distinct-index pair sum, enumerate0≤i<j<n and compare mathematical sums in long. Every valid unordered position pair occurs exactly once. Using i≤j would admit self-reuse; iterating only adjacent items would miss candidates.

Do not report manual reasoning as execution or reading an answer as independent mastery.

## K — Practice

Related LC1 and LC15; do the two-sum baseline before extending to triples. Metadata/access unverified; Not Started.

## L — Worked response

Pairs(0,1),(0,2),(1,2) sum5,3,6. The valid nonadjacent pair(0,2) proves adjacent-only scanning incomplete. A baseline’s enumeration proof is more useful than its brevity.

## M — Exercises

Exercise: show a candidate table for [1,4,2] target3 and explain why checking only adjacent pairs fails. [Separate answers](../SOLUTIONS.md#4-brute-force).

## N — Interview checks

Pseudocode: for i=0..n−1, for j=i+1..n−1, if (long)a[i]+a[j]==target return pair; otherwise absent after exhausting both loops. This baseline supplies a manual correctness oracle for examples without requiring execution here.

Explain the necessary assumptions and what would change if one were removed.

## O — Revision and references

All learner items remain Not Started. Review independently after1,3,7,14,30days. The case studies are original explanations. [Research/verification limits](../../REFERENCES.md) and [testing waiver](../../VALIDATION_REPORT.md) remain explicit.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../03-clarifying/README.md) · [Next lesson](../05-bottlenecks/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
