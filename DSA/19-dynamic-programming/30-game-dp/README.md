# Game-state DP: score difference and winning moves

## A — Purpose and contract

endpointGame has two optimal alternating players take either array endpoint until all signed long entries are taken. It returns exact first-minus-second score and an immutable move-index sequence. subtractionGame is normal play: remove a positive allowed quantity; a player with no legal move loses. It returns winning/losing and one winning first move if present. These are different payoff models.

## B — State and correctness

For endpoints, D(i,j) is current-player minus opponent advantage from the remaining interval. Taking left yields value[i]−D(i+1,j); right yields value[j]−D(i,j−1). The minus sign swaps player roles. Every legal move is one of these, so maximizing proves minimax by interval induction. Empty advantage0; singleton its signed value.

For subtraction, Win(s)=exists legal m with NOT Win(s−m). No legal move is losing, including s0. Positive removals give an acyclic dependency order. Winning means a move to a losing child, not merely having some move available.

## C — State diagram

```text
endpoint[1,5,2]: first ends with3,second5 →difference−2
subtraction moves[1,3]: W0F,W1T,W2F,W3T,W4F,W5T
```

## D — Algorithm steps

Fill endpoint intervals from short to long with exact arithmetic, then repeatedly choose a maximizing endpoint for whichever player owns that turn. Fill subtraction states upward, deduplicate/sort positive moves, remember the first move reaching a losing state. Domain guards prevent excessive tables.

## E — Executable Java

[DpAdvanced.java](../examples/DpAdvanced.java) contains complete standalone Java17 methods/mains, generated without execution testing as requested.

## F — Normal and boundary dry runs

Endpoint normal[1,5,2] yields−2; tie-left reconstruction gives indices0,1,2 and actual scores3/5. Boundary empty0, singleton−5 forces−5; [MIN,MAX] has optimal differenceMAX−MIN=18446744073709551615, requiring BigInteger. Subtraction normal4with[1,3] loses because both children win. Boundary0 loses; empty allowed set loses at any size; zero removal rejects.

## G — Approaches

Full minimax/action trees are exponential baselines. Difference DP avoids separately storing both accumulated totals in a zero-sum endpoint game. A general-sum/multiplayer game cannot assume the same sign-flip recurrence. Sprague–Grundy values are a further impartial-game tool, not necessary for this one-position win query.

## H — Complexity

Endpoint O(n²) exact operations/O(n²) values plus O(n) moves; score magnitude needs O(64+log n) bits. Subtraction O(stones·distinctMoves) primitive work/O(stones) states; cap1million. Core algorithms are iterative; resource guards are explicit, not execution evidence.

## I — Recognition

When players alternate optimally, define whose perspective a state uses. Zero-sum differences often turn an opponent optimum into subtraction. Boolean win/lose asks whether ANY move forces a losing child, so existential and adversarial quantifiers matter.

## J — Mistakes and failures

Do not maximize both players’ scores from the first player’s perspective, permit skipping negative mandatory picks, mark every positive pile winning, treat no move as a win under normal play, or allow zero/negative removals that break acyclicity.

## K — Practice

Local endpoint and subtraction games; related LC486 Predict the Winner uses a nonnegative practice subset and tie-win convention. Metadata/access unverified. A score difference≥0 would implement that convention, while this core preserves the exact signed value.

## L — Worked reasoning

At[1,5,2], left gives1−(5−2)=−2 and right gives2−(5−1)=−2. The second player chooses5 regardless. At pile4, moves1/3 lead piles3/1, both winning for the next player, so no winning move exists.

## M — Exercises

30. Derive sign perspective, replay moves and contrast normal versus misère terminal rules. [Answers](../SOLUTIONS.md#30-games).

## N — Interview checks

Why subtract the child? The child advantage belongs to the opponent. Is a tie a win? It depends on the public game convention; exact difference leaves that choice explicit.

## O — Revision and references

Original derivations and manually worked traces. Further execution/testing was explicitly skipped at the user’s request on2026-12-10. Historical checks of reused examples remain historical, not a claim about newly generated code. See [validation policy](../../VALIDATION_REPORT.md), [actual research receipts](../../research/source-checks.json) and [references](../../REFERENCES.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [486. Predict the Winner](https://leetcode.com/problems/predict-the-winner/) | Medium | Recursion, Minimax, Array, Math, Dynamic Programming, Game Theory, Zero-Sum Game | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#486) | Not Started |
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |
| [70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Memoization, Math, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#70) | Not Started |

[Previous lesson](../29-probability-dp/README.md) · [Next lesson](../31-dp-optimization/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
