# Designing a data structure from operation contracts

## A — Purpose and contract

List operations, required guarantees, duplicates, absence and ownership before choosing containers. Use an integer LRU cache as the complete case study: get/put refresh recency, capacity is nonnegative, zero stores nothing.

## B — Why this matters

An access-order LinkedHashMap simultaneously maintains key lookup and least-to-most-recent iteration. Successful get and put update recency. If size exceeds capacity, remove the first key. Invariant: exactly the most recently used at-most-capacity keys remain, ordered by last successful access/update.

## C — Case diagram

```text
contract -> baseline -> bottleneck -> invariant -> implementation -> review
```

## D — Step-by-step method

An array/list scan has O(n) lookup or recency removal. HashMap+doubly linked list achieves expected O(1). The library access-order implementation is concise, while a manual one demonstrates pointer invariants and ownership.

## E — Java case study

[InterviewCases.java](../examples/InterviewCases.java) contains complete two-sum and access-order LRU examples. [Canonical algorithms](../../README.md) supply pattern-specific implementations. New case-study code is unexecuted.

## F — Two ordinary and boundary traces

Capacity2: put(1,10),put(2,20),get1 produces recency[2,1]; put(3,30) evicts2, leaving[1,3]. Second case put existing1 updates value/recency without increasing size. Boundary: capacity0 always misses; missing get does not change order; valid−1value remains distinguishable from absence.

## G — Approaches and tradeoffs

Specify the interface, choose key→value lookup plus recency order, implement access refresh, overwrite and eviction, then define a copied snapshot for observation. For a manual implementation, use HashMap plus doubly linked nodes and sentinel endpoints; see Chapter10.

## H — Complexity / measurement

Expected O(1) get/put under ordinary hash assumptions; O(capacity) live entries. Snapshot O(capacity) time/space. No concurrency or bounded-latency guarantee.

## I — Recognition cues

Use this playbook when the current phase matches its title. Tie each decision to a concrete constraint, operation or failed assumption rather than a memorized slogan.

## J — Common mistakes

An access-order LinkedHashMap simultaneously maintains key lookup and least-to-most-recent iteration. Successful get and put update recency. If size exceeds capacity, remove the first key. Invariant: exactly the most recently used at-most-capacity keys remain, ordered by last successful access/update.

Do not report manual reasoning as execution or reading an answer as independent mastery.

## K — Practice

LC146 LRU Cache, LC460 LFU Cache and LC155 Min Stack compare different eviction/summary requirements (40–75minutes). Metadata/access unverified; Not Started.

## L — Worked response

A plain map records no access order. Scanning timestamps costs O(capacity) per eviction; maintaining a linked recency order provides O(1) endpoint eviction and node movement.

## M — Exercises

Exercise: explain why HashMap alone cannot identify the least recently used key efficiently. [Separate answers](../SOLUTIONS.md#16-data-structure-design).

## N — Interview checks

Specify the interface, choose key→value lookup plus recency order, implement access refresh, overwrite and eviction, then define a copied snapshot for observation. For a manual implementation, use HashMap plus doubly linked nodes and sentinel endpoints; see Chapter10.

Explain the necessary assumptions and what would change if one were removed.

## O — Revision and references

All learner items remain Not Started. Review independently after1,3,7,14,30days. The case studies are original explanations. [Research/verification limits](../../REFERENCES.md) and [testing waiver](../../VALIDATION_REPORT.md) remain explicit.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../15-mixed-patterns/README.md) · [Next lesson](../17-debugging/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
