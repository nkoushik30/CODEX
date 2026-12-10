# Selecting exact string matching algorithms

## A — Purpose and contract

Compare KMP, Z matching, verified rolling hash and Aho–Corasick. Canonical string search uses UTF-16 indices; Chapter20 Aho uses its declared lowercase alphabet and output budgets. [KMP source](../../02-strings/examples/StringAlgorithms.java) and [Aho source](../../20-tries/examples/AhoCorasick.java) remain canonical.

## B — Invariant and correctness

KMP retains the longest matched prefix and follows prefix-function borders after mismatch, avoiding rescanning text. Z stores match lengths to a prefix and reuses a known matching interval. Rolling hash equality is only a candidate certificate; character verification makes results exact despite collisions. Aho failure links represent the longest proper suffix that remains a pattern prefix, allowing one text scan with output links.

## C — State diagram

```text
matched prefix -> border/failure suffix -> continue scan
```

## D — Algorithm steps

Choose one pattern versus many, alphabet/index semantics, overlap policy and empty-pattern contract. Build prefix/Z/failure state. Scan text while maintaining the stated suffix-prefix invariant. For Rabin–Karp, verify candidate characters instead of declaring hash equality exact.

## E — Java implementation

[Complete Java implementation](../../02-strings/examples/StringSearch.java). New sources are generated without compilation/execution; canonical sources retain their historical status. Read declared dependencies and domains before adapting interfaces.

## F — Two normal and boundary traces

Normal text ababa, pattern aba has overlapping matches0 and2. KMP falls back to border a after the first match and continues. Text aaaa, pattern aa has matches0,1,2. Boundary: an absent pattern returns no matches; a pattern longer than text cannot match. Empty-pattern behavior follows each canonical method’s documented API and must be adapted explicitly before comparing methods.

## G — Baseline and optimized approaches

Naive matching can take O(nm). KMP/Z avoid repeated character comparisons for one pattern. Verified rolling hash can still degrade to O(nm) with many collisions/matches. Aho amortizes preprocessing across many patterns and must include output size.

## H — Complexity

KMP/Z O(n+m) time and O(m) or O(n+m) storage depending on construction. Aho O(total pattern length+text length+outputs) under fixed-alphabet transitions; map alphabets add lookup factors. Verified Rabin–Karp has no blanket worst-case linear guarantee.

## I — Recognition

One exact pattern suggests KMP/Z; many dictionary patterns suggest Aho; substring fingerprints need an explicit collision policy.

## J — Mistakes and failures

Do not reset KMP state to zero after every match if overlaps matter. A separator used in concatenated Z search must not collide with input or must be encoded outside its alphabet. Hash collisions require verification or an honest probabilistic claim.

## K — Practice

LC28, LC459, LC139 and LC212 relate to matching/borders/dictionaries, with distinct output requirements (25–65 minutes). Metadata/access unverified; Not Started.

## L — Worked reasoning

KMP retains the longest matched prefix and follows prefix-function borders after mismatch, avoiding rescanning text. Z stores match lengths to a prefix and reuses a known matching interval. Rolling hash equality is only a candidate certificate; character verification makes results exact despite collisions. Aho failure links represent the longest proper suffix that remains a pattern prefix, allowing one text scan with output links.

Normal text ababa, pattern aba has overlapping matches0 and2. KMP falls back to border a after the first match and continues. Text aaaa, pattern aa has matches0,1,2. 

## M — Exercises

7. Work both ordinary examples, then a boundary variant. State the numeric/domain hypotheses and compare the baseline. Use [separate exercises](../EXERCISES.md) before [answers](../SOLUTIONS.md#7-string-matching).

## N — Interview checks

Why do border jumps preserve possible matches? A viable overlap must be both a suffix of already matched text and a prefix of the pattern. Why is output cost unavoidable? Returning z matches takes at least Ω(z).

## O — Revision and references

Review on days 1,3,7,14,30. Original derivation/manual traces. Metadata/access remain unverified. No new execution checks were run. [Validation policy](../../VALIDATION_REPORT.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../06-randomized-sampling/README.md) · [Next lesson](../08-advanced-graphs/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
