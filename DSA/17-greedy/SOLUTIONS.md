# Greedy worked answers

## 1. Proof and counterexamples

For coins1/3/4 and amount6, choosing4 removes the optimum3+3 and forces three coins rather than two. Optimal substructure still holds: after any chosen coin, the remaining amount has a minimum-coin subproblem. What fails is safe first choice. Weighted intervals[0,2)reward1 and[0,3)reward100 show earliest finish maximizes neither reward nor weighted objective; it selects the first but the second alone is worth more.

## 2. Intervals

End sorting selects IDs1[1,2),2[2,4),3[4,5). Start-sorted partitioning puts0 into room0,1 into room1,2 reuses room1 at time2, and3 reuses earliest-ended room0 at4; IDs[0,1,1,0], rooms2. At a time a new room is needed, all existing rooms overlap its start, proving a lower bound attained by the allocation. Trains[1,2],[2,3] need1 resource half-open or2 when equal endpoints conflict. Earliest-start selection of[0,10) blocks[1,2),[2,3),[3,4), so it keeps1 instead of3.

## 3. Fractional knapsack

Take10·60/10+20·100/20+20·120/30=60+100+80=240. The capacity-constrained fractional polytope has vertices with every item at a bound except at most one; if two are partial, a small equal-weight transfer produces two distinct feasible neighbors, contradicting extremality. Enumerate full subsets plus one partial for a small independent oracle. Indivisible items10/20/30 with values60/100/120 at50 have optimum220 (20+30), while density-first whole items yield160 (10+20).

## 4. Jobs

Initially parent[i]=i for0..5. Job0 takes2, links2→1. Job2 finds2→1, takes1, links1→0. Jobs3 and1 find no slot≤1. Job4 takes3 and links3→find2=0. Returned slots are1:job2,2:job0,3:job4, total142. A selected subset is feasible iff sorted deadlines d[i]≥i+1: necessity follows because the first i+1 deadlines all need slots≤d[i]; sufficiency follows by scheduling in deadline order in slots1..k. If jobs can last more than one slot, this counting criterion and predecessor-slot representation no longer describe feasibility. For a length2/profit100 job and two length1/profit60 jobs all due2, taking highest profit alone loses120.

## 5. Jumps

[1,0,1]: i0 makes end1/count1; i1 cannot extend farthest beyond1 and stalls, so the goal is unreachable and minimum absent. Every index between i and i+jump[i] is permitted under maximum semantics, maintaining contiguous frontiers. With exact jumps, reachable sets can have gaps, e.g.[2,0,0] reaches0 and2 but not1; endpoints alone cannot describe the set. Explicit BFS has up to n(n-1)/2 forward edges and O(n²) time in the dense case.

## 6. Gas and candy

Deltas[2,-3,1]: candidate0 has tank2 then−1, eliminating0 and1; candidate2 wraps with tank1→3→0, valid. Total0 permits the circuit. Ratings[1,3,2,2,1]: left bounds[1,2,1,1,1]; right bounds[1,2,1,2,1]; final[1,2,1,2,1], total7. Both directional lower bounds are necessary, and their maximum satisfies every neighbor inequality. Assignment instead of max could erase a larger left bound at a peak.

## 7. Huffman

Symbols0,1,2,3 each frequency1: merge0/1 to subtree minimum0, merge2/3 to minimum2, then those two. Codes0=00,1=01,2=10,3=11; weighted length8. An internal-node final prefix is incomplete because no symbol leaf has been reached. Textual bits occupy Java characters/storage overhead and a shared model is required, so a weighted bit-length reduction is not itself a file-size claim. Empty/one-symbol conventions and model transmission must be specified.

## 8. Binary search

Weights1/2/3/1/1 give low3,high8; midpoint5 is feasible, high5; midpoint4 feasible, high4; midpoint3 feasible, high3. The greedy predicate minimizes days for a fixed capacity by taking the longest legal prefix. Binary search separately uses monotonicity to find the least feasible capacity. A monotone but inaccurate heuristic can converge to the wrong threshold. If arbitrary reordering/bin packing is allowed, input-order greedy may use too many bins; the predicate requires a new proof/solver.

[Exercises](EXERCISES.md) · [Chapter](README.md)
