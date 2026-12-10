# Optimizing while preserving a proof

## A — Purpose and contract

An optimization replaces work with a maintained summary. Show that the summary retains every fact needed by future decisions and that updates preserve its meaning.

## B — Why this matters

Before scanning position j in two-sum, the map contains the first index of every distinct value in[0,j). Lookup finds a valid earlier partner; absence proves no valid pair ending at j exists. Inserting afterward extends the invariant. Exhausting j proves absence globally.

## C — Case diagram

```text
contract -> baseline -> bottleneck -> invariant -> implementation -> review
```

## D — Step-by-step method

Sorting plus two pointers takes O(n log n), uses indexed copies when original indices matter and offers different memory/worst-case guarantees. Do not sort destructively if input preservation is required.

## E — Java case study

[InterviewCases.java](../examples/InterviewCases.java) contains complete two-sum and access-order LRU examples. [Canonical algorithms](../../README.md) supply pattern-specific implementations. New case-study code is unexecuted.

## F — Two ordinary and boundary traces

[3,3],target6: at j0 map empty; insert3→0. At j1 lookup3 returns0. [1,2,4],target8 finds no earlier4 when j2 is processed, so absent. Boundary: [4] target8 stays absent; extreme int-pair target is represented in long.

## G — Approaches and tradeoffs

Write the baseline, identify complement lookup, define the prior-map invariant, implement lookup-before-insert, then trace duplicates and no-solution cases. State whether hashing’s expected bounds are acceptable.

## H — Complexity / measurement

Expected O(n) time/O(n) map entries; a generic hash-map expectation is not a worst-case constant lookup theorem. Sorting alternative O(n log n).

## I — Recognition cues

Use this playbook when the current phase matches its title. Tie each decision to a concrete constraint, operation or failed assumption rather than a memorized slogan.

## J — Common mistakes

Before scanning position j in two-sum, the map contains the first index of every distinct value in[0,j). Lookup finds a valid earlier partner; absence proves no valid pair ending at j exists. Inserting afterward extends the invariant. Exhausting j proves absence globally.

Do not report manual reasoning as execution or reading an answer as independent mastery.

## K — Practice

Related LC1, LC167 and LC15;25/30/45 minutes. Metadata/access unverified; Not Started.

## L — Worked response

On [3] target6, insertion creates3→0 and the same iteration retrieves0, reusing its own position. Querying before insertion makes every stored index strictly earlier.

## M — Exercises

Exercise: prove why inserting before lookup permits an invalid self-pair. [Separate answers](../SOLUTIONS.md#6-optimization).

## N — Interview checks

Write the baseline, identify complement lookup, define the prior-map invariant, implement lookup-before-insert, then trace duplicates and no-solution cases. State whether hashing’s expected bounds are acceptable.

Explain the necessary assumptions and what would change if one were removed.

## O — Revision and references

All learner items remain Not Started. Review independently after1,3,7,14,30days. The case studies are original explanations. [Research/verification limits](../../REFERENCES.md) and [testing waiver](../../VALIDATION_REPORT.md) remain explicit.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../05-bottlenecks/README.md) · [Next lesson](../07-explaining/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
