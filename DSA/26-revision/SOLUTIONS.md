# Revision worked answers

Manual derivations; new templates unexecuted.

## 1. algorithm-cheats

A prior map retains earlier complements; prefix sums retain cumulative addition so ranges subtract; BFS layers retain minimum edge count under unit costs. Removing the corresponding hypothesis requires another argument.

Examples: Two-sum[3,3],6 uses a prior map and returns(0,1). Window max[1,3,2],k2 gives[3,3]. Boundary:[3],6 is absent; a negative-weight graph invalidates Dijkstra even if a small example appears to work.

Reason: Choose a candidate by its precondition, then derive the invariant before copying a template. A cheat sheet compresses a proof you already understand; it does not establish a new problem’s correctness.

## 2. java-collections

BFS uses ArrayDeque plus visited state. Ordered bag uses TreeMap<Key,count>. LRU needs lookup plus recency, either access-order LinkedHashMap or HashMap+doubly linked nodes. A PriorityQueue iterator cannot substitute for sorted traversal.

Examples: Heap offers3,1,2 then successive polls return1,2,3, while its iterator is not sorted. TreeMap bag{1:1,4:2} has total3 and distinct2. Boundary:ArrayDeque rejects null; poll on empty returns null while remove throws. A null-value map cannot distinguish absence with get alone.

Reason: Pick the collection by required operations and ownership. Mutating a hash key’s equality fields after insertion can make it unreachable. Comparator return0 defines key equivalence in ordered sets, even when equals disagrees. Boxed arrays/collections have object overhead.

## 3. complexity-tables

Every index is pushed once and popped at most once, so total stack operations are O(n). Subsets have2^n results with average n/2members, giving Θ(n2^n)copied output; only one O(n)path exists at a time.

Examples: Two pointers moving only forward take at most2n endpoint moves, not n². Two independent nested loops each spanning n do take n². Boundary: O(n)subset recursion depth coexists with exponential work/output. A best-case early return does not change worst-case scan cost.

Reason: Count total transitions, maximum simultaneously live state and emitted output separately. Expected bounds average over a stated randomness/distribution model; amortized bounds cover sequences; worst-case bounds every legal instance. BigInteger operations include operand bit widths.

## 4. pattern-table

Equal-sum counting uses prefix frequencies: earlier prefix=current−K. Shortest signed threshold uses ordered/dominance prefix reasoning such as a monotonic deque. Both use prefixes, but their stored summaries and objectives differ.

Examples: Positive[2,3,1],target5 admits shrinking windows; signed[2,−1,2],target3 requires a different threshold argument. Sorted[1,2,2,4] admits lower-bound search. Boundary: an arbitrary nonmonotone predicate cannot be binary-searched merely because its parameter is numeric.

Reason: An observed word is a clue, not a proof. Write a counterexample to the candidate technique before committing. Retain enough boundary state to distinguish futures: a graph DP with an edge budget needs both vertex and budget.

## 5. graph-selection

Use0–1BFS, topological relaxation and MST/forest respectively. Dijkstra is unnecessary for0/1weights and invalid with negative edges; shortest paths solve a different objective from spanning-tree total weight.

Examples: Edges0→1cost2,0→2cost5,1→2cost1 give distance0→2=3 under Dijkstra. Unweighted0–1–2 gives BFS distance2. Boundary: unreachable returns the canonical method’s absent state; introducing2→1cost−4 creates a reachable negative cycle and invalidates finite shortest-distance reasoning.

Reason: First specify directedness, weightedness and objective. A shortest-path tree need not minimize total tree weight. Negative cycles affect only queries that can reach and leave them appropriately; do not label every graph distance undefined because one disconnected negative cycle exists.

## 6. dp-states

Future edge costs depend on the current endpoint, so mask alone loses necessary information. Downward capacity order reads values before the current item’s update, preserving single use; upward order permits unbounded reuse. Consult the canonical knapsack lesson for zero-weight policy.

Examples: House robber[2,7,9,3,1] uses max(skip,take), answer12. Two-text LCS(ab,ac) is1 with zero empty-prefix row/column. Boundary: zero capacity may still permit zero-weight items under some knapsack contracts; initialization must match feasibility. In-place ascending0/1capacity updates can reuse an item illegally.

Reason: A state is sufficient when two histories with the same state have identical feasible future choices and incremental objective. Define meaning, domains, transition, base and evaluation order before coding. Optimize storage only after identifying which previous layer every transition reads.

## 7. binary-search

For first value>target, move l when a[m]≤target and otherwise r=m. After lower bound p, presence means p<n && a[p]==target. Never dereference a[n]. O(log n)time/O(1)auxiliary space.

Examples: [1,2,2,4],target2: (l,r)=(0,4)→(0,2)→(0,1)→(1,1), answer1. Target3: (0,4)→(3,4)→(3,3), answer3. Boundary: empty gives0; below minimum gives0; above maximum gives n. Equality moves r, preserving the first duplicate.

Reason: Invariant: every index<l has value<target; every index≥r has value≥target. Sorted order lets a midpoint discard a whole side. The half-open unknown interval[l,r) strictly shrinks. At l=r the partition point is unique. This returns insertion position, not necessarily a present match.

## 8. sliding-window

At right3 sum8 shrinks once to6, best4. At right4 sum10 shrinks through7to6, best3. At right5 sum9 shrinks through7to3, best2. Removing a negative value could increase a sum and invalidate the nonnegative stopping argument. O(n)time/O(1)extra.

