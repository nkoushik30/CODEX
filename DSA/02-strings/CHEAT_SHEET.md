# Strings — compact reference

Decide alphabet, unit model, malformed-input policy, normalization and tie behavior first. n/m denote UTF-16 lengths below; σ=65,536.

| Task | State/invariant | Time | Auxiliary memory (excluding output) |
|---|---|---|---|
| Exact unit palindrome | All checked outer pairs agree | O(n) | O(1) |
| Point anagram | Point multiplicities agree | Expected O(n+m) | O(distinct points) |
| Subsequence | Earliest embedding of matched prefix | O(n) | O(1) |
| LCP of k words | Every prior column agreed | O(kL) | O(1), plus output |
| Rotation | Equal lengths and match in doubled text | O(n) | O(n) |
| In-place runs | Encoded prefix ends before unread suffix | O(n) | O(log n) transient count text |
| Framing | Read length# then exactly that many units | O(total payload+headers) | O(decoded output) |
| Strict int parse | Negative accumulator stays within bound | O(n) | O(1) |
| Brackets | Stack stores expected closers | O(n) | O(n) |
| Longest unique | Earliest valid left; left never decreases | O(n+σ) | O(σ) |
| Minimum cover | need=targetCount−windowCount | O(n+m+σ) | O(σ) |
| KMP | j-prefix equals consumed-text suffix | O(n+m) | O(m) |
| Z | [l,r) is a prefix-match window | O(n) | O(n) |
| Polynomial hash | Horner prefixes and powers | O(n) build/O(1) fingerprint | O(n) |
| Verified Rabin–Karp | Roll then exactly compare candidates | O(n+m+c*m), worst O(nm) | O(1) |
| Center palindrome | Expand every odd/even center | O(n²) | O(1) |
| Manacher | Inclusive rightmost palindrome window | O(n) | O(n) |
| Range palindrome query | Required center radius fits | O(1) after O(n) preprocessing | O(1) query |

KMP fallback `j=pi[j-1]`; after match keep `pi[m-1]`. Repeated block: b=pi[n−1]>0 and n%(n−b)=0. Z border at i≥1 if i+z[i]=n. Search sentinel−1 in an int array is outside every Java char.

High-to-low range hash: `(H[r] - H[l]*P[r-l]%M + M)%M`. Hash equality is only a candidate; compare lengths and exact content. odd radius r gives length2r−1, even radius r gives2r. Count all palindromic occurrences with long sum(odd)+sum(even).

Pitfalls: sets lose counts, empty target needs a branch, unit offsets can split surrogate pairs, code-point order differs from Java compareTo, ASCII parsing differs from Unicode digit parsing. A builder snapshot is immutable; a buffer's synchronized methods do not make compound operations atomic.

[Lessons](README.md) · [Exercises](EXERCISES.md) · [Separate solutions](SOLUTIONS.md)
