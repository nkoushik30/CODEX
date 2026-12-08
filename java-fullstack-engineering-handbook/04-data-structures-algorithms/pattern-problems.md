# Java algorithm-pattern problem set

Work each problem before reading its matching [worked answers](solutions/pattern-problems.md). Implement the named method call in a small driver, state its invariant, trace at least one iteration, and give time and auxiliary-space complexity. Unless a task says otherwise, use Java 21 and the provided [`AlgorithmsLab`](lab/AlgorithmsLab.java) and [`AlgorithmPatterns`](lab/AlgorithmPatterns.java) implementations.

## 1. Arrays, hashing and prefix state

1. Compute exclusive prefix sums for `[2, -1, 4, 3]` and use them to answer the sum of indices `[1, 4)`.
2. Apply `[0,2)+=3` and `[1,4)-=1` to a length-four zero array using a difference array.
3. Return the first unique character index in `"swiss"`; return `-1` if none is unique.
4. In `[4,1,4,2,2]`, find the value occurring once using XOR and state its input precondition.
5. Find the maximum-sum contiguous subarray in `[-2,1,-3,4,-1,2,1,-5,4]`.

## 2. Sorting, binary search and two pointers

6. Return the lower bound of `2` in `[1,2,2,5]`; explain the half-open search invariant.
7. Determine whether sorted `[-4,0,3,6]` contains two values summing to `2`.
8. Find the minimum daily ship capacity for weights `[1,2,3,1,1]` in four days.
9. Sort `[5,-1,5,2,0]` without mutating the caller's input; compare the output to `Arrays.sort`.
10. Return the three largest values in `[4,1,9,9,-2]` in descending order with a size-k heap.

## 3. Stacks, queues, windows and intervals

11. For `[2,1,3]`, return the index of the next greater value to the right, or `-1`.
12. Validate `"{[()]}"` and reject `"([)]"` with a stack.
13. Find the largest fixed-width-two window sum in `[-4,-2,-7]`; preserve the all-negative result.
14. Traverse graph `0→{1,2}, 1→{3}, 2→{}, 3→{}` with BFS and return visitation order.
15. Merge `[[1,3],[2,6],[9,10]]`, leaving the caller's interval arrays unchanged.

## 4. Graphs and connectivity

16. Determine whether prerequisites `0→1→2` can all be completed; distinguish edge direction from the pair notation in the helper.
17. Produce a topological order for edges `0→1, 1→2`; reject a directed cycle.
18. Compute shortest distances from node 0 for edges `0→1 (4), 0→2 (1), 2→1 (2), 1→3 (1), 2→3 (7)`.
19. Use disjoint-set union to determine whether edges `(0,1),(1,2),(0,2)` close a cycle.
20. Explain and trigger Dijkstra's precondition failure when any edge, including an unreachable one, has negative weight.

## 5. Dynamic programming

21. Find the longest common subsequence length of `"abcde"` and `"ace"` using two rows.
22. Find the strictly increasing subsequence length of `[10,9,2,5,3,7,101,18]` using a tails array.
23. Maximize non-adjacent house value for `[2,7,9,3,1]`; include the empty-choice baseline.
24. Give the minimum number of coins for amount `11` from `[1,2,5]`, and return `-1` when an amount is unreachable.
25. Solve 0/1 knapsack with weights `[1,3,4]`, values `[15,20,30]`, capacity `4`; explain why capacity iterates downward.

## 6. Recursion and backtracking

26. Enumerate the subsets of `[1,2]`; identify why the output size is exponential.
27. Count four-queens solutions with bitmasks and explain the column/diagonal state.
28. Count two-queens solutions and handle the zero-board base case.
29. Draw the include/exclude recursion tree for `[7]` and match its two leaves to the returned subsets.
30. Compare N-Queens backtracking with enumerating every board permutation; identify one pruning rule.

## 7. Linked lists, trees and tries

31. Detect a cycle in a two-node list whose tail links to its head using slow/fast pointers.
32. Reverse `1→2→3` in place and show the saved-next pointer at each iteration.
33. Return the second middle node of `1→2→3→4`; state the chosen even-length convention.
34. Return inorder traversal and level order for the BST with root 4, left subtree 2 with children 1/3, and right child 7.
35. Insert `"tree"` and `"trie"` into a lowercase trie; distinguish exact search from prefix search.

## 8. Range queries and bit techniques

36. Add `[5,-1,0,4]` to a Fenwick tree and query prefix `[0,3)` and range `[2,4)`.
37. Set index 1 of segment tree `[3,-2,5,8]` to 4; query `[1,4)` before and `[0,3)` after.
38. Count overlapping intervals after merging `[[1,3],[2,6],[9,10]]`.
39. Return bit counts from zero through five using `bits[i]=bits[i>>1]+(i&1)`.
40. State when XOR can find the unique value among pairs and why it does not solve the “one value appears three times” variant.
