# Explaining an approach with precise checkpoints

## A — Purpose and contract

Explain the model, baseline, bottleneck, invariant, implementation and complexity in that order. Narration should let an interviewer check reasoning without hearing every keystroke.

## B — Why this matters

A claim such as “hashing makes it faster” lacks a correctness link. Explain what the map contains before each step and why an early return uses two distinct indices. State uncertainty as a hypothesis and resolve it with a counterexample or proof.

## C — Case diagram

```text
contract -> baseline -> bottleneck -> invariant -> implementation -> review
```

## D — Step-by-step method

A concise invariant-based explanation beats reading code aloud. If interrupted with a changed output requirement, restate what must change rather than defending the previous algorithm blindly.

## E — Java case study

[InterviewCases.java](../examples/InterviewCases.java) contains complete two-sum and access-order LRU examples. [Canonical algorithms](../../README.md) supply pattern-specific implementations. New case-study code is unexecuted.

## F — Two ordinary and boundary traces

Normal explanation for [3,3],6: “I check earlier values first; at the second3, the first3 supplies a distinct index.” Second case [3],6: “The map is empty during lookup, so no self-pair.” Boundary absent results are part of the contract, not an afterthought.

## G — Approaches and tradeoffs

Give a60-second opening, then ask for approach feedback before coding if interview format permits. While implementing, announce transitions: lookup, witness, invariant extension. Finish with normal/boundary walkthrough and complexity.

## H — Complexity / measurement

Explain expected O(n) time and O(n) auxiliary space in one sentence, then note any output/stack costs separately.

## I — Recognition cues

Use this playbook when the current phase matches its title. Tie each decision to a concrete constraint, operation or failed assumption rather than a memorized slogan.

## J — Common mistakes

A claim such as “hashing makes it faster” lacks a correctness link. Explain what the map contains before each step and why an early return uses two distinct indices. State uncertainty as a hypothesis and resolve it with a counterexample or proof.

Do not report manual reasoning as execution or reading an answer as independent mastery.

## K — Practice

Role-play LC1 and LC146, with a partner interrupting once to change a contract. Metadata/access unverified; Not Started.

## L — Worked response

Cover complete baseline pair enumeration, repeated complement search, prior-map invariant, lookup-before-insert, exhaustion argument and expected complexity. A diagram of map contents at the second3 demonstrates distinctness.

## M — Exercises

Exercise: give a90-second explanation of prior-map two-sum, including a proof and no-solution behavior. [Separate answers](../SOLUTIONS.md#7-explaining).

## N — Interview checks

Give a60-second opening, then ask for approach feedback before coding if interview format permits. While implementing, announce transitions: lookup, witness, invariant extension. Finish with normal/boundary walkthrough and complexity.

Explain the necessary assumptions and what would change if one were removed.

## O — Revision and references

All learner items remain Not Started. Review independently after1,3,7,14,30days. The case studies are original explanations. [Research/verification limits](../../REFERENCES.md) and [testing waiver](../../VALIDATION_REPORT.md) remain explicit.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../06-optimization/README.md) · [Next lesson](../08-clean-java/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
