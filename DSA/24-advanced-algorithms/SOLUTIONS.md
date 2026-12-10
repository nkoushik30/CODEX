# Advanced algorithm worked answers

Manual derivations; new code unexecuted.

## 1. sweep-line

[1,4) and [3,6): active gaps [1,3),[3,4),[4,6) have lengths2+1+2=5. [1,2) and [2,3) cover length2 despite touching. Boundary: no intervals or only [5,5) give0. [MIN,MAX) has exact length18446744073709551615, which does not fit signed long.

Reason: Between consecutive distinct event coordinates the active count is constant. That entire gap belongs to the union iff the count is positive. Add the gap using the old active count, then apply all starts/ends at the current coordinate. Every possible covered point lies in exactly one such gap; endpoints have zero measure. Grouping same-coordinate deltas prevents arbitrary event ordering from changing the interval count.

Cost: O(n log n) event building, O(n) iteration/storage, plus bounded BigInteger costs for coordinate differences.

Failure analysis: Do not subtract extreme long endpoints before widening. Do not add length after applying the next coordinate’s event. Maximum overlap and union length use different accumulators.

## 2. meet-in-middle

[1,2,3], target3 has subsets {1,2} and {3}, so2. [0,0], target0 has4 indexed subsets, not1 distinct sum. Boundary: empty input has1 subset for target0 and0 otherwise. Negative values are supported within the numeric contract; [−1,1] target0 has empty and full subsets, answer2.

Reason: Every original subset decomposes uniquely into its selected left-half and right-half items. Generate every half-subset sum once. For a left sum x, every right sum target−x produces exactly one original subset. Binary lower/upper bounds count all equal right sums, preserving multiplicity. The unique decomposition proves both completeness and no duplicate counting.

Cost: O(2^(n/2) log(2^(n/2))) time and O(2^(n/2)) memory. Materialized arrays dominate; n=40 means roughly one million sums per side.

Failure analysis: Do not deduplicate half sums when counting indexed subsets. Preserve empty choices and negative possibilities. Avoid int for the subset count.

## 3. monotonic-optimization

Next-greater indices for [2,1,2,4,3] are[3,2,3,−1,−1]. Window max for [1,3,−1,−3,5,3,6,7],k3 is[3,3,5,5,6,7]. Boundary: equal [2,2] has no strictly greater neighbor; histogram [2,2] area4. Window k1 returns every value and k=n returns one maximum; empty windows reject.

Reason: A popped candidate is dominated: for a right-neighbor stack, the current closer candidate is at least as useful for every earlier query. For a maximum deque, a newer value at least as large expires later and therefore dominates an older smaller/equal value. Removing expired indices from the front maintains membership in the window. Each index is inserted once and removed at most once from each relevant end, proving linear aggregate work despite nested loops.

Cost: O(n) time and O(n) stack space; fixed-window deque O(n) time/O(k) live candidates, besides output. Histogram time is O(n) with long area products.

Failure analysis: Do not store values alone when expiration or distances need indices. Distinguish strict from nonstrict comparisons. Negative sums break ordinary two-pointer monotonicity; prefix/deque methods use a different invariant.

## 4. offline-queries

[1,2,1,3] at r3 has marks at1 and2; [0,3) counts2. At r4 mark3 joins, so [1,4) counts3. Boundary: [2,2) is0 even if many marks exist elsewhere. Repeated [7,7,7] gives1 for every nonempty range. Empty input supports only empty queries.

Reason: After processing prefix [0,r), exactly one Fenwick mark exists per distinct value, at its last occurrence before r. A value occurs in [l,r) iff that marked position is≥l. Therefore the range sum of marks equals the number of distinct values in the query. Sorting by r allows adding each array element once; storing original IDs reverses only the processing permutation.

Cost: O(q log q+(n+q)log n) time, O(n+q) storage under expected HashMap lookup. Each position triggers at most one removal and one insertion.

Failure analysis: Do not leave marks at every duplicate occurrence. Do not answer a query before advancing to its right endpoint or emit answers in sorted processing order. Online updates invalidate this static sweep.

## 5. tree-indexing

