# Exact probability and impartial games

## A — Purpose and contract

Hypergeometric probability models uniform draws without replacement: population N, successes K, draws d, wanted successes r. Return a reduced exact fraction. Nim uses normal play: a move reduces exactly one nonnegative heap, and a player with no move loses. Subtraction games allow only the supplied positive removal counts.

## B — State and correctness

There are C(N,d) equally likely unordered samples and C(K,r)C(N−K,d−r) favorable samples. Their ratio is the probability. In Nim, changing one heap changes the XOR, so a zero-XOR position cannot move to another zero-XOR position. From nonzero XOR x, choose a heap h containing its highest set bit; h XOR x is smaller and makes the total XOR zero. For an acyclic impartial game, define a state’s nimber as the minimum excluded value (mex) of its children’s nimbers. Every smaller value occurs among the children and the mex itself does not. Independent component games combine by XOR, which supplies the same winning-move argument.

## C — State diagram

```text
Probability: N=5, K=2, d=2, r=1 => (2*3)/10 = 3/5
Nim: [3,4,5], XOR=2 => replace 3 with 1 => [1,4,5], XOR=0
Subtraction {1,3}: pile 0..5 => nimber 0,1,0,1,0,1
```

## D — Algorithm steps

Validate dimensions before computing combinations. Reduce the numerator and denominator by their GCD. For Nim, calculate the XOR and search for a heap that decreases under XOR with the total. For subtraction games, fill pile sizes in increasing order, mark reachable nimbers and take mex. Positive removals guarantee that all dependencies are earlier states.

## E — Java implementation

[CombinatorialMath.java](../examples/CombinatorialMath.java) implements exact probability. [LinearGames.java](../examples/LinearGames.java) implements Nim and subtraction Grundy values. New sources have not been compiled or executed, as requested.

## F — Normal and boundary dry runs

Normal probability: drawing two from five with two successes gives exactly one success in 2×3=6 of 10 subsets, hence 3/5. Boundary: drawing zero items gives probability 1 for zero successes; requesting more successes than exist gives 0. Normal Nim: [3,4,5] becomes [1,4,5] by removing two from heap zero. Boundary: empty or all-zero heaps offer no winning move. Normal subtraction: moves {1,3} give mex{0}=1 at pile 1 and mex{1}=0 at pile 2. Boundary: pile zero and every pile with no allowed move have nimber zero; removal zero is rejected.

## G — Approaches

Enumerating sample subsets or game trees is a conceptual brute-force baseline. Exact combinations and shared game states avoid repeated work. Independent Bernoulli trials describe replacement, not this sample model. Misère play changes the terminal rule and requires a different argument. Ordinary heap XOR does not solve a restricted-removal game without computing its nimbers.

## H — Complexity

Probability cost includes binomial loop counts and BigInteger bit arithmetic. Nim takes O(number of heaps) time and O(1) auxiliary storage for one move. Subtraction DP takes O(states × distinct moves) time and O(states + move count) integer storage. A state’s mex is at most its number of moves. Timestamp marks avoid clearing the entire mex array at every state. Explicit work caps bound accepted inputs; they are not execution evidence.

## I — Recognition

First define the sample space or game rules. Uniform randomness, independent draws and optimal adversarial decisions are different models. For games, specify whether components are independent and whether the last move wins.

## J — Mistakes and failures

Do not use binomial independent-trial probability for draws without replacement. Do not apply normal Nim unchanged to misère play. Do not substitute raw heap sizes for restricted-game nimbers. Reject nonpositive subtraction moves, which can violate the acyclic recurrence.

## K — Practice

LC292, Nim Game, is the single-pile take-1-to-3 special case: about 20 minutes. Its rule is winning iff n mod 4 is nonzero. It does not implement arbitrary multiheap Nim. Use the original probability and restricted-game exercises below for the broader models. Metadata and access remain unverified; learner status: Not Started.

## L — Worked reasoning

For heap 3 with allowed removals {1,2}, g(0)=0, g(1)=1, g(2)=2 and g(3)=mex{2,1}=0. This loses, although an unrestricted Nim heap of size 3 wins. The allowed moves define the game. For take-1-to-3, induction gives losing piles 0,4,8,…: every other pile can reach one, and none can reach another in a single move.

## M — Exercises

8. Derive the sample count, construct the winning move for [3,4,5], and fill both subtraction tables. Explain what changes under misère rules. [Answers](../SOLUTIONS.md#8-probability-games).

## N — Interview checks

Why does every nimber below mex have a child? That is the definition of the least excluded value. Why may the XOR reduction select a smaller nimber? At the highest differing bit, the selected component changes from one to zero. Does a random experiment imply independent draws? No.

## O — Revision and references

Review on days 1, 3, 7, 14 and 30. Derivations are manual. See [research receipts](../../research/source-checks.json) and [validation policy](../../VALIDATION_REPORT.md); execution was waived.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [292. Nim Game](https://leetcode.com/problems/nim-game/) | Easy | Brainteaser, Minimax, Math, Game Theory, Nim Game, Impartial Game | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#292) | Not Started |
| [48. Rotate Image](https://leetcode.com/problems/rotate-image/) | Medium | Array, Math, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#48) | Not Started |
| [189. Rotate Array](https://leetcode.com/problems/rotate-array/) | Medium | Array, Math, Two Pointers | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#189) | Not Started |

[Previous lesson](../07-matrix-fast-fibonacci/README.md) · [Next lesson](../09-exact-geometry/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
