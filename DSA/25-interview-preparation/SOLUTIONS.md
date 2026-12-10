# Interview worked answers and rubric

Manual case studies; no new execution. Score each response0absent,1prompted,2mostly independent,3clear and independent.

## 1. pattern-recognition

Use a prior-value map for two-sum; prefix sums plus a monotonic deque for arbitrary signed shortest-at-least queries; ordinary prefix sums for immutable range sums. The classification follows missing information/monotonicity, not the phrase “array problem”.

Strong evidence: “Contiguous” narrows possibilities to windows/prefixes but does not prove sliding-window monotonicity. Pair lookup suggests complements only when an earlier value can be summarized without losing required multiplicity or indices. State exactly what a candidate data structure retains and why discarded history cannot affect future answers.

Cost/measurement: The pair baseline is O(n²); expected-map lookup is O(n) time/O(n) memory. A correct window can be O(n), but an incorrectly assumed window has no valid complexity/correctness claim.

## 2. constraints

Expected-map pair lookup or sorting is feasible in operation count; full2^40 enumeration is usually too large but MITM uses two2^20 collections. Cast/widen before adding MAX+MAX, giving4294967294.

Strong evidence: Estimate the largest loop product and output size. For n=200000, n² is about4·10^10 pair visits; n log2 n is about3.6·10^6 comparisons. Java boxed objects and adjacency containers may dominate nominal element counts. Compute intermediate numeric bounds before choosing int or long.

Cost/measurement: Include bit complexity for BigInteger and output complexity for enumeration. Avoid unsupported timing thresholds such as “10^8 operations always pass”.

## 3. clarifying

Ask whether put(existing) updates recency, whether get refreshes recency, and how absence/zero capacity behave. Then specify integer values can include−1; OptionalInt distinguishes missing from data.

Strong evidence: Questions should resolve divergent implementations. For two-sum, “Can one position be reused?” distinguishes querying a prior map from looking up a map containing the current item. “Any pair or lexicographically first pair?” changes which witness must be retained and whether an early return is valid.

Cost/measurement: Clarification takes minutes rather than a data-size complexity term, but prevents solving the wrong problem. Keep runtime analysis tied to the agreed output.

## 4. brute-force

Pairs(0,1),(0,2),(1,2) sum5,3,6. The valid nonadjacent pair(0,2) proves adjacent-only scanning incomplete. A baseline’s enumeration proof is more useful than its brevity.

Strong evidence: For distinct-index pair sum, enumerate0≤i<j<n and compare mathematical sums in long. Every valid unordered position pair occurs exactly once. Using i≤j would admit self-reuse; iterating only adjacent items would miss candidates.

Cost/measurement: n(n−1)/2 candidate checks: Θ(n²) worst case, O(1) auxiliary space and O(1) output. A first-hit best case can be O(1), but worst-case remains quadratic.

## 5. bottlenecks

There are n(n−1)/2 requested pairs, so Ω(n²) output time is unavoidable. A hash map may reduce search overhead but cannot make explicit enumeration linear.

Strong evidence: Two-sum repeatedly searches for target−a[j]. A prior-value dictionary replaces the repeated scan. For static range sums, summing the same overlapping prefixes repeatedly suggests a prefix array. For dynamic sums, a static prefix array trades query speed for expensive rebuilds.

Cost/measurement: Expected O(n) map build/scan versus Θ(n²) baseline. Prefix preprocessing O(n), query O(1); online updates change the tradeoff.

## 6. optimization

On [3] target6, insertion creates3→0 and the same iteration retrieves0, reusing its own position. Querying before insertion makes every stored index strictly earlier.

Strong evidence: Before scanning position j in two-sum, the map contains the first index of every distinct value in[0,j). Lookup finds a valid earlier partner; absence proves no valid pair ending at j exists. Inserting afterward extends the invariant. Exhausting j proves absence globally.

Cost/measurement: Expected O(n) time/O(n) map entries; a generic hash-map expectation is not a worst-case constant lookup theorem. Sorting alternative O(n log n).

## 7. explaining

Cover complete baseline pair enumeration, repeated complement search, prior-map invariant, lookup-before-insert, exhaustion argument and expected complexity. A diagram of map contents at the second3 demonstrates distinctness.

Strong evidence: A claim such as “hashing makes it faster” lacks a correctness link. Explain what the map contains before each step and why an early return uses two distinct indices. State uncertainty as a hypothesis and resolve it with a counterexample or proof.

Cost/measurement: Explain expected O(n) time and O(n) auxiliary space in one sentence, then note any output/stack costs separately.

## 8. clean-java

Use Integer.compare(a,b). For a cache admitting−1values, use OptionalInt or an explicit found flag rather than a colliding sentinel. Snapshot with new LinkedHashMap<>(live) before making it unmodifiable.

Strong evidence: Readability serves the invariant. Naming the scan index right and the stored index left exposes order; Optional<Pair> exposes absence. A long subtraction must occur before narrowing. A cache snapshot must copy before wrapping to avoid leaking live mutable state.

Cost/measurement: Boxing increases memory constants; Map<Long,Integer> stores objects beyond the logical O(n) count. Returning a copied snapshot costs O(n) even when get/put are expected O(1).

## 9. without-ide

Capacity2: put1,put2 gives recency[1,2]; get1 gives[2,1]; put3 evicts2 and gives[1,3]. This is a manual derivation, not a runtime log.

Strong evidence: A manual walkthrough should check invariant transitions and language/interface hazards separately. It can reveal bugs but does not replace a compiler or establish a test pass. Maintain an explicit table of line/iteration, state before, operation and state after.

