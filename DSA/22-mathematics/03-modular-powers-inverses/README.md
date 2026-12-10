# Modular arithmetic, binary powers and Fermat inverses

## A — Purpose and contract

Modular values are normalized0..m−1with m>0. Exact power accepts nonnegative long exponent with an output-domain cap; modPower accepts nonnegative BigInteger exponent/positive modulus. inverse requires m≥2and returnsabsence if gcd≠1. inverseFermat validates a prime signed-long modulus and rejects zero residue as noninvertible.

## B — State and correctness

Binary exponentiation maintains result·base^remaining equal to the original power: take one base factor for a set low bit, square base and halve exponent. Associativity is sufficient; no commutativity of general matrices is needed when the same base is squared. Reducing after products preserves congruence.

Bézout gives ax+my=1iff gcd(a,m)=1, so xmodm is the inverse. For prime p, multiplication by nonzero apermutes nonzero residues; multiplying the permutation gives a^(p−1)=1modp, hence inversea^(p−2). Composite moduli cannot assume that theorem.

## C — State diagram

```text
-3 mod7=4(normalized), Java -3%7=-3(remainder)
3^5=243;3^5 mod7=5
3·5=15≡1mod7 →inverse5
```

## D — Algorithm steps

Normalize with positive modulus, scan exponent bits, multiply/square in BigInteger and reduce for modular powers. inverse uses extended Euclid; Fermat method additionally checks primality. Exponent0returns multiplicative identity, normalized to0when modulus1.

## E — Executable Java

[NumberTheory.java](../examples/NumberTheory.java), standalone source/main generated without execution checks.

## F — Normal and boundary dry runs

Normal3^5=243andmod7=5; inverse3mod7=5by either valid method. Boundary0^0is defined1as empty product; exponent0mod1is0. inverse2mod4is absent(gcd2); Fermat rejects composite8even though3has an inverse there. Negative exponent/invalid modulus rejects.

## G — Approaches

Repeated multiplication is linear in exponent; binary grouping logarithmic in exponent bits. BigInteger.modPowis a practical library alternative. Division in modular arithmetic is multiplication by an inverse only when that inverse exists; ordinary integer division is not a substitute.

## H — Complexity

O(log exponent)multiplications; exact output width grows with exponent/base, modular width is bounded by modulus. Big-number multiplication/reduction has bit costs. Exact exponent cap1million limits one dimension, not arbitrary base/output memory. Iterative constant number of big-number registers.

## I — Recognition

Large exponent with an associative product suggests exponentiation by squaring. A modular division step requires a coprimality/prime assumption, not merely a nonzero integer denominator.

## J — Mistakes and failures

Do not multiply in long before reducing, use negative Java remainder as normalized residue, apply Fermat to arbitrary m, invert a zero residue, or claim O(log e)bit time while storing an exponential-size exact result.

## K — Practice

Local exact/modular power and inverse tasks; primality/inverse domains are explicit. No floating-power problem is advertised as an exact BigInteger adapter.

## L — Worked reasoning

Exponent5binary101selects base powers3and81,product243. Mod7those factors are3and4,product12≡5. Inverse2mod4fails because every2xmod4is even and can never equal1.

## M — Exercises

3. Prove the exponent invariant and distinguish inverse absence from invalid domain. [Answers](../SOLUTIONS.md#3-modular).

## N — Interview checks

Does a≠0guarantee inverse? Only in a prime field after normalization; generally gcdmust1. Why identitymod1is0?1and0are the same residue.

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

[Previous lesson](../02-primes-sieves-factors/README.md) · [Next lesson](../04-totient-general-crt/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
