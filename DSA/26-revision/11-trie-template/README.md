# Trie template and word/prefix distinction

## A — Purpose and contract

Retrieve the concept, its domain and proof before relying on a condensed template. Trie template and word/prefix distinction is a reference for applying already taught methods, with full canonical lessons linked from the chapter.

## B — Key invariant / reasoning

The supplied compact template uses lowercase ASCII and insert-only multiplicities. Each node’s passing count equals the number of inserted word occurrences sharing its path prefix; terminal counts occurrences ending exactly there. Validate the entire string before mutating so a bad later character does not leave partial counts. Canonical Chapter20 implementations add deletion and other alphabets.

## C — Visual reference

| Operation | State change / query |
|---|---|
| Insert word | Increment root and traversed passing counts; terminal++at end |
| Count word | Walk all letters; return terminal count |
| Count prefix | Walk prefix; return passing count |
| Empty prefix | Root passing, total inserted multiplicity |
| Empty word | Root terminal, distinct from root passing |
| Delete extension | First prove a full word exists; decrement path counts |

## D — How to apply

State the contract, select a row/template, prove its hypothesis for the new input, manually trace the ordinary and boundary examples, then adapt the interface.

## E — Complete Java reference

[Complete Java source](../examples/RevisionTemplates.java). New templates are unexecuted; source comments state domains and ownership. [Full handbook](../../README.md) contains pattern-specific implementations.

## F — Two normal and boundary examples

Insert a and ab: count(a)=1,prefixCount(a)=2,count(ab)=1. Insert a again: count(a)=2,prefixCount(a)=3. Boundary: empty prefix counts all words; inserting empty changes root terminal but adds no edge. Missing prefix returns0. Uppercase or punctuation rejects before mutation.

## G — Approach comparison

Compare the straightforward scan/enumeration baseline with the chosen indexed or summarized approach. The table and invariant above identify the condition that permits the improvement.

## H — Complexity

Use the exact bounds in the linked canonical lesson and [complexity table](../03-complexity-tables/README.md). Separate preprocessing, per-operation, auxiliary/output/stack and arbitrary-precision costs.

## I — Recognition

Use this reference when its operation/constraint matches the current task. Verify assumptions rather than matching only a title.

## J — Failure modes

The supplied compact template uses lowercase ASCII and insert-only multiplicities. Each node’s passing count equals the number of inserted word occurrences sharing its path prefix; terminal counts occurrences ending exactly there. Validate the entire string before mutating so a bad later character does not leave partial counts. Canonical Chapter20 implementations add deletion and other alphabets.

Manual derivations are not execution results. Do not assume an unsupported input domain.

## K — Practice

Use the relevant chapter practice list and the [400-problem index](../../PROBLEM_INDEX.md). All learner statuses remain Not Started; official metadata/access unverified unless a dated official receipt says otherwise.

## L — Worked response

Results are2,3,0. Prefix count measures all word occurrences below/at the node; terminal count measures exact endings. Each operation is O(word length), nodes require O(total inserted distinct prefixes×alphabet slots)storage. Root count cap prevents int overflow.

## M — Exercises

Exercise: distinguish count(a),prefixCount(a) and count(empty) after a,ab,a. [Separate answer](../SOLUTIONS.md#11-trie-template).

## N — Interview checks

Explain the invariant in one sentence, give a counterexample when a premise is removed, and state time, auxiliary/output and stack costs.

## O — Revision and references

Review after1,3,7,14,30days. These summaries accompany the full lessons, not replace their proofs. [Validation policy](../../VALIDATION_REPORT.md) records the testing waiver.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../10-backtracking/README.md) · [Next lesson](../12-last-minute/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
