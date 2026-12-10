# Majority voting and Misra–Gries candidate reduction

## A — Why cancellation helps

A strict majority occurs more than n/2 times. A frequency map finds it directly but stores every distinct value. Boyer–Moore keeps one candidate and a balance, using cancellation to discard pairs of different values. This works because a majority cannot be completely removed by pairing each occurrence with a different value: there are fewer nonmajority elements than majority occurrences.

A more general question asks for every value occurring more than n/k times. At most k−1 such values can exist, because k values each exceeding n/k would require more than n positions. Misra–Gries retains at most k−1 counters and cancels groups of k distinct values. It is candidate reduction followed by exact verification, not a guarantee that every surviving candidate meets the threshold.

Use voting for exact threshold questions when memory matters. A hash-map count remains simpler if arbitrary frequency queries or all counts are required. Preconditions: finite integer array, k≥2 for the generalized routine; empty arrays have no qualifying values. Negative values and duplicates are ordinary payloads.

## B — Invariants and proofs

### Boyer–Moore

Maintain a candidate and positive balance for the unpaired residual after cancelling unlike pairs in the processed prefix. On zero balance choose the current value as a new candidate; increment on equality, decrement otherwise. Removing one candidate occurrence and one different occurrence cannot eliminate an original strict majority. Thus if a strict majority exists, it is the final candidate. If no majority is guaranteed, count that candidate in a second pass and accept only if count>n/2. The invariant alone does not validate a candidate on arbitrary input.

### Misra–Gries

For a new value, increment its existing counter if present; otherwise add it if a slot remains. When k−1 different candidates already fill the map, the unseen value plus one count from each candidate form a group of k distinct occurrences; discard that group. A value occurring more than n/k times cannot lose all its occurrences because at most floor(n/k) groups can be discarded. All true heavy hitters survive, but survivors can have lower real frequency. Reset surviving counters and count them exactly in a second input pass, then filter using the strict threshold.

## C — Cancellation model

```text
majority threshold:   [A A B A C A A]
pair unlike values:      A/B   A/C
residual:             [A A A]       (A cannot vanish)

k=3 candidates:       {A:1, B:1} + incoming C
cancel distinct:     {A:0, B:0}, discard C -> no residual counters
```

Residual counters represent cancellation bookkeeping, not final true frequencies.

## D — Steps

For majority, scan candidate/balance, then verify count. For n/k, maintain the bounded candidate map with iterator-safe decrement/removal; reset counts, scan again, filter, then sort returned values for deterministic output. Never remove from a HashMap through an unrelated mutation while iterating its entries; the implementation uses the iterator's remove method.

## E — Complete Java

[ArrayFamilies.java](../examples/ArrayFamilies.java) implements `majority` returning OptionalInt and `frequentOverNByK` returning a sorted immutable list. A missing majority is distinct from a valid value0 or−1. `k<2` is rejected; k>n is allowed and returns every distinct value because the threshold floor(n/k) is0. [Generated checks](../tests/ArrayFamiliesChecks.java) compare both routines with direct full frequency maps.

Run `DSA_JAVA_HOME=/path/to/jdk17 bash DSA/scripts/verify.sh` from the repository root.

## F — Two dry runs per method

### Majority normal: `[2,2,1,1,1,2,2]`

| i | Value | Candidate after | Balance after | Decision |
|---:|---:|---:|---:|---|
| 0 | 2 | 2 | 1 | Choose new candidate |
| 1 | 2 | 2 | 2 | Match |
| 2 | 1 | 2 | 1 | Cancel unlike pair |
| 3 | 1 | 2 | 0 | Cancel residual |
| 4 | 1 | 1 | 1 | New candidate |
| 5 | 2 | 1 | 0 | Cancel |
| 6 | 2 | 2 | 1 | New candidate |

Verification finds four2s, and4>7/2, so return2.

### Majority tricky: `[1,2,3]`

Candidate/balance states are(1,1),(1,0),(3,1). The final candidate3 occurs once;1 is not greater than3/2=1, so return empty. Returning the candidate without verification would be wrong. Empty input returns empty too.

### Generalized normal: k3, `[1,2,3,1,2,1]`

| Value | Candidate map after | Why |
|---:|---|---|
| 1 | {1:1} | Free slot |
| 2 | {1:1,2:1} | Free slot |
| 3 | {} | Full map, cancel all three distinct values |
| 1 | {1:1} | Add |
| 2 | {1:1,2:1} | Add |
| 1 | {1:2,2:1} | Increment |

Exact frequencies are1→3 and2→2. Only1 exceeds6/3=2, so output `[1]`.

### Generalized boundary: k5, `[8,8]`

