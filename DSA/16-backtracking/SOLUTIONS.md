# Backtracking worked answers

## 1. State and resources

Remove the appended path value and clear its used index in finally. Sudoku restores the chosen dot and all three mask bits unless the recursive call succeeds; empty-position swaps are always restored. A genuine empty list follows an exhaustive proof of no answers, while a limit exception means search is unfinished. For sum search, the same depth can have different remaining targets and available start indices; depth alone cannot determine suffix feasibility.

## 2. Subsets and permutations

Unique[1,1,1] subsets are[],[1],[1,1],[1,1,1]. Root siblings after the first1 are skipped, but the next depth may choose another occurrence. In unique permutations, selecting the second1 while the first is unused is forbidden: the first equal occurrence must precede it. For100 identical values there are101 unique subsets and one unique permutation. Positional outputs would be2^100 and100! respectively, so do not try to materialize those; the guards are expected to stop such requests under ordinary limits.

## 3. Combinations and sums

For[2,2,3],target4, both modes return[[2,2]]. Reuse selects index0 twice; single-use selects indices0 and1. Same-depth skipping eliminates choosing index1 as a duplicate root but does not eliminate it at the next depth. With r digits needed from start, the cheapest r are start..start+r-1; summing that arithmetic progression gives r(2start+r-1)/2. The most expensive are10-r..9, summing to r(19-r)/2. A target represented in64bits can still require target/minValue recursive choices, far beyond feasible depth; storage width is not a runtime guarantee.

## 4. Queens

Two cells share a descending diagonal exactly when r-c is equal; offset n-1 makes indices nonnegative. The other diagonals have equal r+c. n2 first tries row0 c0: row1 c0 shares a column, c1 shares a diagonal. Row0 c1 symmetrically fails. n4 returns placements[1,3,0,2] and[2,0,3,1]. n0 has one empty placement, consistent with the recurrence's terminal count1. Board enumeration allocates n strings of length n per answer; count-only adds integers and stores no answer boards, so its result-list cap is unused.

## 5. Sudoku

A dot can have every digit excluded by the union of row, column and box even when no existing unit contains duplicates. That is a valid but contradictory search state. MRV may choose a singleton, but scanning further can reveal a zero-domain cell and prune sooner. Success keeps cells; failure/limit restores them. To detect uniqueness, enumerate until two complete boards have been found, saving a first-board copy. Restore all working assignments even on success during this enumeration. Return no/unique/multiple status and separately decide whether to copy back the unique solution; a configured limit needs an unfinished status/exception rather than a uniqueness claim.

## 6. Grid search

The only route in[[1,0],[1,1]] isD thenR, output[DR]. Open2×2 hasDR andRD; both routes use start and goal, so a permanent global route-visit mark would be incorrect. Flood fill instead asks reachability and deliberately keeps cells marked across branches. To match code points, decode each board cell according to a clear one-code-point-per-cell representation, decode the target to int[], and measure L in code points. A char[][] cannot directly represent every code point as a single char. Grapheme clusters need an additional segmentation contract.

## 7. String generation

aba partitions are[a,b,a] and[aba]. For n2, prefix order: '('→'(('→'(()'→'(())'; after undo, '('→'()'→'()('→'()()'. ')' is unavailable when closes==opens. A string of n equal units admits every cut mask,2^(n-1) partitions. A quadratic palindrome table cannot remove the cost of writing that output.

## 8. Graph constraints

In lesson08's matrix, prefix[0] has C0,U{1,2,3}, cheapest outgoing from last1. Global outgoing minima for U are1,1,100, so the bound is0+1+102-100=3. It is ≤the actual optimum4, hence safe but not tight. Cheap-edge-first finds0→1→2→3 at102; then0→2→1→3 costs2+1+1=4. Returning102 early would confuse feasibility with optimality. A directed chain0→1→2 has a Hamiltonian path but no closing2→0 edge, so no Hamiltonian cycle. Two Long.MAX_VALUE edges have exact sum18446744073709551614; BigInteger represents it, unlike long.

[Exercises](EXERCISES.md) · [Chapter](README.md)