Cost/measurement: Manual tracing of k iterations costs O(k) attention; it is evidence about those chosen states, not a proof that every input works. Use a correctness argument for all inputs.

## 10. edge-cases

Pair cases: empty, singleton self-pair candidate, duplicates yielding a valid pair, absent pair, negative values, extreme sum. Cache cases: zero capacity, overwrite existing key refreshing recency, and access changing the eventual eviction.

Strong evidence: An edge case is valuable when it exercises a distinct branch or proof boundary. Empty input checks initialization/absence, duplicates check multiplicity and insertion order, extremes check arithmetic width, and invalid topology checks whether a tree algorithm’s acyclic premise holds.

Cost/measurement: A small representative edge set improves reasoning efficiency, but exhaustive correctness still needs an invariant/proof. Numeric and topology checks can add O(n) preprocessing if explicitly implemented.

## 11. complexity

There are2^n leaves, each emitting up to n copied elements. The current path/stack is O(n), but output/work is Θ(n2^n). Stack depth measures simultaneous frames, not total recursive calls.

Strong evidence: A nested loop may be linear when pointers only move forward, or quadratic when each inner loop restarts. A deque pop loop is charged to prior pushes. Enumerating subsets is exponential even when recursion depth is only n. Arbitrary-precision operations are not constant-cost at unbounded widths.

Cost/measurement: Expected averages over randomness/distribution; amortized averages over an operation sequence; worst case bounds every legal input/operation. These quantifiers are different.

## 12. online-assessment

One reasonable allocation is8minutes triage,22on the first,30on the second,20on the third and10review. Stop based on evidence of solvability and task weights; estimates are planning inputs, not guarantees.

Strong evidence: Expected score depends on solved correctness and remaining time, not the prestige of the hardest question. Triage using contract clarity, likely pattern and implementation risk. An incomplete complex solution can be worse than a complete simpler one, but never misrepresent a heuristic as exact.

Cost/measurement: Budget includes parsing O(input size), algorithm, output formatting and any repeated test cases. Efficient math cannot compensate for reading the wrong input contract.

## 13. timed-practice

Preserve the correct reasoning, record the10-minute overrun, identify the slow phase and choose a targeted drill. Do not mark a faster future attempt successful merely because it repeats memorized code without explaining the invariant.

Strong evidence: A useful timer separates comprehension, approach, coding and review. If most time is lost choosing state, another syntax drill will not fix it. Reattempt after spacing and require an independent invariant explanation before viewing an old solution.

Cost/measurement: Compare time breakdowns on similar difficulty/pattern problems; raw solve times across unrelated tasks are not interchangeable performance metrics.

## 14. mock-interviews

Approach understanding may earn partial credit, but implementation/edge dimensions lose credit because [3],6 returns an invalid self-pair. Debrief the invariant and require a corrected independent trace.

Strong evidence: Score each dimension0–3:0absent,1heavy prompting,2mostly independent,3clear independent reasoning. Dimensions: requirements, baseline/optimization, proof, Java correctness, edge reasoning, complexity and collaboration. Score evidence separately; total is a learning aid, not a company hiring prediction.

Cost/measurement: Rubric total0–21; track trends per dimension across sessions. A score is not an algorithmic performance guarantee.

## 15. mixed-patterns

In-place same-layer relaxation can chain multiple newly relaxed edges and exceed the edge budget. A previous/next row enforces that every transition consumes exactly one allowed layer.

Strong evidence: For substring segmentation, a trie enumerates dictionary prefixes while DP records which text positions are reachable. For a graph path with a stop bound, vertex alone is insufficient: remaining edges is part of the state. For top-k frequencies, hashing counts and a heap selects; neither alone solves both tasks.

Cost/measurement: Word-break bounds depend on explored trie prefixes/output and DP positions; top-k count+heap is expected O(n+d log k), d distinct values, with O(d+k) storage. State layered dimensions explicitly.

## 16. data-structure-design

A plain map records no access order. Scanning timestamps costs O(capacity) per eviction; maintaining a linked recency order provides O(1) endpoint eviction and node movement.

Strong evidence: An access-order LinkedHashMap simultaneously maintains key lookup and least-to-most-recent iteration. Successful get and put update recency. If size exceeds capacity, remove the first key. Invariant: exactly the most recently used at-most-capacity keys remain, ordered by last successful access/update.

Cost/measurement: Expected O(1) get/put under ordinary hash assumptions; O(capacity) live entries. Snapshot O(capacity) time/space. No concurrency or bounded-latency guarantee.

## 17. debugging

The subtraction overflows toMIN, reversing the order. Integer.compare(a,b) compares without arithmetic overflow. A one-input special case is not a valid general repair.

Strong evidence: Buggy pair pseudocode inserts current value before looking up its complement. Its map invariant becomes “indices≤j”, permitting self-reuse. The smallest counterexample is[3],target6. Fix lookup order, then reason through a valid duplicate pair to ensure the correction does not reject distinct equal values.

Cost/measurement: Debugging a trace costs proportional to the traced operations; finding a minimal failing input systematically is separate work. Preserve original problem constraints while shrinking.

## 18. collaboration

State the implemented approach and invariant, the one example manually traced, the unreviewed boundaries and the next review step. Do not say tests passed or all requirements were checked.

Strong evidence: An interviewer needs evidence of decision quality. Explain why a change is warranted by a counterexample or new constraint. If stuck, state the specific missing property and work from a correct baseline. Accept a useful hint while explaining how it changes the state/invariant.

Cost/measurement: Collaboration is evaluated by observable behavior, not runtime notation. Technical claims must still include accurate bounds and qualifications.
