# GCD, Euclid, Bézout coefficients and LCM

## A — Purpose and contract

GCD is the nonnegative greatest common divisor, with gcd(0,0)=0 by API convention. Extended Euclid returns(g,x,y) satisfying ax+by=g. LCM is nonnegative and0if either input is0. BigInteger implementation accepts signed values; the long GCD overload widens before absolute value, so MIN is safe.

## B — State and correctness

Writing a=qb+r gives the same common divisors for(a,b)and(b,r): any divisor of one pair divides the other by subtraction. Repeating remainders reaches(b,0), whose gcd is|b|. Extended Euclid preserves r0=a·s0+b·t0 and r1=a·s1+b·t1; subtracting qtimes the second identity updates all three values. Apply original signs after computing with magnitudes. LCM=|a/gcd(a,b)·b| because common prime powers take maximum exponents.

## C — State diagram

```text
48=2·18+12;18=1·12+6;12=2·6+0 →gcd6
30·(-1)+18·2=6
lcm21/6=(21/3)·6=42
```

## D — Algorithm steps

Normalize magnitudes, iterate remainder pairs, or carry the two coefficient pairs alongside each quotient. Return nonnegative gcd and signed coefficients. For LCM handle0before division and divide before multiplying; exact arithmetic prevents product wrap.

## E — Executable Java

[NumberTheory.java](../examples/NumberTheory.java), standalone source/main generated without execution checks.

## F — Normal and boundary dry runs

Normal gcd48/18=6 and extended30/18returnsg6,x−1,y2. Boundary both0returnsg0; gcd(MIN,0)=2^63as BigInteger. For−30/18the sign-adjusted coefficients1/2still yield6. LCM21/6=42, while LCM0/7=0.

## G — Approaches

Trial common-divisor scanning is a slower baseline. Euclid reduces the numeric pair; extended Euclid adds coefficient identities, not a separate brute search for solutions. Prime factorization can compute GCD/LCM but is unnecessary and often much slower.

## H — Complexity

O(log min positive magnitude)Euclidean divisions in the classical word-operation count, worst sequences related to Fibonacci. BigInteger division/coefficient bit costs depend on input width; no constant-time arbitrary-precision claim. Iterative O(1)big-number registers, no recursion.

## I — Recognition

Common factors, fraction reduction, cycle synchronization and modular inverses suggest GCD/Bézout. State sign/zero conventions before using an identity involving division by gcd.

## J — Mistakes and failures

Do not take abs(MIN)in long before widening, compute a*bfirst in a fixed-width LCM, return a negative gcd, divide0/0for the zero LCM case, or adjust only one coefficient for signed input incorrectly.

## K — Practice

Original GCD/LCM/Diophantine exercises; modular-inverse practice follows in lesson03. No string-GCD judge problem is mislabeled as this exact integer API.

## L — Worked reasoning

For gcd48/18, remainders strictly decrease18→12→6→0. Extended30/18back-substitutes6=18−(30−18)=2·18−30. This directly produces a certificate, not merely a numeric answer.

## M — Exercises

1. Derive both identities, signed coefficients and zero policies. [Answers](../SOLUTIONS.md#1-euclid).

## N — Interview checks

Why remainders terminate? They decrease within nonnegative integers. Are Bézout coefficients unique? No; adding multiples of b/gand−a/ggives others.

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

[Previous lesson](../../21-bit-manipulation/08-word-tricks/README.md) · [Next lesson](../02-primes-sieves-factors/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
