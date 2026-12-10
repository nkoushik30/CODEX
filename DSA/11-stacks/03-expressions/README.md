# Expression stacks: infix, prefix, postfix, precedence and exact integer evaluation

## A — Purpose and contract

Grammar: nonnegative decimal long literals, binary + − * / ^ and parentheses in infix; whitespace separates prefix/postfix tokens. Unary signs, identifiers, decimals and implicit multiplication reject. ^ means exponentiation here, unlike Java's XOR operator. ^ is right associative; */ then +− are left associative. Integer division truncates toward zero, negative exponents reject and0^0=1 by this API. Each intermediate must fit long. Conversion validates syntax without performing arithmetic.

## B — Invariant and correctness

Shunting-yard output contains completed subexpressions; the operator stack contains pending operators separated by parentheses. Before accepting a new left-associative operator, emit pending operators with greater/equal precedence; for ^ emit only greater precedence. A closing parenthesis emits exactly its bounded subexpression. Evaluation stack entries are values of disjoint completed subexpressions. Postfix operator pops right then left; prefix scanned backward pops left then right. A binary application replaces exactly two subexpressions with their parent, preserving order and meaning.

## C — Model

```text
infix:   12 - 3 * (2 + 1)
postfix: 12 3 2 1 + * -     left subtree, right subtree, parent
prefix:  - 12 * 3 + 2 1     parent, left subtree, right subtree

       -
      /     12   *
        /        3   +
          /          2   1
```

A Node tree built from either token order preserves operand direction. Iterative traversal emits the other notation; phased visits render fully parenthesized infix without recursive JVM frames or repeated whole-string concatenation.

## D — Steps

Track operandExpected while lexing infix: it distinguishes where a binary operator or literal is legal. Reject adjacent literals, empty parentheses, unmatched brackets and missing operands. Process multi-digit literals as one token and check their long range. Evaluate postfix left-to-right or prefix right-to-left; require at least two values per operator and exactly one at end. For conversion, replace value-stack entries with immutable Nodes. Preorder yields prefix, postorder postfix; a three-phase frame emits open/left,operator/right,close for infix.

## E — Complete Java

[StackExpressions.java](../examples/StackExpressions.java) provides all six directed conversions among infix/prefix/postfix plus evaluators. multiply/add/subtract use Math exact methods; MIN/−1 division explicitly rejects overflow; power uses checked exponentiation by squaring. [StackExpressionChecks.java](../tests/StackExpressionChecks.java) independently generates small trees with BigInteger values and checks token-order/value round trips. Adapter[150](../leetcode-solutions/150/Solution.java) separately permits signed int literals required by that judge, uses only +−*/ and checks conversion to int.

## F — Normal and boundary dry runs

Normal infix `12-3*(2+1)`: output12; defer−; output3,defer*; inside brackets output2,1,+; close removes(; final flush*,− gives[12,3,2,1,+,*,−]. Postfix values bottom→top: [12],[12,3],[12,3,2],[12,3,2,1],+→[12,3,3],*→[12,9],−→[3]. Prefix[-,12,*,3,+,2,1] backward values:1;1,2;3;3,3;9;9,12; then− pops12 followed9→3. Its tree renders `(12 - (3 * (2 + 1)))`.

Associativity boundary `2^3^2`: second^ does not pop equal precedence, postfix[2,3,2,^,^], value512, prefix[^,2,^,3,2]. The different tree `(2^3)^2` is64. Left-associative `8-3-2` emits[8,3,−,2,−] and prefix[−,−,8,3,2], value3; wrong operand order would change subtraction. Postfix conversion combines8/3 first, then parent with2; prefix reverse does the same grouping. Empty input/`1+`/extra operands reject rather than inventing values.

## G — Approaches

A recursive-descent parser is another clear way to encode precedence but needs care for adversarial nesting. A single left-to-right accumulator fails for precedence and nesting. Repeatedly rewriting strings can become quadratic. Token stacks plus a tree and iterative traversals keep structural conversion linear; tree allocation is unnecessary when only postfix evaluation is required.

## H — Complexity

For m input characters/tokens, parsing and conversion are O(m+output length), O(m) auxiliary/output references; token lists normalize to random-access immutable lists so LinkedList input does not cause quadratic indexing. Rendering uses one StringBuilder, not copying completed subtrees repeatedly. Evaluation excluding power uses O(tokens) fixed-width arithmetic and O(tokens) stack. Each power takes O(log(exponent+1)) checked multiplications (at most63 squaring steps for nonnegative long exponents). Runtime overflow can reject a small final result if an earlier intermediate is unrepresentable; this is the documented arithmetic model.

## I — Recognition

Use an operator stack when text combines precedence, associativity and nested subexpressions. Use an operand stack for prefix/postfix. A whitespace-delimited token is essential for distinguishing `12 3 +` from single digits. Conversion is a structural task, so an expression may convert correctly even if later evaluation divides by zero.

## J — Common mistakes

Do not reverse the two popped postfix operands; do not pop equal-precedence ^; do not treat Java ^ as power; do not accept `2(3)` silently; do not ignore extra operands; do not use Math.pow(double) and cast for exact integers. A lexer for this grammar intentionally rejects−1 as one literal: write0−1 inside a binary expression. Judge150 uses its own signed-literal contract, documented in its source.

## K — Practice

Must Do[150. Evaluate Reverse Polish Notation](https://leetcode.com/problems/evaluate-reverse-polish-notation/) (reported Medium,35min), then original infix/prefix conversion and invalid-grammar exercises. Recommended: manually construct a tree and predict both traversal orders before running code. Metadata/access unverified; Not Started.

## L — Worked task

For150 tokens[7,−3,/] the separate judge adapter pushes7 then−3, pops right−3/left7 and returns−2, truncating toward zero. The core infix equivalent `7/(0-3)` also returns−2. For[2,1,+,3,*], + collapses2and1 into3, then* collapses3and3 into9. For the core boundary `MAX+1`, conversion succeeds structurally but checked evaluation rejects overflow.

## M — Exercises

1. Convert `8-3-2` and `2^3^2` into both notations with correct grouping.
2. Explain underflow/extra-operand validation and adapt signed tokens for150 without changing the infix grammar. [Answers](../SOLUTIONS.md#3-expressions).

## N — Interview checks

Why postpone equal ^? Right associativity groups its right expression first. Is a value stack alone enough to preserve infix grouping? Not without precedence/parenthesis logic. Does rendering need recursion? No, phases store continuation explicitly. What is 0^0 here? Defined1; other APIs may choose another domain policy.

## O — Revision and references

Retrieved/read pinned CP-Algorithms expression-parsing article on2026-12-09; its precedence/associativity explanation supports the algorithm, while its unary extension is outside this deliberately explicit grammar. [Receipts](../../research/source-checks.json). Java parser/tree/code and BigInteger oracle tests are original. No copied problem statements or external implementation bodies.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [150. Evaluate Reverse Polish Notation](https://leetcode.com/problems/evaluate-reverse-polish-notation/) | Medium | Stack, Array, Math | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#150) | Not Started |
| [20. Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | Easy | Stack, String, Parentheses | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#20) | Not Started |
| [155. Min Stack](https://leetcode.com/problems/min-stack/) | Medium | Stack, Design | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#155) | Not Started |

[Previous lesson](../02-delimiters-minimum/README.md) · [Next lesson](../04-monotonic-neighbors/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
