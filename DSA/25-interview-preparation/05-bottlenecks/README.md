# Identifying repeated work and bottlenecks

## A — Purpose and contract

Name the dominant operation, not merely the slowest-looking line. Count how often information is recomputed and ask what summary can reuse it safely.

## B — Why this matters

Two-sum repeatedly searches for target−a[j]. A prior-value dictionary replaces the repeated scan. For static range sums, summing the same overlapping prefixes repeatedly suggests a prefix array. For dynamic sums, a static prefix array trades query speed for expensive rebuilds.

## C — Case diagram

```text
contract -> baseline -> bottleneck -> invariant -> implementation -> review
```

## D — Step-by-step method

Use operation-count reasoning before micro-optimizing Java syntax. If the task needs all pair witnesses, store index lists and include output cost; a one-index map is only for one witness.

## E — Java case study

[InterviewCases.java](../examples/InterviewCases.java) contains complete two-sum and access-order LRU examples. [Canonical algorithms](../../README.md) supply pattern-specific implementations. New case-study code is unexecuted.

## F — Two ordinary and boundary traces

For n5 the pair baseline visits10 pairs; a map visits5 positions. For1000 static range queries on n1000, full scans can inspect about10^6 elements versus one1000-element prefix build and two lookups per query. Boundary: if output includes all matching pairs, Θ(n²) output can itself dominate and cannot be optimized away.

## G — Approaches and tradeoffs

Annotate loops with counts, derive total work, and isolate repeated work. Choose a summary with explicit invalidation rules. Recheck whether retaining only one representative loses required output multiplicity.

## H — Complexity / measurement

Expected O(n) map build/scan versus Θ(n²) baseline. Prefix preprocessing O(n), query O(1); online updates change the tradeoff.

## I — Recognition cues

Use this playbook when the current phase matches its title. Tie each decision to a concrete constraint, operation or failed assumption rather than a memorized slogan.

## J — Common mistakes

Two-sum repeatedly searches for target−a[j]. A prior-value dictionary replaces the repeated scan. For static range sums, summing the same overlapping prefixes repeatedly suggests a prefix array. For dynamic sums, a static prefix array trades query speed for expensive rebuilds.

Do not report manual reasoning as execution or reading an answer as independent mastery.

## K — Practice

Related LC1, LC303 and LC307;25/25/40 minutes. Metadata/access unverified; Not Started.

## L — Worked response

There are n(n−1)/2 requested pairs, so Ω(n²) output time is unavoidable. A hash map may reduce search overhead but cannot make explicit enumeration linear.

## M — Exercises

Exercise: identify the dominant cost for all-zero n-element input when asked for every zero-sum position pair. [Separate answers](../SOLUTIONS.md#5-bottlenecks).

## N — Interview checks

Annotate loops with counts, derive total work, and isolate repeated work. Choose a summary with explicit invalidation rules. Recheck whether retaining only one representative loses required output multiplicity.

Explain the necessary assumptions and what would change if one were removed.

## O — Revision and references

All learner items remain Not Started. Review independently after1,3,7,14,30days. The case studies are original explanations. [Research/verification limits](../../REFERENCES.md) and [testing waiver](../../VALIDATION_REPORT.md) remain explicit.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../04-brute-force/README.md) · [Next lesson](../06-optimization/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
