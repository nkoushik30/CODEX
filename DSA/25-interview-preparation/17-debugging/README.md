# Debugging with minimal counterexamples

## A — Purpose and contract

Classify the mismatch as contract, invariant, boundary, arithmetic, ownership or complexity. Minimize the failing example before changing multiple lines.

## B — Why this matters

Buggy pair pseudocode inserts current value before looking up its complement. Its map invariant becomes “indices≤j”, permitting self-reuse. The smallest counterexample is[3],target6. Fix lookup order, then reason through a valid duplicate pair to ensure the correction does not reject distinct equal values.

## C — Case diagram

```text
contract -> baseline -> bottleneck -> invariant -> implementation -> review
```

## D — Step-by-step method

Random edits hide causality. Shrinking to one or two items makes state transitions visible. Later learner execution can compare against a baseline, but no new tests are run for this generation task.

## E — Java case study

[InterviewCases.java](../examples/InterviewCases.java) contains complete two-sum and access-order LRU examples. [Canonical algorithms](../../README.md) supply pattern-specific implementations. New case-study code is unexecuted.

## F — Two ordinary and boundary traces

Bug case[3],6 falsely returns(0,0); fixed code returns absent. Regression reasoning[3,3],6 returns(0,1). Second bug: removing the first cache key before updating an existing key can evict unnecessarily; overwrite first and evict only if size exceeds capacity. Boundary: zero capacity cannot iterate an empty map’s first entry.

## G — Approaches and tradeoffs

Write expected behavior independently, trace the first divergent state, identify the violated invariant, change the smallest cause and manually compare a normal and boundary example. Do not fix a symptom with a special case if the general order is wrong.

## H — Complexity / measurement

Debugging a trace costs proportional to the traced operations; finding a minimal failing input systematically is separate work. Preserve original problem constraints while shrinking.

## I — Recognition cues

Use this playbook when the current phase matches its title. Tie each decision to a concrete constraint, operation or failed assumption rather than a memorized slogan.

## J — Common mistakes

Buggy pair pseudocode inserts current value before looking up its complement. Its map invariant becomes “indices≤j”, permitting self-reuse. The smallest counterexample is[3],target6. Fix lookup order, then reason through a valid duplicate pair to ensure the correction does not reject distinct equal values.

Do not report manual reasoning as execution or reading an answer as independent mastery.

## K — Practice

Original bug snippets above; related LC1 and LC146. Metadata/access unverified; Not Started.

## L — Worked response

The subtraction overflows toMIN, reversing the order. Integer.compare(a,b) compares without arithmetic overflow. A one-input special case is not a valid general repair.

## M — Exercises

Exercise: diagnose comparator(a,b)=a−b for a=MAX,b=−1 and propose a general correction. [Separate answers](../SOLUTIONS.md#17-debugging).

## N — Interview checks

Write expected behavior independently, trace the first divergent state, identify the violated invariant, change the smallest cause and manually compare a normal and boundary example. Do not fix a symptom with a special case if the general order is wrong.

Explain the necessary assumptions and what would change if one were removed.

## O — Revision and references

All learner items remain Not Started. Review independently after1,3,7,14,30days. The case studies are original explanations. [Research/verification limits](../../REFERENCES.md) and [testing waiver](../../VALIDATION_REPORT.md) remain explicit.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../16-data-structure-design/README.md) · [Next lesson](../18-collaboration/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
