# Polynomial hashes and verified Rabin–Karp

## A — Fingerprints are filters

A polynomial hash maps many possible strings into a bounded integer range. Unequal hashes prove unequal strings under the same parameters; equal hashes do not prove equality. This lesson deliberately forces collisions to test that distinction. A fixed base/modulus is deterministic; do not assign a universal random collision probability without specifying a distribution.

We use UTF-16-unit value+1 and high-to-low Horner powers. This differs from references using low-to-high exponents but is mathematically consistent. Parameters must satisfy2≤base<modulus≤1,000,000,007. The modulus need not be prime for these operations because no inverse is used.

## B — Equations and proof

Let H[0]=0, H[i+1]=(H[i]B+value[i]) mod M, P[0]=1, P[i+1]=P[i]B mod M. Expanding gives H[r]=H[l]B^(r−l)+hash(text[l:r]) mod M. Therefore range hash is `(H[r]−H[l]*P[r−l]+M)%M`, with the product reduced before subtraction. Equal substrings of equal length have equal hashes by the same recurrence; the converse is false.

For a length-m rolling window, subtract outgoing value times B^(m−1), normalize, multiply by B, add incoming value. This removes exactly the highest-power term and shifts the remaining terms. Rabin–Karp compares window hash with pattern hash, then uses exact unit comparison before reporting. Every true occurrence has equal hash and passes verification, and every report is verified, so output is exact even under adversarial collisions.

## C — Collision picture

```text
value('a')=98; value('f')=103
mod5:          3               3     <- equal fingerprint, unequal text
verified match: compare actual units before reporting
```

## D — Steps

Precompute powers/prefixes for many arbitrary substring queries. For a single streaming-like search retain just pattern hash, current window hash and highest power. Scan every start, verify equal hashes, roll if another window exists. Validate parameters before modular arithmetic, and guard empty pattern separately.

## E — Complete Java

[StringSearch.java](../examples/StringSearch.java): `PolynomialHash.hash(left,right)` for half-open ranges and `rabinKarp` with default/custom parameters. [Tests](../tests/StringSearchChecks.java) compare each range to a freshly constructed substring hash, all search output to direct matching, and custom base2/mod5 to force frequent collisions. Java long products stay below roughly10^18 plus a unit value, within signed long under the enforced parameter bound.

## F — Two dry runs per algorithm

Range hash normal, text `abc`, B10, M101, values98,99,100: H=[0,98,69,83], powers[1,10,100,91]. Range[1,3) is `bc`: (83−98*100 mod101+101)%101 = (83−3+101)%101=80. Direct hash(99*10+100)%101=80. Empty range[2,2) gives0 by cancellation.

Collision range case `af`, B2,M5: H=[0,3,4], powers=[1,2,4]. hash[0,1)=3; hash[1,2)=(4−3*2 mod5+5)%5=3. Actual symbols differ, so equality cannot be concluded.

Rabin–Karp normal text `ababa`, pattern `aba`, B10,M101: target hash81 (98→69→81), first window hash81 verifies at0. Roll outgoing a: highPower100; 98*100 mod101=3; (81−3)*10+99 mod101=71 for `bab`, not equal. Roll outgoing b:99*100 mod101=2; (71−2)*10+98 mod101=81; verify `aba` at2. Output[0,2].

Tricky text `fa`, pattern `a`, B2,M5: target3, first window f also3 but exact comparison rejects; roll removes103 mod5=3, adds98 mod5=3; at1 exact comparison passes. Output[1], not[0,1]. Empty pattern returns every boundary; m>n returns[].

## G — Approaches

Direct substring comparison uses no preprocessing and can be best for a few short queries. Prefix hashes offer O(1) fingerprint queries after linear construction but equality still needs verification for certainty. Two hashes lower accidental collision frequency under appropriate assumptions but are not a proof. KMP/Z give deterministic linear-time exact matching without collision risk; choose them when that guarantee matters.

## H — Complexity

