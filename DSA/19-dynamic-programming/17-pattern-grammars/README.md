# Full-string glob and restricted regular-expression matching

## A — Purpose and contract

wildcard implements full-string glob: ? matches one raw unit, * any sequence including empty/newline. Consecutive glob stars are valid. regex implements full-string matching with . for one unit and * for zero-or-more repetitions of its preceding atom. Leading/repeated regex stars reject. There are no escapes, groups or alternation operators; all other units are literal, including backslash. Dot matches newline in this explicit grammar. These APIs are not Java Pattern compatibility wrappers.

## B — State and correctness

Glob G[i][j] means source prefix i matches pattern prefix j. Literal/? consumes both prefixes diagonally. Star either consumes no source unit(G[i][j−1]) or one more unit while retaining that star(G[i−1][j]); OR combines existence. Empty source matches precisely all-star prefixes.

Regex R[i][j] uses a different star transition: zero repeats skips atom+star(R[i][j−2]); positive repeats requires current unit match that atom and R[i−1][j]. A nonstar atom consumes diagonally. Empty source can match repeated atom-star pairs. Validating grammar guarantees j−2 exists at every regex star.

## C — State diagram

```text
glob:  adceb / *a*b → *empty,a,*dce,b →true
regex: aab / c*a*b → c0times,a2times,b →true
glob ** accepts empty; regex ** is malformed
```

## D — Algorithm steps

Glob initializes its empty-prefix star chain and fills rolling boolean rows left-to-right. Regex first rejects malformed star positions, initializes zero-repeat empty matches, then fills rolling rows using skip-two or consume-one transitions. In both, return the full terminal state, not “any prefix matched.” Cell/work guard applies before allocation/search.

## E — Executable Java

[DpText.java](../examples/DpText.java), [DpTextChecks.java](../tests/DpTextChecks.java). All methods use raw UTF-16 units and require non-null strings. A product guard (n+1)(m+1)≤2,000,000 bounds the conceptual cell/work domain; exceeding it throws, never returns a partial answer. This is not a universal JVM resource guarantee. Test oracles enumerate glob-star consumed lengths and regex-atom repeat counts independently, rather than calling a language regex engine with incompatible Unicode/newline rules.

## F — Normal and boundary dry runs

Glob normal adceb/*a*b istrue; the middle star consumesdce. Boundary empty/** istrue, a/? istrue, empty/? isfalse. Emoji/? isfalse and emoji/?? true because there are two char units.

Regex normal aab/c*a*b istrue with zero c and two a. Boundary empty/a*b* istrue, a/empty false; malformed * or a** throws. Emoji/. isfalse and emoji/.. true. Newline/. istrue by this API's grammar; a literal backslash matches a backslash without escape processing.

## G — Approaches

Naive consumed-length/repeat enumeration is exponential in ambiguous patterns; DP shares prefix states. Greedy glob matching can use a remembered star under its own proof, but is a different implementation. Production regex engines support far more features and may have different worst cases; this restricted boolean matcher does not promise those features.

## H — Complexity

O(nm) boolean work and O(m) rolling storage for both; regex grammar validation O(m). Fresh rows cause O(nm) total allocated boolean slots despite O(m) live rows. Product guard bounds the conceptual state/work domain, not just stored memory. No recursive core frames, backtracking captures or returned match groups.

## I — Recognition

Read operator scope before recurrence: glob star stands alone and consumes arbitrary units; regex star modifies the previous atom. “Full string” versus “find any substring” changes initialization and acceptance conditions.

## J — Mistakes and failures

Do not reuse one isMatch recurrence for both grammars, treat regex * as any characters, accept malformed leading/repeated regex stars, add implicit substring matching, assume code-point lengths, or test against Java Pattern without aligning its flags/grammar semantics.

## K — Practice

LC44 Wildcard Matching and10 Regular Expression Matching, reported Hard;60 minutes each, Not Started. Official metadata/access unverified. Separate adapters embed the correct engine and local empty/star tests; no online acceptance claim.

## L — Worked reasoning

Pattern .* means “literal dot, then arbitrary suffix” in glob, but “zero-or-more arbitrary units” in this regex grammar. Thus text ab matches regex .* but not glob .*. Similar-looking punctuation can denote different languages, so matching examples alone are not enough without a grammar contract.

## M — Exercises

17. Derive each star transition, trace both normal patterns and explain malformed versus valid**. [Answers](../SOLUTIONS.md#17-patterns).

## N — Interview checks

Why regex skip2? Both atom and its quantifier disappear for zero repeats. Why glob skip1? Star is its own token. Does dot exclude newline here? No, explicitly included.

## O — Revision and references

Original recurrence proofs, raw-unit contracts and Java17 implementations. Shared [DP/reference notes](../../REFERENCES.md) and actual [retrieval receipts](../../research/source-checks.json) distinguish retrieved material from original derivations. Independent mask, interval, edit-tree, repeat-expansion and cut-mask oracles validate local behavior. No official LeetCode verification/online acceptance is claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [10. Regular Expression Matching](https://leetcode.com/problems/regular-expression-matching/) | Hard | Recursion, String, Dynamic Programming | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#10) | Not Started |
| [44. Wildcard Matching](https://leetcode.com/problems/wildcard-matching/) | Hard | Greedy, Recursion, String, Dynamic Programming | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#44) | Not Started |
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |

[Previous lesson](../16-edit-subsequence-counts/README.md) · [Next lesson](../18-palindrome-dp/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
