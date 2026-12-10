# Recursive contracts, base/progress cases, frames, direct/indirect and tail calls

## A — Purpose and contract

Recursion solves a problem through smaller calls under an explicit contract. A base case must be correct without another call; a decreasing measure must reach it. Direct recursion calls the same method, indirect recursion a cycle of methods. Factorial accepts n≥0 and returns exact BigInteger; parity accepts nonnegative ints. Parameterized/functional are teaching patterns for carrying an accumulator versus combining a returned subanswer, not special Java function categories. Both may return values and be pure.

## B — Invariant and correctness

Factorial induction:0!=1; assuming(n−1)! correct, n*(n−1)! is n!. The measure n decreases to0. Accumulator invariant accumulated*remaining! equals the original target factorial; replacing accumulated by accumulated*remaining and remaining by remaining−1 preserves it. Mutual parity uses even(0)=true,odd(0)=false and decreases n across either method, so the method-call cycle does not imply infinite recursion. Each pending invocation conceptually has its own parameters, locals and return continuation. Ordinary Java provides no guaranteed tail-call elimination, so a tail-shaped method is not automatically constant-stack.

## C — Model

```text
factorial3: [n3, multiply3 after child]
             [n2, multiply2 after child]
               [n1, multiply1 after child]
                 [n0 ->1]
unwind ->1 ->2 ->6
accumulator: (3,1)->(2,3)->(1,6)->(0,6)
```

## D — Steps

State input/result first, identify base, prove the recursive argument decreases, specify work before/after the call, then trace both descent and return. Reject negative factorial/parity input before recurrence. Compare direct factorial, accumulator-tail factorial and loop implementations. Indirect even/odd should compare conceptual state across both methods, not just one function's source text.

## E — Complete Java

[RecursionLab.java](../examples/RecursionLab.java): factorial,factorialParameterized/factorialTail,factorialIterative,isEvenRecursive/isOddRecursive,isEvenIterative. [RecursionChecks.java](../tests/RecursionChecks.java) independently checks factorial0..60 and parity0..100. [Actual Java17 bytecode](../../research/recursion-bytecode.txt) shows the compiled recursive invokes/returns; it is a local observation, not a universal JIT optimization claim.

## F — Normal and boundary dry runs

Functional normal factorial3 descends3→2→1→0 then returns1,1,2,6. Accumulator normal(3,1)→(2,3)→(1,6)→(0,6), returning6. Tricky0 returns1 immediately in all variants; negative throws rather than recursing away from the base.

Mutual normal even3→odd2→even1→odd0=false. Tricky even0=true/odd0=false without a negative child; equal method names are not required for a recursive cycle. Tail form still retains ordinary Java call depth; a loop computes the same accumulator updates without recursive invocations.

## G — Approaches

Functional recursion often expresses the mathematical definition clearly. Accumulator state makes the update/loop conversion visible but Java does not promise stack savings. Iterative factorial avoids recursive depth, though BigInteger allocation/arithmetic remains. Parity recursion is a teaching example; bit/modulo checking is O(1) word work and is preferable for actual large n.

## H — Complexity

Factorial n multiplications and O(n) recursive frames; exact arithmetic cost grows with operand bits, so it is not bit-level Θ(n) time/O(1) numeric memory. Tail accumulators can retain large BigInteger parameters in pending frames. Iteration uses O(1) control references plus growing numeric storage. Mutual parity O(n) time/stack, bit alternative O(1) word time/space. No universal safe recursion depth is promised; VM stack settings, methods and optimization affect it.

## I — Recognition

Self-similar definitions, inductive structures and work that naturally waits for a child suggest recursion. A simple single-state chain often converts directly to a loop. A cycle of method calls still needs a globally decreasing measure or another termination argument.

## J — Common mistakes

Do not omit n0, use n+1 when the base is0, assume tail means Java stack-free, conflate output number bits with reference count, or treat StackOverflowError as normal loop control. A larger stack may postpone overflow but is not an algorithmic proof of safety.

## K — Practice

[509. Fibonacci Number](https://leetcode.com/problems/fibonacci-number/) (reported Easy), [231. Power of Two](https://leetcode.com/problems/power-of-two/) (Easy), plus original factorial/parity tasks. Official metadata/access unverified. Recommended,20 minutes each; Not Started. Fibonacci branching/memoization and bit tests have their own implementations/contracts elsewhere; these links are extensions, not a claim factorial solves them.

## L — Worked task

Compute5! exactly. The functional/accumulator/iterative main all print120. The result is not limited by long, but larger n still has finite memory/stack costs. A factorial method using long without checked range would silently overflow beyond its numeric domain; BigInteger resolves numeric range, not recursive depth.

## M — Exercises

1. Implement the three factorial forms and mutual parity with explicit bases/progress and compare independent small results.
2. Draw every pending frame of factorial3 and explain why tail-shaped Java still needs a stack policy. [Answers](../SOLUTIONS.md).

## N — Interview checks

What proves termination? A well-founded decreasing measure and reached base. What differs in tail form? No additional combine work after the child returns, but Java elimination is not guaranteed. Can indirect recursion terminate? Yes if the shared measure decreases. Why exact integers not enough? Control-stack resources remain finite.

## O — Revision and references

Write contract/base/measure/continuation, then trace descent and unwind. OpenJDK17 StackOverflowError source retrieved2026-12-09; [receipt](../../research/source-checks.json). Bytecode is from the actual local Java17 compile; code/proofs original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [344. Reverse String](https://leetcode.com/problems/reverse-string/) | Easy | Two Pointers, String | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#344) | Not Started |

[Previous lesson](../../08-sorting/08-cyclic-patterns/README.md) · [Next lesson](../02-trees-recurrences/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
