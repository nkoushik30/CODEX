# Unmatched openings and saved minima: two stack invariants

## A — Purpose and contract

Balanced accepts only (),[],{} and reports whether nesting is valid; other characters reject. Empty text is balanced. MinStack supports push/pop/top/minimum for all int values. Empty query/removal throws NoSuchElementException; each saved frame stores both its value and the minimum of the live prefix ending at that frame.

## B — Invariant and correctness

After a delimiter prefix, the stack contains exactly its still-unmatched openings in nesting order. A close must match the newest opening; any mismatch cannot be repaired by later input. End acceptance requires no openings left. For MinStack, frame.minimum=min(frame.value,minimum below), or value at the bottom. Push establishes the equation; pop reveals the previously stored minimum, so duplicate minima and rollback are correct without a search.

## C — Model

```text
text: { [ ( ) ] }     opens bottom -> top: { [ (
close ) removes (    close ] removes [    close } removes {

MinStack bottom -> top: (3,min3), (1,min1), (1,min1)
pop last1 still reveals min1; pop next1 reveals min3
```

## D — Steps

For an opening, push. For a closing, check nonempty then compare its expected matching type with pop. Reject immediately on mismatch; otherwise continue and finally test empty. MinStack push reads the old minimum if present and stores min(old,value) in a new record; pop/top/minimum check empty. Avoid arithmetic encoding tricks when preserving the full int domain.

## E — Complete Java

[StackStructures.java](../examples/StackStructures.java): balanced and MinStack. [StackChecks.java](../tests/StackChecks.java) exhaustively compares delimiter strings through length6 with independent repeated adjacent-pair deletion. Minimum queries are compared with rescanning an ArrayList model; repeated values and numeric extremes are included. Conventional [20](../leetcode-solutions/20/Solution.java) and [155](../leetcode-solutions/155/MinStack.java) are isolated adapters.

## F — Normal and boundary dry runs

Balanced normal `{[()]}`: {→[{], [→[{,[], (→[{,[,(], )→[{,[], ]→[{], }→[]; accept. Tricky `([)]`: stack[(,[] before `)`, newest `[` is wrong, reject even though total counts of each type balance. Empty accepts; leading `]` rejects before pop.

Minimum normal push3,push1,push2 gives minima3,1,1; pop2 leaves min1; pop1 leaves min3. Duplicate boundary push3,push1,push1,pop leaves min1 rather than3. PushMAX,pushMIN,pushMIN,pop still has minMIN; no subtraction can overflow because comparisons, not difference encoding, are used.

## G — Approaches

Counting openings/closings handles one delimiter type but loses type/nesting information for multiple types. Repeated pair deletion is a simple independent oracle with O(n²) worst-case copying. For minima, rescanning on each query is O(n); two stacks can save minima only when value≤current minimum, including equal values. Storing one minimum per frame uses a straightforward O(n) representation and avoids synchronized-stack bookkeeping.

## H — Complexity

Balanced O(n) time/O(n) worst-case unmatched storage; each symbol pushes or pops once. MinStack operations amortized O(1) because backing ArrayDeque can grow; O(n) live records/storage. minimum itself is worst-case O(1) field access. The answer contains no output proportional to n; temporary bracket storage is auxiliary. The test oracle's slower scan/deletion bounds are deliberately different.

## I — Recognition

“Most recent unmatched opening” suggests a stack. “Minimum of all current entries after arbitrary pops” suggests saving an aggregate with each state. The same aggregate technique can store maxima or a composable summary when each push can derive the new summary in constant time.

## J — Common mistakes

Equal counts do not imply nesting. Never peek/pop empty, silently skip invalid characters under this API, discard duplicate minima from a two-stack design, or compute min with subtraction. MinStack is not a priority queue: pop removes the newest value, not the smallest value.

## K — Practice

Must Do20 (reported Easy,20min) and155 (reported Medium,35min). [Problem table](../PROBLEMS.md) and separate [worked answers](../SOLUTIONS.md) include local implementation links. Official metadata/access unverified; Not Started.

## L — Worked task

For155 operations push−2,push0,push−3,min,pop,top,min, the saved frames are(−2,−2),(0,−2),(−3,−3). Answers are−3, then0, then−2. The second minimum was already saved beneath the removed entry; no traversal or comparison with discarded history is needed.

## M — Exercises

1. Show why `([)]` defeats independent counters.
2. Implement a two-stack minimum variant and explain why equal minima must be retained. [Answers](../SOLUTIONS.md#2-delimiters-and-minimum).

## N — Interview checks

When can a mismatch be fixed later? Never, because a close must match the innermost open at its position. Why store duplicates? Each pop removes one occurrence, not all equal values. Why MinStack.getMin is not an eviction rule? It observes an aggregate while LIFO still chooses removal.

## O — Revision and references

Recall unmatched-prefix and aggregate-prefix invariants. Java ArrayDeque contracts are cross-checked with pinned source; proofs/tests are original. [References](../../REFERENCES.md), [receipts](../../research/source-checks.json). No online judge acceptance is claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [20. Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | Easy | Stack, String, Parentheses | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#20) | Not Started |
| [155. Min Stack](https://leetcode.com/problems/min-stack/) | Medium | Stack, Design | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#155) | Not Started |
| [150. Evaluate Reverse Polish Notation](https://leetcode.com/problems/evaluate-reverse-polish-notation/) | Medium | Stack, Array, Math | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#150) | Not Started |

[Previous lesson](../01-stack-contracts/README.md) · [Next lesson](../03-expressions/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