Only one candidate is created and incremented to2. Threshold2/5=0, so8 qualifies. Slots need not all be used. An empty array returns `[]`, and k1 is rejected rather than interpreting a nonsensical “one candidate less” structure.

## G — Approaches

All-pairs counting is O(n²) time/O(1) auxiliary space if each value's count is rescanned. A frequency map gives expected O(n) time and O(d) memory for d distinct values. Majority voting gives deterministic O(n) value-comparison work and O(1) extra space, including verification. Misra–Gries reduces retained candidates but needs a verification pass and map operations; it is useful when k is small relative to d.

## H — Complexity

Boyer–Moore: Θ(n) time in both passes, O(1) workspace. Generalized: expected O(n) candidate/verification table operations plus O(m log m) sorting for m returned values≤min(n,k−1). A cancellation event performs k−1 decrements but consumes a group of k occurrences; at most O(n/k) such events occur when the map reaches that size. This accounts for the nested decrement loop amortized over the scan. Storage is O(min(n,k)) candidates/output. Expected hash costs assume suitable hashing; no worst-case constant hashing guarantee is claimed.

## I — Recognition

A strict frequency threshold with a small number of possible answers suggests voting. If the input is a one-pass stream and cannot be revisited, exact verification requires retaining more information or accepting a different approximate/guaranteed-majority contract. The local algorithms assume the array can be scanned again.

## J — Mistakes

Balance is not frequency. A final candidate is not necessarily a majority. `>=n/k` is wrong when the question says “more than.” Duplicates belong to the same counter; array indices do not. A sentinel such as−1 cannot safely represent missing if negative values are permitted. For generalized voting, decrement every current candidate and discard the incoming unseen occurrence on a full-map cancellation; do not immediately insert it as though it survived the group.

## K — Practice

| Candidate official link | Reported difficulty* | Pattern | Priority | Time | Status |
|---|---|---|---|---|---|
| [169. Majority Element](https://leetcode.com/problems/majority-element/) | Easy | Single candidate | Must Do | 20 min | Not Started |
| [229. Majority Element II](https://leetcode.com/problems/majority-element-ii/) | Medium | Two candidates for n/3 | Recommended | 35 min | Not Started |

*Official metadata/access is unverified; see [the central dataset](../../problems.json). The k-generalized original exercise below broadens the two-candidate case without forcing unrelated problems into the list.

## L — Worked task

Candidate [229. Majority Element II](https://leetcode.com/problems/majority-element-ii/) has the local task summary: return all values appearing more than n/3 times in `[1,2,3,1,2,1]`. A full map proves the answer is1. The cancellation table in F reduces retained counters to1 and2, then verification removes2. This separates the proof that no true answer is discarded from the proof that every returned candidate really qualifies. The runnable method returns the sorted one-element list.

## M — Exercises

1. Implement the strict-majority candidate/verification routine and test `[1,2,3]` and `[2,2,1]`.
2. Implement the k-generalized routine and compare with full frequency maps for k2..12, including empty input and k>n.

Separate worked answers and oracle reasoning are in [SOLUTIONS.md](../SOLUTIONS.md).

## N — Interview questions

**Why verification?** Candidate survival is necessary, not sufficient. **Why at most k−1 answers?** Summing k frequencies each>n/k exceeds n. **Can it work on negative values?** Values are only compared/hashed; their signs do not matter. **Follow-up:** distinguish approximate streaming frequency summaries from exact two-pass answers.

## O — Revision

Remember unlike-pair/group cancellation, strict thresholds and the second pass. Five checks: prove majority survival, produce a false surviving candidate, trace full-map cancellation, account for decrement-loop cost, and state what changes for a non-replayable stream.

References: [Princeton Algorithms resources](https://algs4.cs.princeton.edu/) are a reference target; direct article retrieval not yet verified. [Research status](../../REFERENCES.md). Java and explanations are original.

[Previous: partition/selection](../03-partition-selection/README.md) · [Chapter home](../README.md) · [Main handbook](../../README.md) · [Next: subarray extrema](../05-subarray-extrema/README.md) · [Practice](../PROBLEMS.md)

[Self-contained judge wrappers](../leetcode-solutions/README.md) are compiled in isolation. Official current constraints and online acceptance remain unverified.

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [57. Insert Interval](https://leetcode.com/problems/insert-interval/) | Medium | Array | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#57) | Not Started |
| [994. Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) | Medium | Breadth-First Search, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#994) | Not Started |
| [417. Pacific Atlantic Water Flow](https://leetcode.com/problems/pacific-atlantic-water-flow/) | Medium | Depth-First Search, Breadth-First Search, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#417) | Not Started |

[Previous lesson](../03-partition-selection/README.md) · [Next lesson](../05-subarray-extrema/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
