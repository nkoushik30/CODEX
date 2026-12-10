# Communicating time, auxiliary, output and stack costs

## A — Purpose and contract

Give bounds for the actual implementation and data model. Distinguish expected, amortized and worst-case costs; separate auxiliary storage, output storage and recursive depth.

## B — Why this matters

A nested loop may be linear when pointers only move forward, or quadratic when each inner loop restarts. A deque pop loop is charged to prior pushes. Enumerating subsets is exponential even when recursion depth is only n. Arbitrary-precision operations are not constant-cost at unbounded widths.

## C — Case diagram

```text
contract -> baseline -> bottleneck -> invariant -> implementation -> review
```

## D — Step-by-step method

A sorting two-sum alternative uses O(n log n) time; retaining original indices needs indexed copies. A TreeMap offers logarithmic operations with a different guarantee than expected HashMap access.

## E — Java case study

[InterviewCases.java](../examples/InterviewCases.java) contains complete two-sum and access-order LRU examples. [Canonical algorithms](../../README.md) supply pattern-specific implementations. New case-study code is unexecuted.

## F — Two ordinary and boundary traces

Two-sum has expected O(n) time/O(n) auxiliary space and O(1) witness. Listing indexed subsets needs Θ(n2^n) copied output in the worst case and O(n) path/stack besides output. Boundary: a first-hit pair can return early, but worst-case remains a full scan.

## G — Approaches and tradeoffs

Count state transitions and maximum live storage. State initialization/preprocessing/query/update separately. Mention mutation or copied inputs when they affect memory. Do not hide returned witness lists or boxed collection overhead.

## H — Complexity / measurement

Expected averages over randomness/distribution; amortized averages over an operation sequence; worst case bounds every legal input/operation. These quantifiers are different.

## I — Recognition cues

Use this playbook when the current phase matches its title. Tie each decision to a concrete constraint, operation or failed assumption rather than a memorized slogan.

## J — Common mistakes

A nested loop may be linear when pointers only move forward, or quadratic when each inner loop restarts. A deque pop loop is charged to prior pushes. Enumerating subsets is exponential even when recursion depth is only n. Arbitrary-precision operations are not constant-cost at unbounded widths.

Do not report manual reasoning as execution or reading an answer as independent mastery.

## K — Practice

Related LC1, LC78, LC239 and LC208 for contrasting space/cost models. Metadata/access unverified; Not Started.

## L — Worked response

There are2^n leaves, each emitting up to n copied elements. The current path/stack is O(n), but output/work is Θ(n2^n). Stack depth measures simultaneous frames, not total recursive calls.

## M — Exercises

Exercise: explain why O(n) recursion depth does not imply O(n) subset enumeration runtime. [Separate answers](../SOLUTIONS.md#11-complexity).

## N — Interview checks

Count state transitions and maximum live storage. State initialization/preprocessing/query/update separately. Mention mutation or copied inputs when they affect memory. Do not hide returned witness lists or boxed collection overhead.

Explain the necessary assumptions and what would change if one were removed.

## O — Revision and references

All learner items remain Not Started. Review independently after1,3,7,14,30days. The case studies are original explanations. [Research/verification limits](../../REFERENCES.md) and [testing waiver](../../VALIDATION_REPORT.md) remain explicit.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../10-edge-cases/README.md) · [Next lesson](../12-online-assessment/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
