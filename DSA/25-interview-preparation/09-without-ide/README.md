# Manual validation without an IDE

## A — Purpose and contract

This lesson teaches learners how to inspect code by hand. No compilation, tests or new execution are performed in this handbook-generation task, per the user’s instruction.

## B — Why this matters

A manual walkthrough should check invariant transitions and language/interface hazards separately. It can reveal bugs but does not replace a compiler or establish a test pass. Maintain an explicit table of line/iteration, state before, operation and state after.

## C — Case diagram

```text
contract -> baseline -> bottleneck -> invariant -> implementation -> review
```

## D — Step-by-step method

Random example guessing often misses the invariant-breaking case. A minimal adversarial example such as one item catches self-reuse immediately. Real execution can be a later learner activity, explicitly separate from this generation scope.

## E — Java case study

[InterviewCases.java](../examples/InterviewCases.java) contains complete two-sum and access-order LRU examples. [Canonical algorithms](../../README.md) supply pattern-specific implementations. New case-study code is unexecuted.

## F — Two ordinary and boundary traces

For [3,3],6, table rows are j0:map{}→no hit→{3:0}; j1:lookup3→0→return(0,1). For [3],6, one miss followed by insertion ends absent. Boundary: empty input skips loop; MAX+MAX is widened before comparison.

## G — Approaches and tradeoffs

Check signature/return paths/imports; choose one ordinary case, one boundary, one duplicate and one numeric extreme. Trace mutable containers and indices exactly. Derive expected answers independently from the contract. Record “manually reasoned” rather than “tested”.

## H — Complexity / measurement

Manual tracing of k iterations costs O(k) attention; it is evidence about those chosen states, not a proof that every input works. Use a correctness argument for all inputs.

## I — Recognition cues

Use this playbook when the current phase matches its title. Tie each decision to a concrete constraint, operation or failed assumption rather than a memorized slogan.

## J — Common mistakes

A manual walkthrough should check invariant transitions and language/interface hazards separately. It can reveal bugs but does not replace a compiler or establish a test pass. Maintain an explicit table of line/iteration, state before, operation and state after.

Do not report manual reasoning as execution or reading an answer as independent mastery.

## K — Practice

Original dry-run worksheet; optionally LC1 and LC146 after reading their official contract. Metadata/access unverified; Not Started.

## L — Worked response

Capacity2: put1,put2 gives recency[1,2]; get1 gives[2,1]; put3 evicts2 and gives[1,3]. This is a manual derivation, not a runtime log.

## M — Exercises

Exercise: trace a put/get/evict cache sequence and label the result as manual reasoning. [Separate answers](../SOLUTIONS.md#9-without-ide).

## N — Interview checks

Check signature/return paths/imports; choose one ordinary case, one boundary, one duplicate and one numeric extreme. Trace mutable containers and indices exactly. Derive expected answers independently from the contract. Record “manually reasoned” rather than “tested”.

Explain the necessary assumptions and what would change if one were removed.

## O — Revision and references

All learner items remain Not Started. Review independently after1,3,7,14,30days. The case studies are original explanations. [Research/verification limits](../../REFERENCES.md) and [testing waiver](../../VALIDATION_REPORT.md) remain explicit.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../08-clean-java/README.md) · [Next lesson](../10-edge-cases/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