On root0 with children1,2 and children3,4 below1: LCA(3,4)=1, LCA(3,2)=0, distance(3,2)=3; kthAncestor(3,2)=0. With left-first Euler order0,1,3,4,2, subtree1 is[1,4). Boundary: kthAncestor(v,0)=v; beyond-root returns empty despite internal root self-links; LCA(v,v)=v; an outside node rejects.

Reason: up[j][v] is the 2^j-th ancestor, with the root’s internal ancestor fixed at itself. The recurrence up[j][v]=up[j−1][up[j−1][v]] composes two equal jumps. To find LCA, equalize depths; if vertices differ, jump both by the largest powers that keep ancestors distinct, then their parents coincide at the lowest common ancestor. A DFS assigns each subtree a contiguous half-open [tin,tout) interval, so ancestry is interval containment.

Cost: O(n log n) preprocessing/storage, O(log n) ancestor/LCA/distance and O(1) ancestry checks. Iterative topology/timestamp traversal uses O(n) work storage. Some other TreeIndex methods, such as distance-layer BFS, remain O(n) per call.

Failure analysis: Do not conflate node values with identity, preorder intervals with the repeated-vertex Euler RMQ sequence, or root self-links with valid unbounded ancestors. Snapshot changes require rebuilding.

## 6. randomized-sampling

Controlled quickselect: [4,1,3,3,2], rank2, pivot3 partitions to lower{1,2}, equal{3,3}, upper{4}; answer3. Controlled shuffle: [1,2,3], choose j=1 at i2 then j=0 at i1, yielding[3,1,2]. Reservoir k2 over a,b,c: keep a,b, then controlled draw j=1 replaces b with c. Boundary: k0 returns empty while consuming the stream; k>stream length returns all seen items; empty/singleton shuffle is unchanged; quickselect rejects empty rank.

Reason: Quickselect’s three-way partition keeps values below, equal to and above the pivot; the rank determines which unresolved interval remains. Random pivots give expected constant-fraction progress, hence expected linear work. Fisher–Yates picks a uniform item for each final position from all remaining items; multiplying conditional probabilities yields1/n! per permutation. Reservoir induction: after t items every position has inclusion probability k/t. On item t+1, select it with probability k/(t+1), and replace each previous slot with probability1/(t+1), leaving each old item with probability(k/t)(1−1/(t+1))=k/(t+1). The stronger uniform k-subset induction follows the same replacement symmetry.

Cost: Quickselect expected O(n), worst O(n²), O(1) auxiliary storage; shuffle O(n)/O(1); reservoir O(N) stream traversal and O(min(k,N)) storage. Reservoir count overflow rejects beyond Long.MAX_VALUE positions.

Failure analysis: Never use randomInt()%bound, omit the inclusive i endpoint in shuffle, or assume a fixed seed protects against adversarial pivot patterns. Sample duplicate VALUES can still be distinct sampled positions. The traces specify controlled choices, not claimed seeded execution outputs.

## 7. string-matching

Normal text ababa, pattern aba has overlapping matches0 and2. KMP falls back to border a after the first match and continues. Text aaaa, pattern aa has matches0,1,2. Boundary: an absent pattern returns no matches; a pattern longer than text cannot match. Empty-pattern behavior follows each canonical method’s documented API and must be adapted explicitly before comparing methods.

Reason: KMP retains the longest matched prefix and follows prefix-function borders after mismatch, avoiding rescanning text. Z stores match lengths to a prefix and reuses a known matching interval. Rolling hash equality is only a candidate certificate; character verification makes results exact despite collisions. Aho failure links represent the longest proper suffix that remains a pattern prefix, allowing one text scan with output links.

Cost: KMP/Z O(n+m) time and O(m) or O(n+m) storage depending on construction. Aho O(total pattern length+text length+outputs) under fixed-alphabet transitions; map alphabets add lookup factors. Verified Rabin–Karp has no blanket worst-case linear guarantee.

Failure analysis: Do not reset KMP state to zero after every match if overlaps matter. A separator used in concatenated Z search must not collide with input or must be encoded outside its alphabet. Hash collisions require verification or an honest probabilistic claim.

## 8. advanced-graphs

Normal flow network s→a3,s→b2,a→b1,a→t2,b→t3 sends5, bounded by source cut capacity5. Matching edges L0-R0,L0-R1,L1-R0 has matching2 via L0-R1,L1-R0. Boundary: no s-to-t route has flow0; an empty matching has size0. Directed SCC {0,1} with edge1→2 condenses to two vertices and one arc, not one connected component.

