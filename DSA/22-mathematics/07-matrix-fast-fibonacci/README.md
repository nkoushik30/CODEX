# Associative matrix powers and fast-doubling Fibonacci

## A — Purpose and contract

matrixPower computes exact or positive-modulus square BigInteger powers with exponent≥0,dimension≤50. Exact exponent cap1million limits one resource dimension; modular powers accept nonnegative long exponents. fibonacci returns exactF(n),F0=0,F1=1,with output-domain n≤1million. Matrices/returned arrays are separate; number objects immutable.

## B — State and correctness

Matrix multiplication is associative, so binary exponentiation’s invariant applies: result·base^remaining equals original power. Identity handles exponent0. Modulo reduction after additions/products preserves the ring result.

Fibonacci pairs obey F(2k)=F(k)(2F(k+1)−F(k))andF(2k+1)=F(k)^2+F(k+1)^2. Starting pair(0,1),scan nbitsfromhigh tolow,doubletheprefixkthen optionally advanceone. The pair invariant is(F(k),F(k+1)); the formulas follow Fibonacci addition identities or its2×2transition matrix.

## C — State diagram

```text
Q=[[1,1],[1,0]], Q^5=[[8,5],[5,3]]
n10bits1010:pair(0,1)→(1,1)→(1,2)→(5,8)→(55,89)
```

## D — Algorithm steps

Validate square/inputdomain, copy/normalize entries, initialize identity and repeated-square. Fast Fibonacci scans bits and updates exact pair by doubling formulas, avoiding a recursive call stack. Clamp no outputs silently; reject unsupported exact domain.

## E — Executable Java

[LinearGames.java](../examples/LinearGames.java), standalone matrix/fast-Fibonacci/Nim/Grundy methods; no new execution.

## F — Normal and boundary dry runs

NormalQ^5isdisplayedandF10=55. Boundary any validA^0isidentity,F0=0; modulus1normalizes even identity1to0. Empty0×0matrixstays empty. Negative exponent/invalid modulus/too-large exactdomain rejects instead of pretending a finite resource result.

## G — Approaches

Linear Fibonacci rolling usesnadditions; matrix/doubling use logarithmically many growing-number multiplications. Matrix powers handle arbitrary linear recurrences; doubling exploits Fibonacci structure. A small2×2matrix is not necessarily the most efficient specialized implementation.

## H — Complexity

Matrix d×dpowerO(d³log e)arithmetic/O(d²)live matrices. Fast doublingO(log n)big-number multiplications; output needsΘ(n)bits,so notO(log n)bit time. WithM(b)multiplicationcost,a coarseO(M(n)log n)bound distinguishes arithmetic width. No recursivecoreframes.

## I — Recognition

An associative repeated transition suggests exponentiation; a known pair-doubling identity can simplify a specific recurrence. State whether the answer is exact or modular before choosing number representation.

## J — Mistakes and failures

Do not square matrices entrywise, multiply products in longfirst, omit identity, use unsigned shifting on a negative exponent instead of rejecting, or claim exponential-size exact outputs arrive in logarithmic physical time.

## K — Practice

Original recurrence/matrix exercises; compare earlier Fibonacci memo/table/rolling and identify different work/bit costs. No new executed performance claim is made.

## L — Worked reasoning

Qmaps(F(k+1),F(k))to(F(k+2),F(k+1)); applying it5timesfrom(1,0)gives(8,5),consistentwithQ^5. Doubling pair1010independently yieldsF10=55.

## M — Exercises

7. Derive both invariants and zero/mod1boundaries. [Answers](../SOLUTIONS.md#7-matrix-fibonacci).

## N — Interview checks

Does exponentiation need commutative multiplication? Associativity suffices for powers of the same base. Is a constantnumber of BigIntegerregisters constantbytes? No.

## O — Revision and references

Original explanations/manual derivations and generated Java17. Pinned CP primality/CRT/binary-exponentiation articles were retrieved/read on2026-12-10; [actual receipts](../../research/source-checks.json) distinguish this research from code testing. All further compilation/execution/testing was waived. [Validation policy](../../VALIDATION_REPORT.md); learner statuses Not Started and official metadata/access unverified.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [48. Rotate Image](https://leetcode.com/problems/rotate-image/) | Medium | Array, Math, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#48) | Not Started |
| [189. Rotate Array](https://leetcode.com/problems/rotate-array/) | Medium | Array, Math, Two Pointers | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#189) | Not Started |
| [202. Happy Number](https://leetcode.com/problems/happy-number/) | Easy | Hash Table, Math, Two Pointers, Floyd Cycle Detection | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#202) | Not Started |

[Previous lesson](../06-inclusion-pigeonhole/README.md) · [Next lesson](../08-probability-nim-grundy/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
