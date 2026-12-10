# Euler totient and compatible noncoprime congruences

## A — Purpose and contract

totient(n)counts1..nvalues coprime to positive n,phi1=1. CRT accepts positive-modulus congruences with normalized BigInteger residues, returning one canonicalresidue modulo the LCMorabsence. Noncoprime moduli are supported; empty system means all integers, represented0mod1.

## B — State and correctness

For each distinct prime divisor p, remove fraction1/pof residues; inclusion-exclusion gives phi(n)=n·product(1−1/p). Each integer update(answer/p)·(p−1)is exact.

To merge x=a modm andx=b modn, write x=a+mk. A solution exists iff g=gcd(m,n)divides b−a. Divide by g, invert m/gin modulus n/g, solve k,then normalize xmodlcm(m,n). When n/g=1no inverse is needed. This derives compatibility instead of assuming pairwise coprime moduli.

## C — State diagram

```text
phi36=36/2·1 /3·2=12
x=2mod6,x=5mod9 →14mod18
x=2mod6,x=4mod9 →incompatible (3doesnotdivide2)
```

## D — Algorithm steps

Factor nfor totient. CRT begins0mod1and folds each equation using extended Euclid/inverse on coprime reduced moduli. Keep residues/products exact; an inconsistent merge returnsabsence without inventing a solution.

## E — Executable Java

[NumberTheory.java](../examples/NumberTheory.java), standalone source/main generated without execution checks.

## F — Normal and boundary dry runs

Normalphi36=12,prime13gives12. Boundaryphi1=1; nonpositive nrejects. CRT normal14satisfies both residues and all14+18t do too. Boundary incompatible2/6and4/9is absent, while an empty equation list gives0mod1. Negative input residues normalize before merging.

## G — Approaches

A coprime-only closed formula is shorter but invalid for repeated/shared factors. Searching residues up to product is a small baseline and can be astronomically slow. Incremental compatibility merges avoid enumerating candidates.

## H — Complexity

Totient inherits factorization cost. CRT uses one gcd/inverse and a bounded number of BigInteger operations per equation; operand bit widths grow with the LCM. Exact-size growth is part of storage/time, not constant scalar work. No recursive merge stack.

## I — Recognition

Periodic schedules/remainder constraints suggest CRT; count of invertible residues suggests totient. Check compatible congruences even when a modulus divides another.

## J — Mistakes and failures

Do not multiply all moduli as the period when factors overlap, assume every system has a solution, invert before removing thegcd, perform BigInteger products in long first, or treatphi(1)as0under this convention.

## K — Practice

Original number-theory applications with the displayed systems. Official judge metadata is not fabricated for a generic CRTAPI. Further reading is the actually retrieved CP general-CRT article.

## L — Worked reasoning

For2mod6/5mod9,g3anddelta3,so2k=1mod3givesk2; x2+6·2=14andperiod6·3=18. Choosingperiod54would describe only some repetitions unnecessarily and miss the canonical fundamental period.

## M — Exercises

4. Derive both compatibility cases and phi36. [Answers](../SOLUTIONS.md#4-crt-totient).

## N — Interview checks

Why absence is mathematical here? The gcddivisibility condition proves contradiction. Is a resource failure the same as absence? No, the code does not conflate them.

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

[Previous lesson](../03-modular-powers-inverses/README.md) · [Next lesson](../05-exact-combinatorics/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