Reason: SCC contracts mutual reachability into an acyclic condensation. Undirected low-link values identify when no back route bypasses a DFS edge; edge IDs matter for parallel edges. Hierholzer splices unused-edge cycles. Flow maintains capacity feasibility and conservation; absence of an augmenting path gives a cut certificate. Bipartite matching is unit-capacity flow and yields a minimum vertex-cover certificate. Consistent A* heuristics keep f-cost monotone; Held–Karp stores visited-mask and endpoint because a path cost alone loses future feasibility.

Cost: SCC/bridges/Euler are O(V+E) with appropriate adjacency. Edmonds–Karp is O(VE²); general Dinic O(V²E), with tighter special cases. Held–Karp O(2^n n²) time/O(2^n n) storage. Canonical implementations add exact arithmetic, output and budget costs.

Failure analysis: Do not use undirected bridges on directed edges, Euler degree rules for Hamiltonian cycles, Dijkstra/A* with negative edges, or a nonadmissible heuristic as a proof of optimality. Distinguish path and cycle closure in TSP.

## 9. divide-conquer-dp

Normal [1,2,3],g2: split after1 costs1+25=26; after2 costs9+9=18, so18. For [1,1,1,1],g2, splits give10,8,10, so8. Boundary: g=n gives sum of individual squares; g1 gives total²; empty with g0 gives0. Negative weights reject because the Monge argument above needs nonnegative outer sums.

Reason: Let C(l,r)=(prefix[r]−prefix[l])². For a≤b≤c≤d write disjoint nonnegative sums x,y,z. C(a,d)+C(b,c)−C(a,c)−C(b,d)=2xz≥0, the Monge quadrangle inequality. Adding the previous DP row to each candidate split preserves Monge comparisons. An exchange argument shows that consistently chosen smallest minimizing splits are nondecreasing with destination index: crossing strict optima would contradict the inequality. Hence solving the midpoint restricts the left/right candidate ranges.

Cost: O(g n log n) time with O(1) cost evaluation and O(n) row/prefix storage; recursion O(log n). The source returns cost only, not reconstructed splits. All feasible costs fit total²≤1e18.

Failure analysis: Do not allow empty groups by including j=i. Do not compute a row from partially overwritten previous values. Negative costs, arbitrary penalties or different constraints require a new proof.

## 10. knuth

Normal [1,2,3]: merge1+2 at cost3, then3+3 at6, total9; the other order costs5+6=11. [1,1,1,1] merges two pairs at2 each then4, total8. Boundary: empty/singleton cost0; all zeros cost0 with smallest tied splits. Negative weights reject because monotone interval cost can fail.

Reason: The recurrence is dp[l][r]=W(l,r)+min over l≤k<r of dp[l][k]+dp[k+1][r]. For nonnegative additive W, interval inclusion is monotone and W satisfies the quadrangle inequality with equality. Knuth’s theorem then supplies opt[l][r−1]≤opt[l][r]≤opt[l+1][r] for consistent minimizer ties. The theorem follows by comparing neighboring optimal decompositions and exchanging crossing split choices under the quadrangle inequalities. These hypotheses are essential; arbitrary interval costs do not satisfy them.

Cost: O(n²) time and storage. For each fixed interval length, neighboring optimum bounds telescope, making total candidate work O(n) across that diagonal, rather than O(n²). Prefix preprocessing is O(n); implementation has no recursion.

Failure analysis: Do not use bounds before their smaller intervals are computed, allow split k=r, or substitute Huffman for ordered merging. A theorem’s hypotheses are part of the algorithm contract.

## 11. line-envelopes

Normal lines2x+1 and−x+5: at x0 minimum1; x1 minimum3; x2 minimum3; x3 minimum2. Add constant−2 and all these minima become−2. Boundary: no lines returns empty; equal slopes retain the lower intercept logically even if redundant nodes remain. One registered coordinate works. Extreme coefficients are exact, with corresponding BigInteger costs.

Reason: Two distinct linear functions cross at most once. At each Li Chao node retain the line that is lower at the midpoint. The displaced line can win only on one side; comparing left and midpoint signs identifies it. Recurse only there. Every potentially optimal line at x therefore remains either on x’s search path or dominated throughout that region. Query takes the minimum over its root-to-leaf path.

