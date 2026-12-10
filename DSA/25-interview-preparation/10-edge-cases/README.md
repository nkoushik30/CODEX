# Deriving edge cases from assumptions

## A — Purpose and contract

Generate boundary cases by negating one assumption at a time: size, sign, uniqueness, existence, range, topology, mutation and resource limits.

## B — Why this matters

An edge case is valuable when it exercises a distinct branch or proof boundary. Empty input checks initialization/absence, duplicates check multiplicity and insertion order, extremes check arithmetic width, and invalid topology checks whether a tree algorithm’s acyclic premise holds.

## C — Case diagram

```text
contract -> baseline -> bottleneck -> invariant -> implementation -> review
```

## D — Step-by-step method

An undirected tree routine is not required to solve arbitrary cyclic graphs unless its contract says so. Separate valid corner cases from unsupported-domain inputs and document both.

## E — Java case study

[InterviewCases.java](../examples/InterviewCases.java) contains complete two-sum and access-order LRU examples. [Canonical algorithms](../../README.md) supply pattern-specific implementations. New case-study code is unexecuted.

## F — Two ordinary and boundary traces

Two-sum [3],6 is absent; [3,3],6 is present. LRU capacity0 ignores put and every get misses; capacity1 evicts the older key when a different key arrives. Boundary: negative capacity rejects; target beyond any possible int-pair sum returns absent.

## G — Approaches and tradeoffs

Write an assumption table with a valid boundary and an invalid example for each premise. Decide whether invalid inputs reject or are outside the API contract. Derive expected results before following the implementation.

## H — Complexity / measurement

A small representative edge set improves reasoning efficiency, but exhaustive correctness still needs an invariant/proof. Numeric and topology checks can add O(n) preprocessing if explicitly implemented.

## I — Recognition cues

Use this playbook when the current phase matches its title. Tie each decision to a concrete constraint, operation or failed assumption rather than a memorized slogan.

## J — Common mistakes

An edge case is valuable when it exercises a distinct branch or proof boundary. Empty input checks initialization/absence, duplicates check multiplicity and insertion order, extremes check arithmetic width, and invalid topology checks whether a tree algorithm’s acyclic premise holds.

Do not report manual reasoning as execution or reading an answer as independent mastery.

## K — Practice

Related LC1, LC146, LC98 and LC200;25–50 minutes. Metadata/access unverified; Not Started.

## L — Worked response

Pair cases: empty, singleton self-pair candidate, duplicates yielding a valid pair, absent pair, negative values, extreme sum. Cache cases: zero capacity, overwrite existing key refreshing recency, and access changing the eventual eviction.

## M — Exercises

Exercise: list six nonredundant cases for two-sum and three for a capacity-bounded cache. [Separate answers](../SOLUTIONS.md#10-edge-cases).

## N — Interview checks

Write an assumption table with a valid boundary and an invalid example for each premise. Decide whether invalid inputs reject or are outside the API contract. Derive expected results before following the implementation.

Explain the necessary assumptions and what would change if one were removed.

## O — Revision and references

All learner items remain Not Started. Review independently after1,3,7,14,30days. The case studies are original explanations. [Research/verification limits](../../REFERENCES.md) and [testing waiver](../../VALIDATION_REPORT.md) remain explicit.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../09-without-ide/README.md) · [Next lesson](../11-complexity/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
