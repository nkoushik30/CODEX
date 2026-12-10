# Learning and interview problem-solving method

## A — A procedure you can reproduce

An interview problem is a contract and a reasoning task: clarify what counts as a valid answer, derive a correct baseline, identify waste, then justify an improvement. A learning session adds deliberate tracing, independent implementation, feedback and spaced reattempts. Reading a solution and recognizing it is weaker evidence than reproducing its state/invariant without notes.

Use this method for new problems, debugging and timed practice. Under a live incident or unfamiliar specification, time spent clarifying the contract can be more useful than rushing into a familiar pattern. Prerequisites are the analysis and Java lessons in this chapter.

## B — Reasoning invariant

Maintain a written statement of what the current approach guarantees. An optimization is valid only if it preserves the output contract, not merely a sample answer. A brute-force method is valuable because it explicitly enumerates legal candidates; a faster method needs a proof that discarded work cannot affect the answer. Learning progress similarly needs evidence: an independent explanation, code, tests and a later reattempt, not a checkbox set by the handbook.

## C — Workflow diagram

```mermaid
flowchart TD
  a["Clarify contract and constraints"] --> b["Work examples and baseline"]
  b --> c["Identify bottleneck"]
  c --> d["Choose candidate pattern"]
  d --> e["Prove invariant and termination"]
  e --> f["Implement and test boundaries"]
  f --> g["Explain complexity and tradeoffs"]
  g --> h["Record mistake and schedule review"]
```

If a counterexample breaks the invariant, return to the candidate pattern, not to cosmetic code edits.

## D — Steps

1. Restate input, output, duplicates, ordering, mutation, and invalid/empty behavior.
2. Read constraints; derive numeric ranges and feasible complexity classes.
3. Draw a normal example and a tricky boundary example.
4. Derive a direct exhaustive solution and complexity.
5. Identify repeated search/work and candidate structure.
6. State the invariant or DP state; prove the crucial update/choice.
7. Write readable Java with safe numeric types and explicit edge handling.
8. Trace exact code, test boundaries, and compare against a brute-force oracle on small inputs.
9. Explain cost and alternatives. Record the missed assumption and future review date.

## E — Executable worked methods

The concrete pair-sum implementations used below are [HashPatterns.twoSum](../../03-hashing/examples/HashPatterns.java) and [TwoPointerPatterns.hasPairSumSorted](../../04-two-pointers/examples/TwoPointerPatterns.java). The first returns original indices and expects an int target; the second returns existence on sorted input and permits a long target. These different return/input contracts must not be silently substituted for each other.

## F — Two worked reasoning traces

### Normal original-index pair task

Input `[3,2,4]`, target6; return two different original indices. Baseline checks every pair in O(n²). A one-pass hash map stores previously seen values and indices.

| i | value | Needed | Previously stored | Decision |
|---:|---:|---:|---|---|
| 0 | 3 | 3 | {} | Missing; store3→0 |
| 1 | 2 | 4 | {3→0} | Missing; store2→1 |
| 2 | 4 | 2 | {3→0,2→1} | Return[1,2] |

Invariant: before index i, stored indices are earlier than i, so a returned pair is distinct. Query before storing also handles `[3,3]` correctly.

### Contract change and edge case

Input `[3]`, target6 must return no pair; storing3 and then querying it would illegally reuse index0. If only existence is required and the input is already sorted, two pointers can avoid a hash map. But sorting `[3,2,4]` and returning sorted positions would violate the original-index contract. Preserve original indices or choose the hash approach.

## G — Multiple approaches without forced tiers

All-pairs is a correct simple baseline. Sorting then two pointers is O(n log n) if unsorted and changes index handling; it can be O(n) scan if already sorted. Hash lookup gives expected O(n) time and O(n) extra storage. Do not label one universally optimal without memory, mutation, ordering and worst-case assumptions. There is no obligation to invent an “improved” middle step if it adds no useful tradeoff.

## H — Analysis

Pair enumeration has n(n−1)/2 comparisons. Hashing visits each value once with expected constant table operations, while long-safe complement calculation avoids int wrap. Two pointers move each endpoint at most n times. Proof and complexity are separate: O(n) pointer movements do not establish that every discarded endpoint was safe without sortedness.

## I — Pattern recognition

A pair target suggests complement lookup; sorted pair targets suggest opposite pointers. Contiguous fixed-length ranges suggest windows, but negative numbers do not invalidate a fixed-size window. Variable windows need a monotonic validity argument. Repeated subproblems suggest DP only after defining a sufficient state. Use the [master guide](../../PATTERN_RECOGNITION_GUIDE.md) as a set of candidates, not a keyword oracle.

## J — Mistakes and learning traps

Do not infer requirements from one example, sort away required indices, assume one answer if none is guaranteed, or report complexity without key-operation costs. In practice, avoid reading complete solutions before an honest attempt; use separate hints and write the missing concept in the mistake journal. A test suite can expose counterexamples but does not replace a general proof.

## K — Practice

[1. Two Sum](https://leetcode.com/problems/two-sum/) is a candidate associated with this method; current official metadata is unverified, while the local original-index example is tested. Use [the problem index](../../PROBLEM_INDEX.md) for curated reported metadata and progression, and [the progress tracker](../../PROGRESS_TRACKER.md) for personal attempts.

## L — Worked interview explanation

“I need two distinct original indices. I can enumerate all pairs for a simple correct baseline. To avoid searching earlier values repeatedly, I keep a map. Before processing i it contains only earlier indices, so a found complement yields a valid distinct pair. I compute the complement in long and range-check it before int lookup. Each element is considered once; expected table work is O(n), extra space O(n). If the input were already sorted and indices were unnecessary, two pointers would be another option.”

This explanation connects assumptions, invariant, implementation and analysis. It is more useful than naming a pattern without describing why it applies.

## M — Exercises

1. Rewrite the contract for returning all distinct value pairs rather than one index pair; identify how duplicates and output size change the solution.
2. Conduct a 20-minute mock on the pair task: five minutes contract/baseline, ten minutes code/tests, five minutes proof/complexity. Then reattempt after 1, 3 and 7 days without reading the code first.

Separate guidance and example answers are in [SOLUTIONS.md](../SOLUTIONS.md). Do not pre-mark these learner activities complete.

## N — Interview questions

**When ask a clarification?** When plausible contracts would change the algorithm/output or invalid-input handling. **What if stuck?** Explain a correct baseline and the repeated work you are trying to remove. **What does a hint mean for progress?** Record “Solved with Help” honestly and schedule a reattempt. **Follow-up:** extend one pair to all pairs and reason about unavoidable output complexity.

## O — Revision

Use contract→baseline→bottleneck→invariant→code→tests→analysis→review. Five checks: state original indices, show a self-pair bug, justify complement lookup, explain sortedness for pointer moves, and describe the evidence needed to call a pattern mastered.

References: [Princeton Algorithms resources](https://algs4.cs.princeton.edu/) (reference target, current direct retrieval not verified); [research status](../../REFERENCES.md). The scenarios and explanation above are original, with no unsupported company-interview claims.

[Previous: fast I/O](../03-fast-io/README.md) · [Chapter home](../README.md) · [Main handbook](../../README.md) · [Next: arrays](../../01-arrays/README.md) · [Practice](../PROBLEMS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../03-fast-io/README.md) · [Next lesson](../../01-arrays/01-array-foundations/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