Examples: [2,3,1,2,4,3],target7 obtains length2 from[4,3]. [1,1,1],target2 obtains2. Boundary: empty or total below target returns0. Values0are allowed; target≤0rejects in the supplied template. Negative values reject because a different shortest-signed method is required.

Reason: The current sum represents exactly[left,right]. Nonnegative values ensure every shrinking step removes a nonnegative amount; once the window fails the threshold, further shrinking cannot restore it. Every endpoint moves forward at most n times. Frequency-constrained windows use their own validity predicate and counts, not this sum proof.

## 9. tree-traversals

A stack pops the most recently pushed item, so right would run first. Push right then left to visit left first. Traversals take O(n)time; output O(n), explicit stack O(height) for preorder/inorder, while the reversing postorder method stores O(n)output before reversing.

Examples: For root2,left1,right3: preorder[2,1,3],inorder[1,2,3],postorder[1,3,2]. For root1 with right2: preorder[1,2],inorder[1,2],postorder[2,1]. Boundary:null root yields empty lists; a deep chain uses explicit stacks instead of JVM recursive frames.

Reason: An explicit stack represents suspended recursive work. Preorder’s LIFO push order ensures left is visited first. Inorder saves each ancestor until its left subtree finishes. Reversing root-right-left produces left-right-root when the topology is a proper tree. Shared children/cycles violate these templates’ contract.

## 10. backtracking

Adding path directly aliases a single mutable list, so later edits change previous answers. Missing undo contaminates sibling branches and violates the prefix-choice invariant. Worst-case copied output Θ(n2^n), recursion/path O(n).

Examples: [1,2] with exclude-first order emits[],[2],[1],[1,2]. [1,1] emits four indexed subsets, including two equal-valued[1]lists. Boundary: empty input emits one empty subset, not no subsets. Source caps n20to acknowledge exponential materialization.

Reason: Before recursion at index at, path contains exactly the selected items among earlier indices. Both choices cover every indexed subset once; restoring the path makes the sibling branch independent. Copying at leaves prevents every result from aliasing the same mutable path. Duplicate values are distinct indexed choices unless explicit deduplication is required.

## 11. trie-template

Results are2,3,0. Prefix count measures all word occurrences below/at the node; terminal count measures exact endings. Each operation is O(word length), nodes require O(total inserted distinct prefixes×alphabet slots)storage. Root count cap prevents int overflow.

Examples: Insert a and ab: count(a)=1,prefixCount(a)=2,count(ab)=1. Insert a again: count(a)=2,prefixCount(a)=3. Boundary: empty prefix counts all words; inserting empty changes root terminal but adds no edge. Missing prefix returns0. Uppercase or punctuation rejects before mutation.

Reason: The supplied compact template uses lowercase ASCII and insert-only multiplicities. Each node’s passing count equals the number of inserted word occurrences sharing its path prefix; terminal counts occurrences ending exactly there. Validate the entire string before mutating so a bad later character does not leave partial counts. Canonical Chapter20 implementations add deletion and other alphabets.

## 12. last-minute

Prior map excludes self-reuse; half-open search preserves a false/true partition; widen before int arithmetic. State expected O(n)hash time and O(log n)search. Finish by naming empty/duplicate/extreme cases, without claiming new tests.

Examples: Pair warm-up:[3,3],6works and[3],6does not. Search warm-up: lowerBound([1,2,2,4],2)=1and target5returns4. Boundary: low time is a reason to prioritize clear contracts and honest limitations, not to fabricate validation or copy code without understanding.

Reason: Consolidate stable knowledge rather than trying to learn a new advanced theorem immediately before an interview. Retrieve the invariant and one failure mode for each core pattern. A memorized implementation without its domain is risky under a follow-up constraint.

## 13. mistakes

For pair lookup, stored positions must be<current, restored by insertion afterward. For lazy updates, node aggregates include tags but children may not; push before partial descent and pull afterward. These fixes address all inputs satisfying the contract.

Examples: Pair singleton reveals self-reuse, while valid duplicate[3,3]confirms lookup-before-insert still works. Cache capacity2 sequence evicts2after get1refreshes1. Boundary: a−1missing sentinel fails when−1is valid data; return OptionalInt or a found flag.

Reason: Debug from a violated invariant and earliest divergent state. A minimal counterexample isolates cause. Fix the general rule rather than adding a special case for that one input. Preserve the input contract while minimizing.

## 14. problem-collections

Choose three weaknesses, one fresh problem each, reserve separate mixed/review slots and record evidence. Day1attempt→days2,4,8reviews corresponds to1,3,7days after attempt. Keep future items Not Started. Use canonical index links, verify live access when studying, and record any official metadata check with actual date/source.

Examples: An initial pair/search/stack set can use LC1,704,20; then LC3,33,200 for mixed Medium practice. A repair queue for monotonic structures can use LC739,84,239. Boundary: if a listed problem is premium/inaccessible, choose a clearly matching accessible original exercise or another officially accessible candidate after checking; do not bypass access restrictions or assume a secondary label is current.

Reason: Use the central400-problem index and collection files as the metadata source. Editorial difficulty quotas are100Easy/220Medium/80Hard; official source verification remains0and access/premium status unknown where labeled. No queue should mark a learner attempt complete automatically. Reading a solution and independent solving are different events.
