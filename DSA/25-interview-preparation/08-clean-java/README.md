# Writing clean Java under time pressure

## A — Purpose and contract

Choose clear names, small helpers and explicit edge semantics. Use Java17 collections correctly: ArrayDeque for queues/stacks, safe comparison methods, and appropriate primitive widths.

## B — Why this matters

Readability serves the invariant. Naming the scan index right and the stored index left exposes order; Optional<Pair> exposes absence. A long subtraction must occur before narrowing. A cache snapshot must copy before wrapping to avoid leaking live mutable state.

## C — Case diagram

```text
contract -> baseline -> bottleneck -> invariant -> implementation -> review
```

## D — Step-by-step method

Concise code is not automatically clear code. Streams may hide allocation/boxing; explicit loops often expose indices and mutation better. Avoid mixing input parsing, algorithm and presentation in one helper.

## E — Java case study

[InterviewCases.java](../examples/InterviewCases.java) contains complete two-sum and access-order LRU examples. [Canonical algorithms](../../README.md) supply pattern-specific implementations. New case-study code is unexecuted.

## F — Two ordinary and boundary traces

Two MAX ints can sum4294967294; long target and long keys preserve that result. LRU get of stored−1 returns a present OptionalInt, while missing returns empty. Boundary: comparator(MAX,−1) must not overflow; empty ArrayDeque cannot contain null sentinel nodes.

## G — Approaches and tradeoffs

Write the signature and contract first. Implement the core invariant without premature abstraction. Validate only what the agreed interface requires. Use Integer.compare/Long.compare rather than subtraction comparators. Keep collection views and ownership explicit.

## H — Complexity / measurement

Boxing increases memory constants; Map<Long,Integer> stores objects beyond the logical O(n) count. Returning a copied snapshot costs O(n) even when get/put are expected O(1).

## I — Recognition cues

Use this playbook when the current phase matches its title. Tie each decision to a concrete constraint, operation or failed assumption rather than a memorized slogan.

## J — Common mistakes

Readability serves the invariant. Naming the scan index right and the stored index left exposes order; Optional<Pair> exposes absence. A long subtraction must occur before narrowing. A cache snapshot must copy before wrapping to avoid leaking live mutable state.

Do not report manual reasoning as execution or reading an answer as independent mastery.

## K — Practice

Use original two-sum and LRU sources as code-review exercises. Related LC1/146; metadata/access unverified; Not Started.

## L — Worked response

Use Integer.compare(a,b). For a cache admitting−1values, use OptionalInt or an explicit found flag rather than a colliding sentinel. Snapshot with new LinkedHashMap<>(live) before making it unmodifiable.

## M — Exercises

Exercise: replace a subtraction comparator and a−1missing sentinel with safe Java alternatives. [Separate answers](../SOLUTIONS.md#8-clean-java).

## N — Interview checks

Write the signature and contract first. Implement the core invariant without premature abstraction. Validate only what the agreed interface requires. Use Integer.compare/Long.compare rather than subtraction comparators. Keep collection views and ownership explicit.

Explain the necessary assumptions and what would change if one were removed.

## O — Revision and references

All learner items remain Not Started. Review independently after1,3,7,14,30days. The case studies are original explanations. [Research/verification limits](../../REFERENCES.md) and [testing waiver](../../VALIDATION_REPORT.md) remain explicit.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../07-explaining/README.md) · [Next lesson](../09-without-ide/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
