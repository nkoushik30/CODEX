# Open addressing: linear, quadratic and double probing

## A — Collisions stay in the array

Open addressing gives each key a deterministic probe sequence. Lookup must follow the same sequence insertion used. Slots have three states: never used, live, tombstone. A tombstone preserves the search route after deletion. No int key/value is reserved as a sentinel.

Our capacity m is a power of two. Linear probes use h+i; quadratic probes use h+i(i+1)/2 (triangular increments); double hashing uses h+i*s with odd s. These are specific full-coverage choices, not a claim that every quadratic formula visits every slot. All indices are reduced modulo m with a mask.

## B — Invariants and proof

A live key appears once, on its probe route before any never-used slot. A search may stop at a never-used slot because insertion would have used it or an earlier tombstone; a tombstone cannot justify stopping. Put first searches for an existing key, so encountering an earlier tombstone never creates a duplicate. Absent insertion remembers the first tombstone and uses it once absence has been established. Deletion changes live to tombstone, preserving routes.

Linear step1 visits all m slots. An odd double-hash step is coprime to2^k, so repeated addition has period m. Triangular offsets are also a permutation modulo2^k: equal offsets for distinct i,j in0..m−1 would require (i−j)(i+j+1) divisible by2m. The factors have opposite parity. The even factor would need to contain2m, but its absolute magnitude is strictly smaller than2m, impossible. Thus each route visits every slot before repeating. Every search is still bounded to m probes.

## C — Probe picture

```text
m8, home0:
linear offsets:     0 1 2 3 4 5 6 7
triangular offsets: 0 1 3 6 2 7 5 4
double step3:       0 3 6 1 4 7 2 5
slot states: NEVER / LIVE / TOMBSTONE
```

## D — Steps and load policies

Find an existing key first. For an absent insertion, grow if the next live count exceeds m/2; otherwise rebuild at the same capacity if next occupied count (live+tombstones) exceeds3m/4. Rebuild inserts only live entries, resetting tombstones. Then follow the route and insert into the first available tombstone/never-used position. Remove marks tombstone and decrements only live size.

Separate thresholds matter: cleaning whenever occupied crosses the same live threshold could force an O(m) cleanup on every delete/new-insert near that threshold. The1/4-capacity gap leaves enough slack to amortize cleanups under the stated distribution model. No automatic shrinking is implemented.

## E — Java

[HashTables.java](../examples/HashTables.java), `OpenAddressed` and `Probing`, implements all variants. It generates quadratic increments1,2,3,... instead of multiplying i², and derives an odd secondary step from rotated spread bits. This deterministic mixing does not guarantee randomized hashing. [Tests](../tests/HashTableChecks.java) check every route for powers4..512 and compare each strategy with HashMap over collision-heavy mixed operations.

## F — Two dry runs per strategy

Linear normal m8: put0→slot0, put8→slot1 (home0 occupied), put16→slot2. Get16 checks0,1,2. Tricky: remove0 leaves tombstone0; get8 must continue0→1 and succeed. Updating8 must replace slot1 rather than insert a duplicate into tombstone0.

Quadratic normal m8: keys0,8,16 share home0 and use offsets0,1,3, landing at0,1,3. Tricky remove8 leaves tombstone1; get16 follows0,1,3 and succeeds; put24 can reuse1 after confirming24 absent. Using i² instead would yield offsets0,1,4,1,... and fail full coverage for this capacity.

Double normal m8: keys0,8,16 all have secondary step1 under the actual low-key spread/rotation formula and land0,1,2. This shows double hashing does not automatically disperse every colliding input. Tricky keys0 and131074 both have home0: spread131074=131072, rotated value2, step3, so the second key follows0→3 and lands3. Removing0 must still allow lookup of131074 at3. Generic step2 with m8 would visit only0,2,4,6; requiring odd step prevents that unreachable-slot failure.

Empty lookup stops at the first never-used slot; all negative/extreme keys work through bit spreading and exact equality. Every variant bounds its loop even if state invariants were damaged.

## G — Approaches and clustering

Linear probing has primary clustering: contiguous runs attract more insertions. Quadratic probing separates colliding runs but keys with the same home still share a route (secondary clustering). Double hashing varies the route, subject to a suitable second hash and coprime step. Chaining avoids tombstones but allocates nodes. Linear deletion can instead repair/reinsert a cluster, as the referenced Princeton implementation does; that deletion strategy is not interchangeable with simply clearing a slot.

## H — Complexity

Under suitable well-distributed hashing and bounded live/used loads, expected amortized operations are O(1), excluding outputs. An individual growth/cleanup costs expected O(m); a search or insertion can scan O(m) slots worst-case. Rebuilding by repeated insertion can take O(m²) worst-case under severe collisions, so no deterministic O(1) guarantee is claimed. Arrays use O(m) space; rehash temporarily retains old/new arrays. The full-coverage proof ensures reachability/termination, not good average probe length.

## I — Recognition

Fixed-width key/value tables, memory locality and low allocation overhead suggest open addressing. Frequent deletions require a tombstone/repair policy and occupied-load accounting. Ordered scans/range queries require a different structure.

## J — Mistakes

Never clear a deleted slot to never-used, stop at tombstones, reuse a tombstone before checking for an existing key, assume arbitrary i² coverage, or choose an even step for a power-of-two table. Rehash must discard tombstones. Count live and occupied separately.

## K — Practice

[706. Design HashMap](https://leetcode.com/problems/design-hashmap/), [705. Design HashSet](https://leetcode.com/problems/design-hashset/) (both reported Easy), plus original deletion/probe exercises below. Official metadata/access unverified; Recommended,30 minutes each; Not Started. A direct-address solution under a bounded judge domain does not demonstrate probing.

## L — Worked deletion bug

With linear m8 insert0→A and8→B at slots0,1. If delete0 sets slot0 never-used, get8 stops there and falsely reports missing. A tombstone means “a route may pass through here,” so lookup continues to1 and finds B. The same logical failure applies to quadratic/double routes; only the next-slot formula differs.

## M — Exercises

1. Run mixed put/get/remove against a reference map for every strategy; include update behind a tombstone.
2. Verify probe permutations and construct the even-step/i² counterexamples above. Explain why distinct live/occupied thresholds avoid cleanup churn.

[Answers](../SOLUTIONS.md).

## N — Interview checks

**Why tombstones?** Preserve unsuccessful-search stopping conditions. **Does full coverage mean fast?** No. **Why odd step?** Coprime to power-of-two capacity. **Why can rehash be quadratic?** Reinserted colliding keys can each probe a growing run. **Why track used?** Deleted slots still lengthen searches.

## O — Revision and sources

Trace all three routes and the deletion bug; prove their coverage separately from expected cost. Retrieved2026-12-09: Princeton LinearProbingHashST, which repairs clusters rather than using our tombstone policy. [Pinned source receipt](../../research/source-checks.json). Triangular and coprime proofs above explain the precise independently authored variants.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [1. Two Sum](https://leetcode.com/problems/two-sum/) | Easy | Array, Hash Table | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#1) | Not Started |
| [15. 3Sum](https://leetcode.com/problems/3sum/) | Medium | Array, Two Pointers, Sorting | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#15) | Not Started |
| [49. Group Anagrams](https://leetcode.com/problems/group-anagrams/) | Medium | Array, Hash Table, String, Sorting | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#49) | Not Started |

[Previous lesson](../01-tables-chaining/README.md) · [Next lesson](../03-java-keys-order/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