Cost: O(log X) line insertion/query visits for X registered coordinates, plus BigInteger multiply/compare costs. Coordinates sort in O(X log X). Tree nodes are at most O(X) in this finite-domain implementation (and at most one newly allocated node per insertion), excluding retained coefficient bit storage.

Failure analysis: Do not reverse min/max comparisons, assume slope monotonicity without checking, use floating intersections for exact integer decisions, or query x values absent from the compressed domain.

## 12. geometry

Square corners plus center(1,1) give hull[(0,0),(2,0),(2,2),(0,2)]. Diagonals intersect. Second normal set(0,0),(1,0),(2,0),(1,1) gives triangle[(0,0),(2,0),(1,1)]. Boundary: all-collinear returns extreme endpoints; duplicate/singleton/empty inputs preserve the declared policy. Segments touching at(2,0) intersect; disjoint collinear segments do not.

Reason: Sort points lexicographically and build lower/upper chains. If the newest triple turns right or is collinear, its middle point cannot be an extreme lower-chain vertex: replacing its two edges by the outer pair leaves that point on/above the candidate boundary. Repeated popping restores convex left turns. Upper construction is symmetric; both chains cover all extreme points. Each point can enter/leave each chain only once. For segments, opposite orientation signs give proper crossing, while collinear endpoint bounds cover every degenerate contact.

Cost: Hull O(n log n) sorting/O(n) chain storage/work. Each exact predicate is a constant count of BigInteger operations on coordinate-dependent widths. Intersection uses O(1) such operations and storage. No recursion is needed.

Failure analysis: Do not use a long cross product without proving headroom, drop collinear bounds checks, or assume keeping every boundary point works by changing one comparison alone. An orientation primitive does not solve polygon containment automatically.

## 13. fft

Normal [1,2]*[3,4] represents(1+2x)(3+4x)=3+10x+8x², so output approximates[3,10,8]. [1,−1]*[1,1] approximates[1,0,−1]. Boundary: empty input returns[]; singleton[2]*[3] gives approximately[6] with N1. Without padding, a degree2 product at N2 would wrap its x² coefficient into the constant term.

Reason: Evaluate polynomials at N roots of unity. Splitting even and odd coefficients gives A(w)=E(w²)+wO(w²) and A(−w)=E(w²)−wO(w²), the butterfly. The forward transform computes those evaluations; pointwise multiplication evaluates the product. The inverse transform uses opposite-sign roots and divides by N to recover coefficients. Padding prevents high-degree coefficients wrapping modulo x^N−1. Floating rounding perturbs every arithmetic step.

Cost: O(N log N) floating operations and O(N) memory across four real/imaginary arrays. Iterative transforms use O(1) additional stack. Error depends on coefficient magnitudes, N and implementation rounding; no universal exact-integer range is asserted.

Failure analysis: Do not omit inverse division, mix sign conventions inconsistently, pad only to max input length, or promise exact integer coefficients because a few examples round cleanly. Finite input is not a proof of finite/accurate intermediates.

## 14. ntt

Normal [1,2]*[3,4] gives exactly[3,10,8]. [−1,1]*[1,1] gives[p−1,0,1], representing−1+x². Boundary: empty convolution returns[]; singleton products reduce modulo p. A true integer coefficient p would return0, so one modulus does not recover arbitrary integer results.

Reason: Finite-field roots of order N replace complex roots. Because N divides p−1, root=3^((p−1)/N) exists with exact required order. Butterflies use field addition/multiplication. Inverse roots and N^(p−2) undo the transform because N is nonzero modulo p. The same evaluation/product/interpolation argument as FFT proves exact coefficients in the field; long products of residues fit because(p−1)²<Long.MAX_VALUE.

Cost: O(N log N) modular operations and O(N) memory. Modular exponentiation for stage roots adds O(log p) per stage, negligible relative to large butterfly work but still real. Fixed-modulus residue products safely use long.

Failure analysis: Do not use an arbitrary modulus/root pair, allow transform length beyond available root order, forget negative normalization, or interpret residues as unbounded integer coefficients. CRT needs explicit coefficient bounds and enough primes.

[Exercises](EXERCISES.md)
