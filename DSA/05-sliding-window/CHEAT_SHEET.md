# Sliding Window — compact reference

| Task | State/update | Key condition | Complexity |
|---|---|---|---|
| Fixed maximum sum | Add incoming/remove outgoing | Exact width; negatives permitted | O(n)/O(1) |
| Shortest nonnegative sum | Sum; shrink while qualifying | Values≥0; explicit empty-target policy | O(n)/O(1) |
| At-most distinct | Frequencies; remove zero keys | Shrink while too many distinct | Expected O(n)/O(d) |
| Count at-most | Add right−left+1 after validity | Every suffix valid | Expected O(n)/O(d) |
| Exactly distinct | A(K)−A(K−1) | Nested counts, same nonempty domain | Expected O(n)/O(d) |
| Permutation | Unit deficits+fixed length | remaining0 at exact pattern length | O(n+m+σ+output)/O(σ+output) |
| Minimum cover | Deficits; shrink while complete | Repeated target symbols count | O(n+m+σ)/O(σ)+output |
| Positive product | Shrink before multiply | product≤(K−1)/incoming | O(n)/O(1) |
| Fixed extreme | Candidate deque of indices | Expire front, dominate tail | O(n)/O(width)+output |
| Signed shortest≥ | Increasing prefix deque | Finalize qualifying front, dominate tail | O(n)/O(n) |

σ65,536 for UTF-16 units. Fixed averages maximize exact sum then floating-divide by width. All-negative maximum needs initialization from a real window. A hash-map window retains expected-cost assumptions; a direct array/deque does not need hashing.

Do not subtract longest lengths for exactly K, multiply before overflow checks, stop a signed-sum shrink loop without proof, lose repeated target occurrences, or use values without expiry identity for deque duplicates. Each endpoint/candidate entering and leaving once gives amortized work; state why discarded candidates cannot later improve an answer.

Nonnegative minimum permits empty when target≤0; signed shortest is always nonempty. Invalid fixed widths/positive-product domain reject. No answer versus valid empty must be stated per API.

[Lessons](README.md) · [Exercises](EXERCISES.md) · [Answers](SOLUTIONS.md)
