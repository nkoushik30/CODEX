# Sliding Window — exercises

Attempt before [SOLUTIONS.md](SOLUTIONS.md). Specify nonempty/empty policy, domain, exact output, invariant, safe contraction and complexity. Produce normal and tricky traces and compare with an independent simple implementation.

1. Roll the maximum fixed-width sum and derive maximum average. Include all-negative values, width1/n and invalid widths.
2. Find the shortest nonnegative range with sum≥target; include zeros, no answer and nonpositive targets under the defined empty-range policy.
3. Find longest text with at most K distinct units; explain eceba/K2 and K0.
4. Count at-most/exactly K distinct nonempty int ranges using suffix counts and nested-set subtraction. Explain why longest lengths cannot be subtracted.
5. Detect a fixed permutation window and collect all permutation starts. Include repeated symbols, arbitrary units, overlaps and empty pattern.
6. Reproduce shared minimum cover and contrast its at-least counts with exact fixed-size permutation counts.
7. Count positive-product ranges below a long threshold without multiplying into overflow. Compare with BigInteger for K≤1, exact equality, ones and several MAX_VALUE factors; reject zero/negative factors.
8. Return every fixed-window minimum/maximum. Demonstrate front expiry, tail dominance and equal-value policy separately; compare every width with rescans.
9. Show ordinary shortest-sum contraction fails on[1,-1,5],target5. Find the correct shortest signed nonempty range using prefix-deque, including negative targets and empty input.

Complete Java answers and oracle checks are linked from [the chapter route](README.md). Practice candidates carry unverified official metadata/access status; learner progress is not precompleted.
