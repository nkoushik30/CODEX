# Primality, sieves, factorization and divisors

## A — Purpose and contract

primeTrial and deterministic prime64 query positive signed-long candidates; values<2are not prime. sieve lists primes≤a supported nonnegative limit(up to10million). segmented lists primes in[L,R],0≤L≤R≤10^12and width≤1million. factors/divisors require n≥1;1has empty factorization and divisor[1]. New code is unexecuted.

## B — State and correctness

A composite n has a factor≤sqrt(n), so trial division stops at d≤n/dwithout d*d overflow. Sieve marks multiples from p²because smaller multiples already have a smaller prime factor. Segmented marking uses base primes throughsqrt(R)and max(p²,ceil(L/p)·p), then excludes0/1.

Miller–Rabin writes n−1=d·2^s and checks a^d=1or some repeated square=−1modn. The cited finite seven-base theorem covers64-bit integers; BigInteger products prevent modular multiplication overflow. Trial factor extraction repeatedly divides each found prime; paired divisors d/n/d cover all factors without duplicating a square root.

## C — State diagram

```text
primes≤10:[2,3,5,7]; segment10..20:[11,13,17,19]
360=2^3·3^2·5
divisors12:[1,2,3,4,6,12]
```

## D — Algorithm steps

Choose one-query trial/64-bit primality versus batch sieve. Segment only the requested width but build base primes first. Factor by increasing candidate divisors, with a primality shortcut for a remaining prime; sort divisor pairs before returning immutable results.

## E — Executable Java

[NumberTheory.java](../examples/NumberTheory.java), standalone source/main generated without execution checks.

## F — Normal and boundary dry runs

Trial normal29has no divisor3/5; boundary1false,2true. For prime41,Miller–Rabin base2has d5,s3,x32then square40=−1, passing that base; the full cited base set decides the64-bit domain. Even composites fail early.

Sieve10gives the list above;0/1giveempty. Segment10..20marks2/3multiples and leaves11/13/17/19; segment0..2leaves only2. Factors360are displayed; factors1empty. Divisors9include3once, not twice.

## G — Approaches

Sieve is efficient for many bounded queries but uses memory proportional to the limit. Segmentation saves interval storage, not all base-prime work. Trial factorization is not Pollard–Rho: large semiprimes can remain slow even with a fast primality shortcut. A probabilistic random-base bound differs from the fixed64-bit theorem.

## H — Complexity

Trial/factors/divisors worstO(sqrt(n))divisibility work; ordinary sieveO(N log log N)time/O(N)marking plus outputs; segmented base sieve plus range markingO(width·sum1/p). Fixed-base primality uses modular exponentiationO(log n)round work per base with BigInteger bit costs. Explicit caps do not certify performance.

## I — Recognition

Ask whether queries cover many small values, one large candidate or a narrow high interval. The appropriate prime algorithm depends on both numeric magnitude and query count.

## J — Mistakes and failures

Do not call1prime, mark the prime itself in a segment, square a long divisor unsafely, overlook0/1in a segment, duplicate square-root divisors, or assume a Fermat check alone detects every composite.

## K — Practice

LC204 Count Primes(Easy),35minutes, and original factor/segment tasks. Its less-than-n wrapper differs from the inclusive sieve API. Metadata/access unverified.

## L — Worked reasoning

In segment10..20, base2marks10/12/14/16/18/20and3marks12/15/18. Larger composites would have a factor≤sqrt20, so the unmarked values>1are prime. Starting atp²keeps small base primes from marking themselves in a low segment.

## M — Exercises

2. Draw marks, extract360and explain the seven-base domain. [Answers](../SOLUTIONS.md#2-primes).

## N — Interview checks

Does fast primality make general factorization fast? No. Why n/dinstead ofd*d? Avoid fixed-width product overflow. Are sieve endpoints inclusive? Yes, explicitly.

## O — Revision and references

Original explanations/manual derivations and generated Java17. Pinned CP primality/CRT/binary-exponentiation articles were retrieved/read on2026-12-10; [actual receipts](../../research/source-checks.json) distinguish this research from code testing. All further compilation/execution/testing was waived. [Validation policy](../../VALIDATION_REPORT.md); learner statuses Not Started and official metadata/access unverified.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [204. Count Primes](https://leetcode.com/problems/count-primes/) | Medium | Array, Math, Enumeration, Number Theory, Primality Test, Sieve, Sieve of Eratosthenes | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#204) | Not Started |
| [48. Rotate Image](https://leetcode.com/problems/rotate-image/) | Medium | Array, Math, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#48) | Not Started |
| [189. Rotate Array](https://leetcode.com/problems/rotate-array/) | Medium | Array, Math, Two Pointers | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#189) | Not Started |

[Previous lesson](../01-euclid-bezout/README.md) · [Next lesson](../03-modular-powers-inverses/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
