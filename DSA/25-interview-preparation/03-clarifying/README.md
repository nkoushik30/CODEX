# Clarifying requirements with concrete examples

## A — Purpose and contract

Clarify ambiguity that changes correctness or interface semantics: duplicates, indices versus values, one versus all answers, absent result, mutation, ordering and overflow.

## B — Why this matters

Questions should resolve divergent implementations. For two-sum, “Can one position be reused?” distinguishes querying a prior map from looking up a map containing the current item. “Any pair or lexicographically first pair?” changes which witness must be retained and whether an early return is valid.

## C — Case diagram

```text
contract -> baseline -> bottleneck -> invariant -> implementation -> review
```

## D — Step-by-step method

Ask the smallest set of consequential questions, state reasonable assumptions when the interviewer delegates, and write one contract example. If a requirement changes midstream, identify which invariant/interface must change.

## E — Java case study

[InterviewCases.java](../examples/InterviewCases.java) contains complete two-sum and access-order LRU examples. [Canonical algorithms](../../README.md) supply pattern-specific implementations. New case-study code is unexecuted.

## F — Two ordinary and boundary traces

[3],target6 must be absent under distinct positions; [3,3],target6 returns(0,1). For LRU, capacity0 stores nothing and a missing get returns empty. Boundary:−1 can be a valid cached value, so a sentinel must not collide with data.

## G — Approaches and tradeoffs

Restate a precise contract: given int[] and long target, return any two distinct positions or empty, input unchanged. The provided implementation chooses the earliest right endpoint and first earlier complement; it does not promise the lexicographically smallest pair across all possible right endpoints.

## H — Complexity / measurement

Clarification takes minutes rather than a data-size complexity term, but prevents solving the wrong problem. Keep runtime analysis tied to the agreed output.

## I — Recognition cues

Use this playbook when the current phase matches its title. Tie each decision to a concrete constraint, operation or failed assumption rather than a memorized slogan.

## J — Common mistakes

Questions should resolve divergent implementations. For two-sum, “Can one position be reused?” distinguishes querying a prior map from looking up a map containing the current item. “Any pair or lexicographically first pair?” changes which witness must be retained and whether an early return is valid.

Do not report manual reasoning as execution or reading an answer as independent mastery.

## K — Practice

Use LC1 and LC146 as role-play prompts (25/50 minutes). Metadata/access unverified; Not Started.

## L — Worked response

Ask whether put(existing) updates recency, whether get refreshes recency, and how absence/zero capacity behave. Then specify integer values can include−1; OptionalInt distinguishes missing from data.

## M — Exercises

Exercise: write three meaningful questions for a cache with duplicate puts, missing keys and capacity0. [Separate answers](../SOLUTIONS.md#3-clarifying).

## N — Interview checks

Restate a precise contract: given int[] and long target, return any two distinct positions or empty, input unchanged. The provided implementation chooses the earliest right endpoint and first earlier complement; it does not promise the lexicographically smallest pair across all possible right endpoints.

Explain the necessary assumptions and what would change if one were removed.

## O — Revision and references

All learner items remain Not Started. Review independently after1,3,7,14,30days. The case studies are original explanations. [Research/verification limits](../../REFERENCES.md) and [testing waiver](../../VALIDATION_REPORT.md) remain explicit.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../02-constraints/README.md) · [Next lesson](../04-brute-force/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