Prefix hash build Θ(n) time/O(n) arrays; hash query O(1) arithmetic. Verified range equality costs O(length) worst-case. Rolling search preprocessing O(m), rolling O(n), plus O(m) per equal-hash candidate: O(n+m+c*m), c≤n−m+1. Thus deterministic worst-case O(nm), including many true matches, not guaranteed O(n+m). Workspace O(1) excluding O(k) outputs; the strings are already available for exact verification. A truly one-pass input stream needs retained window content for verification.

## I — Recognition

Repeated substring fingerprinting, deduplication filters and rolling windows suggest hashes. Security/integrity authentication requires appropriate cryptographic methods; this polynomial teaching hash is not a cryptographic commitment. Many exact one-pattern searches can use KMP instead.

## J — Mistakes

Mixing exponent conventions invalidates range formulas. Java `%` may be negative; normalize after subtraction. Large arbitrary moduli could overflow long multiplication, so enforce the documented bound. Compare lengths as well as hashes for equality candidates. Fixed constants do not justify an unconditional1/M collision claim. Exact verification changes the worst-case bound.

## K — Practice

[28. Find the Index of the First Occurrence in a String](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/) (reported Easy), [187. Repeated DNA Sequences](https://leetcode.com/problems/repeated-dna-sequences/) (Medium), [1044. Longest Duplicate Substring](https://leetcode.com/problems/longest-duplicate-substring/) (Hard). Official metadata/access unverified; Recommended28/187, Advanced1044;25/35/60 minutes; Not Started. DNA's small fixed-length alphabet permits collision-free bit encoding; that is a different proof from modular hashing.

## L — Worked task

For local28 summary text `fa`, pattern `a` under the tiny demonstration hash, accepting hash equality would return0 incorrectly. Region verification discards0 and returns1. This contrived collision is an executable correctness case, not a likelihood estimate for the default constants. For multiple substring equality queries, use hashes only to reject quickly and compare equal-hash candidates exactly.

## M — Exercises

1. Implement exact equality for two half-open ranges using a length check, hash rejection and final unit comparison.
2. Force base2/mod5 collisions and demonstrate that verified Rabin–Karp still equals direct search.

[Separate answers](../SOLUTIONS.md).

## N — Interview checks

**Need a prime?** Not for this recurrence without inverses. **Can double hashes prove equality?** No, collisions remain possible. **Why not always linear?** Exact verification may recompare a long pattern at many candidates. **Why+1 values?** It avoids zero-valued units, though length still belongs in equality reasoning.

## O — Revision and sources

Derive the range and rolling equations, then construct a collision before claiming correctness. CP [string hashing](https://github.com/cp-algorithms/cp-algorithms/blob/9392ad98aabadd2bc2feab65b91881918dfe560e/src/string/string-hashing.md) and [Rabin–Karp](https://github.com/cp-algorithms/cp-algorithms/blob/9392ad98aabadd2bc2feab65b91881918dfe560e/src/string/rabin-karp.md) retrieved2026-12-09; [receipts](../../research/source-checks.json). Our verified variant has the explicit larger worst-case bound above.

[Chapter home](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [187. Repeated DNA Sequences](https://leetcode.com/problems/repeated-dna-sequences/) | Medium | Bit Manipulation, Hash Table, String, Sliding Window, Hash Function, Rolling Hash, Boyer–Moore, Extended KMP | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#187) | Not Started |
| [1044. Longest Duplicate Substring](https://leetcode.com/problems/longest-duplicate-substring/) | Hard | String, Binary Search, Suffix Array, Suffix Tree, Sliding Window, Hash Function, Rolling Hash, Boyer–Moore, Extended KMP, Suffix Automato | Advanced | 65 min | [Three prompts](../../PRACTICE_HINTS.md#1044) | Not Started |
| [125. Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | Easy | Two Pointers, String | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#125) | Not Started |

[Previous lesson](../07-z-algorithm/README.md) · [Next lesson](../09-palindrome-radii/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
