# Separate practice hints

400 original guided entries, one per curated problem ID. These prompts help derive an approach; they are not copied editorials or a claim of full standalone solutions for every candidate. Official statements, metadata and access must be checked at the linked source. All learner statuses: Not Started.

## 1

[1. Two Sum](https://leetcode.com/problems/two-sum/) — reported Easy; Must Do. Topic tags: Array, Hash Table.

1. **Observation:** Which earlier information can be summarized as a key and value/count?
2. **Pattern:** Define precisely what entries mean before processing the current item.
3. **Next step:** Distinguish one witness from all witnesses; query/update order and multiplicity affect correctness.

[Instruction](03-hashing/04-frequency-complements/README.md) · [Standalone Java](03-hashing/leetcode-solutions/1/Solution.java)

## 20

[20. Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) — reported Easy; Must Do. Topic tags: Stack, String, Parentheses.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](11-stacks/02-delimiters-minimum/README.md) · [Standalone Java](11-stacks/leetcode-solutions/20/Solution.java)

## 21

[21. Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) — reported Easy; Must Do. Topic tags: Recursion, Linked List.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](10-linked-lists/03-sorted-merges/README.md) · [Standalone Java](10-linked-lists/leetcode-solutions/21/Solution.java)

## 121

[121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) — reported Easy; Must Do. Topic tags: Array, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/23-stock-transaction-limits/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/121/Solution.java)

## 125

[125. Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) — reported Easy; Must Do. Topic tags: Two Pointers, String.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](02-strings/02-frequency-order/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 226

[226. Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) — reported Easy; Must Do. Topic tags: Tree, Depth-First Search, Breadth-First Search, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/13-tree-transformations/README.md) · [Standalone Java](13-trees/leetcode-solutions/226/Solution.java)

## 242

[242. Valid Anagram](https://leetcode.com/problems/valid-anagram/) — reported Easy; Must Do. Topic tags: Hash Table, String, Sorting.

1. **Observation:** Which earlier information can be summarized as a key and value/count?
2. **Pattern:** Define precisely what entries mean before processing the current item.
3. **Next step:** Distinguish one witness from all witnesses; query/update order and multiplicity affect correctness.

[Instruction](02-strings/02-frequency-order/README.md) · [Standalone Java](02-strings/leetcode-solutions/242/Solution.java)

## 704

[704. Binary Search](https://leetcode.com/problems/binary-search/) — reported Easy; Must Do. Topic tags: Array, Binary Search.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](07-searching/01-bounds-invariants/README.md) · [Standalone Java](07-searching/leetcode-solutions/704/Solution.java)

## 733

[733. Flood Fill](https://leetcode.com/problems/flood-fill/) — reported Easy; Must Do. Topic tags: Depth-First Search, Breadth-First Search, Array, Matrix.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](18-graphs/10-grid-graphs/README.md) · [Standalone Java](18-graphs/leetcode-solutions/733/Solution.java)

## 235

[235. Lowest Common Ancestor of a Binary Search Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) — reported Medium; Must Do. Topic tags: Tree, Depth-First Search, Binary Search Tree, Binary Tree, Lowest Common Ancestor, Binary Lifting.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](14-binary-search-trees/02-order-queries/README.md) · [Standalone Java](14-binary-search-trees/leetcode-solutions/235/Solution.java)

## 206

[206. Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) — reported Easy; Must Do. Topic tags: Recursion, Linked List.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](10-linked-lists/02-reversal-cycles/README.md) · [Standalone Java](10-linked-lists/leetcode-solutions/206/Solution.java)

## 169

[169. Majority Element](https://leetcode.com/problems/majority-element/) — reported Easy; Must Do. Topic tags: Array, Hash Table, Divide and Conquer, Counting, Sorting, Boyer-Moore Voting.

1. **Observation:** Which earlier information can be summarized as a key and value/count?
2. **Pattern:** Define precisely what entries mean before processing the current item.
3. **Next step:** Distinguish one witness from all witnesses; query/update order and multiplicity affect correctness.

[Instruction](08-sorting/README.md) · [Standalone Java](01-arrays/leetcode-solutions/169/Solution.java)

## 70

[70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) — reported Easy; Must Do. Topic tags: Memoization, Math, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/05-rolling-stairs/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/70/Solution.java)

## 110

[110. Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) — reported Easy; Must Do. Topic tags: Tree, Depth-First Search, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/07-bottom-up-metrics/README.md) · [Standalone Java](13-trees/leetcode-solutions/110/Solution.java)

## 338

[338. Counting Bits](https://leetcode.com/problems/counting-bits/) — reported Easy; Must Do. Topic tags: Bit Manipulation, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](21-bit-manipulation/02-set-bit-counts/README.md) · [Standalone Java](21-bit-manipulation/leetcode-solutions/338/Solution.java)

## 141

[141. Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/) — reported Easy; Must Do. Topic tags: Hash Table, Linked List, Two Pointers, Floyd Cycle Detection.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](04-two-pointers/05-fast-slow/README.md) · [Standalone Java](04-two-pointers/leetcode-solutions/141/Solution.java)

## 104

[104. Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) — reported Easy; Must Do. Topic tags: Tree, Depth-First Search, Breadth-First Search, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/07-bottom-up-metrics/README.md) · [Standalone Java](13-trees/leetcode-solutions/104/Solution.java)

## 53

[53. Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) — reported Medium; Must Do. Topic tags: Array, Divide and Conquer, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/README.md) · [Standalone Java](01-arrays/leetcode-solutions/53/Solution.java)

## 57

[57. Insert Interval](https://leetcode.com/problems/insert-interval/) — reported Medium; Must Do. Topic tags: Array.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](01-arrays/README.md) · [Standalone Java](01-arrays/leetcode-solutions/57/Solution.java)

## 56

[56. Merge Intervals](https://leetcode.com/problems/merge-intervals/) — reported Medium; Must Do. Topic tags: Array, Sorting, Quick Sort.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](08-sorting/README.md) · [Standalone Java](01-arrays/leetcode-solutions/56/Solution.java)

## 15

[15. 3Sum](https://leetcode.com/problems/3sum/) — reported Medium; Must Do. Topic tags: Array, Two Pointers, Sorting.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](03-hashing/04-frequency-complements/README.md) · [Standalone Java](03-hashing/leetcode-solutions/15/Solution.java)

## 11

[11. Container With Most Water](https://leetcode.com/problems/container-with-most-water/) — reported Medium; Must Do. Topic tags: Greedy, Array, Two Pointers.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](04-two-pointers/03-palindromes-water/README.md) · [Standalone Java](04-two-pointers/leetcode-solutions/11/Solution.java)

## 3

[3. Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) — reported Medium; Must Do. Topic tags: Hash Table, String, Sliding Window.

1. **Observation:** Does adding/removing a boundary affect validity monotonically?
2. **Pattern:** Maintain exactly the current window’s sum/frequencies and define when to shrink.
3. **Next step:** Negative values or a different objective may require prefixes/deques instead of the same window.

[Instruction](02-strings/05-sliding-windows/README.md) · [Standalone Java](02-strings/leetcode-solutions/3/Solution.java)

## 424

[424. Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) — reported Medium; Must Do. Topic tags: Hash Table, String, Sliding Window.

1. **Observation:** Does adding/removing a boundary affect validity monotonically?
2. **Pattern:** Maintain exactly the current window’s sum/frequencies and define when to shrink.
3. **Next step:** Negative values or a different objective may require prefixes/deques instead of the same window.

[Instruction](02-strings/05-sliding-windows/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 76

[76. Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) — reported Hard; Must Do. Topic tags: Hash Table, String, Sliding Window.

1. **Observation:** Does adding/removing a boundary affect validity monotonically?
2. **Pattern:** Maintain exactly the current window’s sum/frequencies and define when to shrink.
3. **Next step:** Negative values or a different objective may require prefixes/deques instead of the same window.

[Instruction](02-strings/05-sliding-windows/README.md) · [Standalone Java](02-strings/leetcode-solutions/76/Solution.java)

## 49

[49. Group Anagrams](https://leetcode.com/problems/group-anagrams/) — reported Medium; Must Do. Topic tags: Array, Hash Table, String, Sorting.

1. **Observation:** Which earlier information can be summarized as a key and value/count?
2. **Pattern:** Define precisely what entries mean before processing the current item.
3. **Next step:** Distinguish one witness from all witnesses; query/update order and multiplicity affect correctness.

[Instruction](03-hashing/06-anagram-groups/README.md) · [Standalone Java](03-hashing/leetcode-solutions/49/Solution.java)

## 238

[238. Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) — reported Medium; Must Do. Topic tags: Array, Prefix Sum.

1. **Observation:** Can a range property be expressed using two cumulative states?
2. **Pattern:** Derive the exact relation between current and earlier prefixes.
3. **Next step:** Distinguish counting earlier prefixes, subtracting static sums and maintaining a monotone prefix deque.

[Instruction](06-prefix-range/README.md) · [Standalone Java](01-arrays/leetcode-solutions/238/Solution.java)

## 128

[128. Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) — reported Medium; Must Do. Topic tags: Union Find, Array, Hash Table.

1. **Observation:** Are the needed relationships undirected equivalence classes under additions?
2. **Pattern:** Represent components by roots and merge only distinct roots.
3. **Next step:** Use size/rank linking with compression; do not apply ordinary DSU to deletions or directed reachability.

[Instruction](03-hashing/07-consecutive-runs/README.md) · [Standalone Java](03-hashing/leetcode-solutions/128/Solution.java)

## 33

[33. Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) — reported Medium; Must Do. Topic tags: Array, Binary Search.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](07-searching/02-rotated-arrays/README.md) · [Standalone Java](07-searching/leetcode-solutions/33/Solution.java)

## 153

[153. Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/) — reported Medium; Must Do. Topic tags: Array, Binary Search.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](07-searching/02-rotated-arrays/README.md) · [Standalone Java](07-searching/leetcode-solutions/153/Solution.java)

## 74

[74. Search a 2D Matrix](https://leetcode.com/problems/search-a-2d-matrix/) — reported Medium; Must Do. Topic tags: Array, Binary Search, Matrix.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](07-searching/README.md) · [Standalone Java](01-arrays/leetcode-solutions/74/Solution.java)

## 981

[981. Time Based Key-Value Store](https://leetcode.com/problems/time-based-key-value-store/) — reported Medium; Must Do. Topic tags: Design, Hash Table, String, Binary Search.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](07-searching/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 150

[150. Evaluate Reverse Polish Notation](https://leetcode.com/problems/evaluate-reverse-polish-notation/) — reported Medium; Must Do. Topic tags: Stack, Array, Math.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](11-stacks/03-expressions/README.md) · [Standalone Java](11-stacks/leetcode-solutions/150/Solution.java)

## 155

[155. Min Stack](https://leetcode.com/problems/min-stack/) — reported Medium; Must Do. Topic tags: Stack, Design.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](11-stacks/02-delimiters-minimum/README.md) · [Standalone Java](11-stacks/leetcode-solutions/155/MinStack.java)

## 739

[739. Daily Temperatures](https://leetcode.com/problems/daily-temperatures/) — reported Medium; Must Do. Topic tags: Stack, Array, Monotonic Stack.

1. **Observation:** Which earlier candidate becomes permanently dominated by a closer candidate?
2. **Pattern:** Store indices and choose strict versus nonstrict comparisons explicitly.
3. **Next step:** Charge each pop to a unique push and derive the span/boundary from the remaining top.

[Instruction](11-stacks/04-monotonic-neighbors/README.md) · [Standalone Java](11-stacks/leetcode-solutions/739/Solution.java)

## 84

[84. Largest Rectangle in Histogram](https://leetcode.com/problems/largest-rectangle-in-histogram/) — reported Hard; Must Do. Topic tags: Stack, Array, Monotonic Stack, Range Query.

1. **Observation:** Which earlier candidate becomes permanently dominated by a closer candidate?
2. **Pattern:** Store indices and choose strict versus nonstrict comparisons explicitly.
3. **Next step:** Charge each pop to a unique push and derive the span/boundary from the remaining top.

[Instruction](11-stacks/05-rectangles/README.md) · [Standalone Java](11-stacks/leetcode-solutions/84/Solution.java)

## 22

[22. Generate Parentheses](https://leetcode.com/problems/generate-parentheses/) — reported Medium; Must Do. Topic tags: String, Dynamic Programming, Backtracking, Parentheses.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](16-backtracking/07-string-constructions/README.md) · [Standalone Java](16-backtracking/leetcode-solutions/22/Solution.java)

## 46

[46. Permutations](https://leetcode.com/problems/permutations/) — reported Medium; Must Do. Topic tags: Array, Backtracking.

1. **Observation:** What is one partial choice, and when is it invalid or complete?
2. **Pattern:** Generate all legal next choices while maintaining a path invariant.
3. **Next step:** Restore mutable state after recursion and copy returned paths; justify pruning rather than guessing it.

[Instruction](16-backtracking/02-subsets-permutations/README.md) · [Standalone Java](16-backtracking/leetcode-solutions/46/Solution.java)

## 78

[78. Subsets](https://leetcode.com/problems/subsets/) — reported Medium; Must Do. Topic tags: Bit Manipulation, Array, Backtracking.

1. **Observation:** What is one partial choice, and when is it invalid or complete?
2. **Pattern:** Generate all legal next choices while maintaining a path invariant.
3. **Next step:** Restore mutable state after recursion and copy returned paths; justify pruning rather than guessing it.

[Instruction](16-backtracking/02-subsets-permutations/README.md) · [Standalone Java](16-backtracking/leetcode-solutions/78/Solution.java)

## 39

[39. Combination Sum](https://leetcode.com/problems/combination-sum/) — reported Medium; Must Do. Topic tags: Array, Backtracking.

1. **Observation:** What is one partial choice, and when is it invalid or complete?
2. **Pattern:** Generate all legal next choices while maintaining a path invariant.
3. **Next step:** Restore mutable state after recursion and copy returned paths; justify pruning rather than guessing it.

[Instruction](16-backtracking/03-combinations-sums/README.md) · [Standalone Java](16-backtracking/leetcode-solutions/39/Solution.java)

## 40

[40. Combination Sum II](https://leetcode.com/problems/combination-sum-ii/) — reported Medium; Must Do. Topic tags: Array, Backtracking.

1. **Observation:** What is one partial choice, and when is it invalid or complete?
2. **Pattern:** Generate all legal next choices while maintaining a path invariant.
3. **Next step:** Restore mutable state after recursion and copy returned paths; justify pruning rather than guessing it.

[Instruction](16-backtracking/03-combinations-sums/README.md) · [Standalone Java](16-backtracking/leetcode-solutions/40/Solution.java)

## 79

[79. Word Search](https://leetcode.com/problems/word-search/) — reported Medium; Must Do. Topic tags: Depth-First Search, Array, String, Backtracking, Matrix.

1. **Observation:** What is one partial choice, and when is it invalid or complete?
2. **Pattern:** Generate all legal next choices while maintaining a path invariant.
3. **Next step:** Restore mutable state after recursion and copy returned paths; justify pruning rather than guessing it.

[Instruction](16-backtracking/06-maze-word-search/README.md) · [Standalone Java](16-backtracking/leetcode-solutions/79/Solution.java)

## 131

[131. Palindrome Partitioning](https://leetcode.com/problems/palindrome-partitioning/) — reported Medium; Must Do. Topic tags: String, Dynamic Programming, Backtracking.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](16-backtracking/07-string-constructions/README.md) · [Standalone Java](16-backtracking/leetcode-solutions/131/Solution.java)

## 51

[51. N-Queens](https://leetcode.com/problems/n-queens/) — reported Hard; Must Do. Topic tags: Array, Backtracking, Algorithm X.

1. **Observation:** What is one partial choice, and when is it invalid or complete?
2. **Pattern:** Generate all legal next choices while maintaining a path invariant.
3. **Next step:** Restore mutable state after recursion and copy returned paths; justify pruning rather than guessing it.

[Instruction](16-backtracking/04-n-queens/README.md) · [Standalone Java](16-backtracking/leetcode-solutions/51/Solution.java)

## 2

[2. Add Two Numbers](https://leetcode.com/problems/add-two-numbers/) — reported Medium; Must Do. Topic tags: Recursion, Linked List, Math.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](10-linked-lists/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 19

[19. Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) — reported Medium; Must Do. Topic tags: Linked List, Two Pointers.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](10-linked-lists/04-rearrangements/README.md) · [Standalone Java](10-linked-lists/leetcode-solutions/19/Solution.java)

## 143

[143. Reorder List](https://leetcode.com/problems/reorder-list/) — reported Medium; Must Do. Topic tags: Stack, Recursion, Linked List, Two Pointers.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](10-linked-lists/04-rearrangements/README.md) · [Standalone Java](10-linked-lists/leetcode-solutions/143/Solution.java)

## 23

[23. Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/) — reported Hard; Must Do. Topic tags: Linked List, Divide and Conquer, Heap (Priority Queue), Merge Sort, Tournament Sort.

1. **Observation:** Which candidate must be repeatedly selected as current best?
2. **Pattern:** Define the heap comparison key and what stale entries mean.
3. **Next step:** State heap size, tie policy and whether updates insert new versions or remove existing entries.

[Instruction](10-linked-lists/03-sorted-merges/README.md) · [Standalone Java](10-linked-lists/leetcode-solutions/23/Solution.java)

## 146

[146. LRU Cache](https://leetcode.com/problems/lru-cache/) — reported Medium; Must Do. Topic tags: Design, Hash Table, Linked List, Doubly-Linked List.

1. **Observation:** Which earlier information can be summarized as a key and value/count?
2. **Pattern:** Define precisely what entries mean before processing the current item.
3. **Next step:** Distinguish one witness from all witnesses; query/update order and multiplicity affect correctness.

[Instruction](10-linked-lists/06-lru/README.md) · [Standalone Java](10-linked-lists/leetcode-solutions/146/LRUCache.java)

## 138

[138. Copy List with Random Pointer](https://leetcode.com/problems/copy-list-with-random-pointer/) — reported Medium; Must Do. Topic tags: Hash Table, Linked List.

1. **Observation:** Which earlier information can be summarized as a key and value/count?
2. **Pattern:** Define precisely what entries mean before processing the current item.
3. **Next step:** Distinguish one witness from all witnesses; query/update order and multiplicity affect correctness.

[Instruction](10-linked-lists/05-topology-copies/README.md) · [Standalone Java](10-linked-lists/leetcode-solutions/138/Solution.java)

## 144

[144. Binary Tree Preorder Traversal](https://leetcode.com/problems/binary-tree-preorder-traversal/) — reported Easy; Must Do. Topic tags: Stack, Tree, Depth-First Search, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/README.md) · [Standalone Java](13-trees/leetcode-solutions/144/Solution.java)

## 94

[94. Binary Tree Inorder Traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/) — reported Easy; Must Do. Topic tags: Stack, Tree, Depth-First Search, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/README.md) · [Standalone Java](13-trees/leetcode-solutions/94/Solution.java)

## 145

[145. Binary Tree Postorder Traversal](https://leetcode.com/problems/binary-tree-postorder-traversal/) — reported Easy; Must Do. Topic tags: Stack, Tree, Depth-First Search, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/README.md) · [Standalone Java](13-trees/leetcode-solutions/145/Solution.java)

## 102

[102. Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) — reported Medium; Must Do. Topic tags: Tree, Breadth-First Search, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/README.md) · [Standalone Java](13-trees/leetcode-solutions/102/Solution.java)

## 199

[199. Binary Tree Right Side View](https://leetcode.com/problems/binary-tree-right-side-view/) — reported Medium; Must Do. Topic tags: Tree, Depth-First Search, Breadth-First Search, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/09-tree-views/README.md) · [Standalone Java](13-trees/leetcode-solutions/199/Solution.java)

## 98

[98. Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) — reported Medium; Must Do. Topic tags: Tree, Depth-First Search, Binary Search Tree, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](14-binary-search-trees/02-order-queries/README.md) · [Standalone Java](14-binary-search-trees/leetcode-solutions/98/Solution.java)

## 230

[230. Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) — reported Medium; Must Do. Topic tags: Tree, Depth-First Search, Binary Search Tree, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](14-binary-search-trees/02-order-queries/README.md) · [Standalone Java](14-binary-search-trees/leetcode-solutions/230/Solution.java)

## 105

[105. Construct Binary Tree from Preorder and Inorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) — reported Medium; Must Do. Topic tags: Tree, Array, Hash Table, Divide and Conquer, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/17-traversal-reconstruction/README.md) · [Standalone Java](13-trees/leetcode-solutions/105/Solution.java)

## 124

[124. Binary Tree Maximum Path Sum](https://leetcode.com/problems/binary-tree-maximum-path-sum/) — reported Hard; Must Do. Topic tags: Tree, Depth-First Search, Dynamic Programming, Binary Tree, Tree DP.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](13-trees/07-bottom-up-metrics/README.md) · [Standalone Java](13-trees/leetcode-solutions/124/Solution.java)

## 236

[236. Lowest Common Ancestor of a Binary Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/) — reported Medium; Must Do. Topic tags: Tree, Depth-First Search, Binary Tree, Lowest Common Ancestor, Binary Lifting.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/14-ancestor-distance-index/README.md) · [Standalone Java](13-trees/leetcode-solutions/236/Solution.java)

## 297

[297. Serialize and Deserialize Binary Tree](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/) — reported Hard; Must Do. Topic tags: Tree, Depth-First Search, Breadth-First Search, Design, String, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/16-serialization-codec/README.md) · [Standalone Java](13-trees/leetcode-solutions/297/Codec.java)

## 208

[208. Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/) — reported Medium; Must Do. Topic tags: Design, Trie, Hash Table, String.

1. **Observation:** Which prefixes must be distinguished, and what alphabet/word-ending policy is required?
2. **Pattern:** Separate exact-word endings from shared-prefix paths.
3. **Next step:** Combine traversal with the required output/state; a trie alone may not solve segmentation or board constraints.

[Instruction](20-tries/01-counting-trie/README.md) · [Standalone Java](20-tries/leetcode-solutions/208/Trie.java)

## 211

[211. Design Add and Search Words Data Structure](https://leetcode.com/problems/design-add-and-search-words-data-structure/) — reported Medium; Must Do. Topic tags: Depth-First Search, Design, Trie, String.

1. **Observation:** Which prefixes must be distinguished, and what alphabet/word-ending policy is required?
2. **Pattern:** Separate exact-word endings from shared-prefix paths.
3. **Next step:** Combine traversal with the required output/state; a trie alone may not solve segmentation or board constraints.

[Instruction](20-tries/01-counting-trie/README.md) · [Standalone Java](20-tries/leetcode-solutions/211/WordDictionary.java)

## 212

[212. Word Search II](https://leetcode.com/problems/word-search-ii/) — reported Hard; Must Do. Topic tags: Trie, Array, String, Backtracking, Matrix.

1. **Observation:** Which prefixes must be distinguished, and what alphabet/word-ending policy is required?
2. **Pattern:** Separate exact-word endings from shared-prefix paths.
3. **Next step:** Combine traversal with the required output/state; a trie alone may not solve segmentation or board constraints.

[Instruction](20-tries/04-board-backtracking/README.md) · [Standalone Java](20-tries/leetcode-solutions/212/Solution.java)

## 215

[215. Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) — reported Medium; Must Do. Topic tags: Array, Divide and Conquer, Quickselect, Sorting, Heap (Priority Queue).

1. **Observation:** Which candidate must be repeatedly selected as current best?
2. **Pattern:** Define the heap comparison key and what stale entries mean.
3. **Next step:** State heap size, tie policy and whether updates insert new versions or remove existing entries.

[Instruction](15-heaps/03-top-k/README.md) · [Standalone Java](15-heaps/leetcode-solutions/215/Solution.java)

## 347

[347. Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) — reported Medium; Must Do. Topic tags: Array, Hash Table, Divide and Conquer, Bucket Sort, Counting, Quickselect, Sorting, Heap (Priority Queue).

1. **Observation:** Which candidate must be repeatedly selected as current best?
2. **Pattern:** Define the heap comparison key and what stale entries mean.
3. **Next step:** State heap size, tie policy and whether updates insert new versions or remove existing entries.

[Instruction](15-heaps/03-top-k/README.md) · [Standalone Java](15-heaps/leetcode-solutions/347/Solution.java)

## 295

[295. Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/) — reported Hard; Must Do. Topic tags: Design, Two Pointers, Data Stream, Sorting, Heap (Priority Queue).

1. **Observation:** Which candidate must be repeatedly selected as current best?
2. **Pattern:** Define the heap comparison key and what stale entries mean.
3. **Next step:** State heap size, tie policy and whether updates insert new versions or remove existing entries.

[Instruction](15-heaps/05-two-heap-medians/README.md) · [Standalone Java](15-heaps/leetcode-solutions/295/MedianFinder.java)

## 621

[621. Task Scheduler](https://leetcode.com/problems/task-scheduler/) — reported Medium; Must Do. Topic tags: Greedy, Array, Hash Table, Counting, Sorting, Heap (Priority Queue).

1. **Observation:** Which candidate must be repeatedly selected as current best?
2. **Pattern:** Define the heap comparison key and what stale entries mean.
3. **Next step:** State heap size, tie policy and whether updates insert new versions or remove existing entries.

[Instruction](15-heaps/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 973

[973. K Closest Points to Origin](https://leetcode.com/problems/k-closest-points-to-origin/) — reported Medium; Must Do. Topic tags: Geometry, Array, Math, Divide and Conquer, Quickselect, Sorting, Heap (Priority Queue), K-D Tree.

1. **Observation:** Which candidate must be repeatedly selected as current best?
2. **Pattern:** Define the heap comparison key and what stale entries mean.
3. **Next step:** State heap size, tie policy and whether updates insert new versions or remove existing entries.

[Instruction](15-heaps/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 200

[200. Number of Islands](https://leetcode.com/problems/number-of-islands/) — reported Medium; Must Do. Topic tags: Depth-First Search, Breadth-First Search, Union Find, Array, Matrix.

1. **Observation:** Are the needed relationships undirected equivalence classes under additions?
2. **Pattern:** Represent components by roots and merge only distinct roots.
3. **Next step:** Use size/rank linking with compression; do not apply ordinary DSU to deletions or directed reachability.

[Instruction](18-graphs/10-grid-graphs/README.md) · [Standalone Java](18-graphs/leetcode-solutions/200/Solution.java)

## 133

[133. Clone Graph](https://leetcode.com/problems/clone-graph/) — reported Medium; Must Do. Topic tags: Depth-First Search, Breadth-First Search, Graph, Hash Table.

1. **Observation:** Is the graph directed, weighted, acyclic or subject to an additional resource budget?
2. **Pattern:** Choose traversal/shortest-path/state modeling from those constraints.
3. **Next step:** State visited/dist/state meaning and include every dimension that changes future feasibility.

[Instruction](18-graphs/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 207

[207. Course Schedule](https://leetcode.com/problems/course-schedule/) — reported Medium; Must Do. Topic tags: Depth-First Search, Breadth-First Search, Graph, Topological Sort, Directed Acyclic Graph.

1. **Observation:** Is the graph directed, weighted, acyclic or subject to an additional resource budget?
2. **Pattern:** Choose traversal/shortest-path/state modeling from those constraints.
3. **Next step:** State visited/dist/state meaning and include every dimension that changes future feasibility.

[Instruction](18-graphs/08-topological-order/README.md) · [Standalone Java](18-graphs/leetcode-solutions/207/Solution.java)

## 210

[210. Course Schedule II](https://leetcode.com/problems/course-schedule-ii/) — reported Medium; Must Do. Topic tags: Depth-First Search, Breadth-First Search, Graph, Topological Sort.

1. **Observation:** Is the graph directed, weighted, acyclic or subject to an additional resource budget?
2. **Pattern:** Choose traversal/shortest-path/state modeling from those constraints.
3. **Next step:** State visited/dist/state meaning and include every dimension that changes future feasibility.

[Instruction](18-graphs/08-topological-order/README.md) · [Standalone Java](18-graphs/leetcode-solutions/210/Solution.java)

## 994

[994. Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) — reported Medium; Must Do. Topic tags: Breadth-First Search, Array, Matrix.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](01-arrays/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 127

[127. Word Ladder](https://leetcode.com/problems/word-ladder/) — reported Hard; Must Do. Topic tags: Breadth-First Search, Hash Table, String, Bidirectional Search.

1. **Observation:** Which earlier information can be summarized as a key and value/count?
2. **Pattern:** Define precisely what entries mean before processing the current item.
3. **Next step:** Distinguish one witness from all witnesses; query/update order and multiplicity affect correctness.

[Instruction](03-hashing/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 417

[417. Pacific Atlantic Water Flow](https://leetcode.com/problems/pacific-atlantic-water-flow/) — reported Medium; Must Do. Topic tags: Depth-First Search, Breadth-First Search, Array, Matrix.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](01-arrays/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 130

[130. Surrounded Regions](https://leetcode.com/problems/surrounded-regions/) — reported Medium; Must Do. Topic tags: Depth-First Search, Breadth-First Search, Union Find, Array, Matrix.

1. **Observation:** Are the needed relationships undirected equivalence classes under additions?
2. **Pattern:** Represent components by roots and merge only distinct roots.
3. **Next step:** Use size/rank linking with compression; do not apply ordinary DSU to deletions or directed reachability.

[Instruction](18-graphs/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 684

[684. Redundant Connection](https://leetcode.com/problems/redundant-connection/) — reported Medium; Must Do. Topic tags: Depth-First Search, Breadth-First Search, Union Find, Graph.

1. **Observation:** Are the needed relationships undirected equivalence classes under additions?
2. **Pattern:** Represent components by roots and merge only distinct roots.
3. **Next step:** Use size/rank linking with compression; do not apply ordinary DSU to deletions or directed reachability.

[Instruction](18-graphs/12-dsu/README.md) · [Standalone Java](18-graphs/leetcode-solutions/684/Solution.java)

## 743

[743. Network Delay Time](https://leetcode.com/problems/network-delay-time/) — reported Medium; Must Do. Topic tags: Depth-First Search, Breadth-First Search, Graph, Shortest Path, Dijkstra, Heap (Priority Queue).

1. **Observation:** Is the graph directed, weighted, acyclic or subject to an additional resource budget?
2. **Pattern:** Choose traversal/shortest-path/state modeling from those constraints.
3. **Next step:** State visited/dist/state meaning and include every dimension that changes future feasibility.

[Instruction](18-graphs/09-exact-weighted-paths/README.md) · [Standalone Java](18-graphs/leetcode-solutions/743/Solution.java)

## 787

[787. Cheapest Flights Within K Stops](https://leetcode.com/problems/cheapest-flights-within-k-stops/) — reported Medium; Must Do. Topic tags: Depth-First Search, Breadth-First Search, Graph, Dynamic Programming, Shortest Path, Heap (Priority Queue).

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](18-graphs/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 1631

[1631. Path With Minimum Effort](https://leetcode.com/problems/path-with-minimum-effort/) — reported Medium; Must Do. Topic tags: Depth-First Search, Breadth-First Search, Union Find, Array, Binary Search, Matrix, Dijkstra, Heap (Priority Queue).

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](18-graphs/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 1584

[1584. Min Cost to Connect All Points](https://leetcode.com/problems/min-cost-to-connect-all-points/) — reported Medium; Must Do. Topic tags: Union Find, Graph, Array, Kruskal, Minimum Spanning Tree, Prim, Borůvka.

1. **Observation:** Are the needed relationships undirected equivalence classes under additions?
2. **Pattern:** Represent components by roots and merge only distinct roots.
3. **Next step:** Use size/rank linking with compression; do not apply ordinary DSU to deletions or directed reachability.

[Instruction](18-graphs/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 1192

[1192. Critical Connections in a Network](https://leetcode.com/problems/critical-connections-in-a-network/) — reported Hard; Must Do. Topic tags: Depth-First Search, Graph, Bridge, Biconnected Component.

1. **Observation:** Is the graph directed, weighted, acyclic or subject to an additional resource budget?
2. **Pattern:** Choose traversal/shortest-path/state modeling from those constraints.
3. **Next step:** State visited/dist/state meaning and include every dimension that changes future feasibility.

[Instruction](18-graphs/14-bridges-articulation/README.md) · [Standalone Java](18-graphs/leetcode-solutions/1192/Solution.java)

## 547

[547. Number of Provinces](https://leetcode.com/problems/number-of-provinces/) — reported Medium; Must Do. Topic tags: Depth-First Search, Breadth-First Search, Union Find, Graph.

1. **Observation:** Are the needed relationships undirected equivalence classes under additions?
2. **Pattern:** Represent components by roots and merge only distinct roots.
3. **Next step:** Use size/rank linking with compression; do not apply ordinary DSU to deletions or directed reachability.

[Instruction](18-graphs/07-components-cycles-coloring/README.md) · [Standalone Java](18-graphs/leetcode-solutions/547/Solution.java)

## 416

[416. Partition Equal Subset Sum](https://leetcode.com/problems/partition-equal-subset-sum/) — reported Medium; Must Do. Topic tags: Array, Dynamic Programming, Knapsack, 0-1 Knapsack.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/10-subset-partition/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/416/Solution.java)

## 322

[322. Coin Change](https://leetcode.com/problems/coin-change/) — reported Medium; Must Do. Topic tags: Breadth-First Search, Array, Dynamic Programming, Knapsack, Unbounded Knapsack.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/13-coin-variants/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/322/Solution.java)

## 300

[300. Longest Increasing Subsequence](https://leetcode.com/problems/longest-increasing-subsequence/) — reported Medium; Must Do. Topic tags: Array, Binary Search, Dynamic Programming, Longest Increasing Subsequence.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/20-patience-tails/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/300/Solution.java)

## 1143

[1143. Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence/) — reported Medium; Must Do. Topic tags: String, Dynamic Programming, Longest Common Subsequence.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/15-lcs-substring/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/1143/Solution.java)

## 139

[139. Word Break](https://leetcode.com/problems/word-break/) — reported Medium; Must Do. Topic tags: Trie, Memoization, Array, Hash Table, String, Dynamic Programming, Brute-Force Search.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](20-tries/03-prefix-word-dp/README.md) · [Standalone Java](20-tries/leetcode-solutions/139/Solution.java)

## 198

[198. House Robber](https://leetcode.com/problems/house-robber/) — reported Medium; Must Do. Topic tags: Array, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 213

[213. House Robber II](https://leetcode.com/problems/house-robber-ii/) — reported Medium; Must Do. Topic tags: Array, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 91

[91. Decode Ways](https://leetcode.com/problems/decode-ways/) — reported Medium; Must Do. Topic tags: String, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 62

[62. Unique Paths](https://leetcode.com/problems/unique-paths/) — reported Medium; Must Do. Topic tags: Math, Dynamic Programming, Combinatorics.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/07-grid-path-counts/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/62/Solution.java)

## 64

[64. Minimum Path Sum](https://leetcode.com/problems/minimum-path-sum/) — reported Medium; Must Do. Topic tags: Array, Dynamic Programming, Matrix.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/08-grid-minimum-cost/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/64/Solution.java)

## 72

[72. Edit Distance](https://leetcode.com/problems/edit-distance/) — reported Medium; Must Do. Topic tags: String, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/16-edit-subsequence-counts/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/72/Solution.java)

## 115

[115. Distinct Subsequences](https://leetcode.com/problems/distinct-subsequences/) — reported Hard; Must Do. Topic tags: String, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/16-edit-subsequence-counts/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/115/Solution.java)

## 97

[97. Interleaving String](https://leetcode.com/problems/interleaving-string/) — reported Medium; Must Do. Topic tags: String, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 10

[10. Regular Expression Matching](https://leetcode.com/problems/regular-expression-matching/) — reported Hard; Must Do. Topic tags: Recursion, String, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/17-pattern-grammars/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/10/Solution.java)

## 44

[44. Wildcard Matching](https://leetcode.com/problems/wildcard-matching/) — reported Hard; Must Do. Topic tags: Greedy, Recursion, String, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/17-pattern-grammars/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/44/Solution.java)

## 312

[312. Burst Balloons](https://leetcode.com/problems/burst-balloons/) — reported Hard; Must Do. Topic tags: Array, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/26-burst-balloons/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/312/Solution.java)

## 309

[309. Best Time to Buy and Sell Stock with Cooldown](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/) — reported Medium; Must Do. Topic tags: Array, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/24-stock-fee-cooldown/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/309/Solution.java)

## 188

[188. Best Time to Buy and Sell Stock IV](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iv/) — reported Hard; Must Do. Topic tags: Array, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/23-stock-transaction-limits/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/188/Solution.java)

## 518

[518. Coin Change II](https://leetcode.com/problems/coin-change-ii/) — reported Medium; Must Do. Topic tags: Array, Dynamic Programming, Knapsack, Unbounded Knapsack.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/13-coin-variants/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/518/Solution.java)

## 494

[494. Target Sum](https://leetcode.com/problems/target-sum/) — reported Medium; Must Do. Topic tags: Array, Dynamic Programming, Backtracking, Knapsack, 0-1 Knapsack.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/11-target-sign-counts/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/494/Solution.java)

## 152

[152. Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray/) — reported Medium; Must Do. Topic tags: Array, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/README.md) · [Standalone Java](01-arrays/leetcode-solutions/152/Solution.java)

## 5

[5. Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring/) — reported Medium; Must Do. Topic tags: Two Pointers, String, Dynamic Programming, Manacher.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](02-strings/09-palindrome-radii/README.md) · [Standalone Java](02-strings/leetcode-solutions/5/Solution.java)

## 647

[647. Palindromic Substrings](https://leetcode.com/problems/palindromic-substrings/) — reported Medium; Must Do. Topic tags: Two Pointers, String, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](02-strings/09-palindrome-radii/README.md) · [Standalone Java](02-strings/leetcode-solutions/647/Solution.java)

## 221

[221. Maximal Square](https://leetcode.com/problems/maximal-square/) — reported Medium; Must Do. Topic tags: Array, Dynamic Programming, Matrix.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 279

[279. Perfect Squares](https://leetcode.com/problems/perfect-squares/) — reported Medium; Must Do. Topic tags: Breadth-First Search, Math, Dynamic Programming, Knapsack, Unbounded Knapsack.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 239

[239. Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/) — reported Hard; Must Do. Topic tags: Queue, Array, Sliding Window, Monotonic Queue, Heap (Priority Queue), Range Query.

1. **Observation:** Can a newer candidate dominate an older one for every future window?
2. **Pattern:** Keep candidate indices in monotone value order and expire by index.
3. **Next step:** Separate removing expired front entries from discarding dominated back entries.

[Instruction](05-sliding-window/05-monotonic-deque/README.md) · [Standalone Java](05-sliding-window/leetcode-solutions/239/Solution.java)

## 283

[283. Move Zeroes](https://leetcode.com/problems/move-zeroes/) — reported Easy; Must Do. Topic tags: Array, Two Pointers.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](04-two-pointers/README.md) · [Standalone Java](01-arrays/leetcode-solutions/283/Solution.java)

## 26

[26. Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) — reported Easy; Must Do. Topic tags: Array, Two Pointers.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](04-two-pointers/02-compaction-partition/README.md) · [Standalone Java](04-two-pointers/leetcode-solutions/26/Solution.java)

## 27

[27. Remove Element](https://leetcode.com/problems/remove-element/) — reported Easy; Must Do. Topic tags: Array, Two Pointers.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](04-two-pointers/README.md) · [Standalone Java](01-arrays/leetcode-solutions/27/Solution.java)

## 35

[35. Search Insert Position](https://leetcode.com/problems/search-insert-position/) — reported Easy; Must Do. Topic tags: Array, Binary Search.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](07-searching/01-bounds-invariants/README.md) · [Standalone Java](07-searching/leetcode-solutions/35/Solution.java)

## 34

[34. Find First and Last Position of Element in Sorted Array](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/) — reported Medium; Must Do. Topic tags: Array, Binary Search.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](07-searching/01-bounds-invariants/README.md) · [Standalone Java](07-searching/leetcode-solutions/34/Solution.java)

## 48

[48. Rotate Image](https://leetcode.com/problems/rotate-image/) — reported Medium; Must Do. Topic tags: Array, Math, Matrix.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](22-mathematics/README.md) · [Standalone Java](01-arrays/leetcode-solutions/48/Solution.java)

## 54

[54. Spiral Matrix](https://leetcode.com/problems/spiral-matrix/) — reported Medium; Must Do. Topic tags: Array, Matrix, Simulation.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](01-arrays/README.md) · [Standalone Java](01-arrays/leetcode-solutions/54/Solution.java)

## 59

[59. Spiral Matrix II](https://leetcode.com/problems/spiral-matrix-ii/) — reported Medium; Must Do. Topic tags: Array, Matrix, Simulation.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](01-arrays/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 73

[73. Set Matrix Zeroes](https://leetcode.com/problems/set-matrix-zeroes/) — reported Medium; Must Do. Topic tags: Array, Hash Table, Matrix.

1. **Observation:** Which earlier information can be summarized as a key and value/count?
2. **Pattern:** Define precisely what entries mean before processing the current item.
3. **Next step:** Distinguish one witness from all witnesses; query/update order and multiplicity affect correctness.

[Instruction](03-hashing/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 75

[75. Sort Colors](https://leetcode.com/problems/sort-colors/) — reported Medium; Must Do. Topic tags: Array, Two Pointers, Bubble Sort, Sorting, Quick Sort.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](04-two-pointers/README.md) · [Standalone Java](01-arrays/leetcode-solutions/75/Solution.java)

## 88

[88. Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/) — reported Easy; Must Do. Topic tags: Array, Two Pointers, Sorting.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](04-two-pointers/04-sorted-merging/README.md) · [Standalone Java](04-two-pointers/leetcode-solutions/88/Solution.java)

## 189

[189. Rotate Array](https://leetcode.com/problems/rotate-array/) — reported Medium; Must Do. Topic tags: Array, Math, Two Pointers.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](22-mathematics/README.md) · [Standalone Java](01-arrays/leetcode-solutions/189/Solution.java)

## 42

[42. Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) — reported Hard; Must Do. Topic tags: Stack, Array, Two Pointers, Dynamic Programming, Monotonic Stack.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](11-stacks/README.md) · [Standalone Java](01-arrays/leetcode-solutions/42/Solution.java)

## 560

[560. Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/) — reported Medium; Must Do. Topic tags: Array, Hash Table, Prefix Sum.

1. **Observation:** Can a range property be expressed using two cumulative states?
2. **Pattern:** Derive the exact relation between current and earlier prefixes.
3. **Next step:** Distinguish counting earlier prefixes, subtracting static sums and maintaining a monotone prefix deque.

[Instruction](03-hashing/05-prefix-relations/README.md) · [Standalone Java](03-hashing/leetcode-solutions/560/Solution.java)

## 525

[525. Contiguous Array](https://leetcode.com/problems/contiguous-array/) — reported Medium; Must Do. Topic tags: Array, Hash Table, Prefix Sum.

1. **Observation:** Can a range property be expressed using two cumulative states?
2. **Pattern:** Derive the exact relation between current and earlier prefixes.
3. **Next step:** Distinguish counting earlier prefixes, subtracting static sums and maintaining a monotone prefix deque.

[Instruction](03-hashing/05-prefix-relations/README.md) · [Standalone Java](03-hashing/leetcode-solutions/525/Solution.java)

## 724

[724. Find Pivot Index](https://leetcode.com/problems/find-pivot-index/) — reported Easy; Must Do. Topic tags: Array, Prefix Sum.

1. **Observation:** Can a range property be expressed using two cumulative states?
2. **Pattern:** Derive the exact relation between current and earlier prefixes.
3. **Next step:** Distinguish counting earlier prefixes, subtracting static sums and maintaining a monotone prefix deque.

[Instruction](06-prefix-range/01-prefix-relations/README.md) · [Standalone Java](06-prefix-range/leetcode-solutions/724/Solution.java)

## 303

[303. Range Sum Query - Immutable](https://leetcode.com/problems/range-sum-query-immutable/) — reported Easy; Must Do. Topic tags: Design, Array, Prefix Sum.

1. **Observation:** Can a range property be expressed using two cumulative states?
2. **Pattern:** Derive the exact relation between current and earlier prefixes.
3. **Next step:** Distinguish counting earlier prefixes, subtracting static sums and maintaining a monotone prefix deque.

[Instruction](06-prefix-range/01-prefix-relations/README.md) · [Standalone Java](06-prefix-range/leetcode-solutions/303/NumArray.java)

## 304

[304. Range Sum Query 2D - Immutable](https://leetcode.com/problems/range-sum-query-2d-immutable/) — reported Medium; Must Do. Topic tags: Design, Array, Matrix, Prefix Sum.

1. **Observation:** Can a range property be expressed using two cumulative states?
2. **Pattern:** Derive the exact relation between current and earlier prefixes.
3. **Next step:** Distinguish counting earlier prefixes, subtracting static sums and maintaining a monotone prefix deque.

[Instruction](06-prefix-range/README.md) · [Standalone Java](01-arrays/leetcode-solutions/304/NumMatrix.java)

## 307

[307. Range Sum Query - Mutable](https://leetcode.com/problems/range-sum-query-mutable/) — reported Medium; Must Do. Topic tags: Design, Binary Indexed Tree, Segment Tree, Array, Divide and Conquer, Sqrt Decomposition.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](23-advanced-data-structures/02-segment-lazy/README.md) · [Standalone Java](23-advanced-data-structures/leetcode-solutions/307/NumArray.java)

## 315

[315. Count of Smaller Numbers After Self](https://leetcode.com/problems/count-of-smaller-numbers-after-self/) — reported Hard; Must Do. Topic tags: Binary Indexed Tree, Segment Tree, Array, Binary Search, Divide and Conquer, Ordered Set, Treap, Merge Sort.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](08-sorting/06-order-pair-counts/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 327

[327. Count of Range Sum](https://leetcode.com/problems/count-of-range-sum/) — reported Hard; Must Do. Topic tags: Binary Indexed Tree, Segment Tree, Array, Binary Search, Divide and Conquer, Ordered Set, Treap, Merge Sort.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](23-advanced-data-structures/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 162

[162. Find Peak Element](https://leetcode.com/problems/find-peak-element/) — reported Medium; Must Do. Topic tags: Array, Binary Search.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](07-searching/03-peaks-ternary/README.md) · [Standalone Java](07-searching/leetcode-solutions/162/Solution.java)

## 875

[875. Koko Eating Bananas](https://leetcode.com/problems/koko-eating-bananas/) — reported Medium; Must Do. Topic tags: Array, Binary Search.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](07-searching/04-answer-greedy/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 1011

[1011. Capacity To Ship Packages Within D Days](https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/) — reported Medium; Must Do. Topic tags: Array, Binary Search.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](07-searching/04-answer-greedy/README.md) · [Standalone Java](07-searching/leetcode-solutions/1011/Solution.java)

## 410

[410. Split Array Largest Sum](https://leetcode.com/problems/split-array-largest-sum/) — reported Hard; Must Do. Topic tags: Greedy, Array, Binary Search, Dynamic Programming, Prefix Sum.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](07-searching/04-answer-greedy/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 4

[4. Median of Two Sorted Arrays](https://leetcode.com/problems/median-of-two-sorted-arrays/) — reported Hard; Must Do. Topic tags: Array, Binary Search, Divide and Conquer.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](07-searching/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 31

[31. Next Permutation](https://leetcode.com/problems/next-permutation/) — reported Medium; Must Do. Topic tags: Array, Two Pointers.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](04-two-pointers/README.md) · [Standalone Java](01-arrays/leetcode-solutions/31/Solution.java)

## 45

[45. Jump Game II](https://leetcode.com/problems/jump-game-ii/) — reported Medium; Must Do. Topic tags: Greedy, Array, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](17-greedy/05-jump-frontiers/README.md) · [Standalone Java](17-greedy/leetcode-solutions/45/Solution.java)

## 55

[55. Jump Game](https://leetcode.com/problems/jump-game/) — reported Medium; Must Do. Topic tags: Greedy, Array, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](17-greedy/05-jump-frontiers/README.md) · [Standalone Java](17-greedy/leetcode-solutions/55/Solution.java)

## 134

[134. Gas Station](https://leetcode.com/problems/gas-station/) — reported Medium; Must Do. Topic tags: Greedy, Array.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](17-greedy/06-gas-candy/README.md) · [Standalone Java](17-greedy/leetcode-solutions/134/Solution.java)

## 135

[135. Candy](https://leetcode.com/problems/candy/) — reported Hard; Must Do. Topic tags: Greedy, Array.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](17-greedy/06-gas-candy/README.md) · [Standalone Java](17-greedy/leetcode-solutions/135/Solution.java)

## 406

[406. Queue Reconstruction by Height](https://leetcode.com/problems/queue-reconstruction-by-height/) — reported Medium; Must Do. Topic tags: Binary Indexed Tree, Segment Tree, Array, Sorting.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](23-advanced-data-structures/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 435

[435. Non-overlapping Intervals](https://leetcode.com/problems/non-overlapping-intervals/) — reported Medium; Must Do. Topic tags: Greedy, Array, Dynamic Programming, Sorting.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](17-greedy/02-interval-resources/README.md) · [Standalone Java](17-greedy/leetcode-solutions/435/Solution.java)

## 452

[452. Minimum Number of Arrows to Burst Balloons](https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/) — reported Medium; Must Do. Topic tags: Greedy, Array, Sorting.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](08-sorting/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 763

[763. Partition Labels](https://leetcode.com/problems/partition-labels/) — reported Medium; Must Do. Topic tags: Greedy, Hash Table, Two Pointers, String.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](04-two-pointers/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 90

[90. Subsets II](https://leetcode.com/problems/subsets-ii/) — reported Medium; Must Do. Topic tags: Bit Manipulation, Array, Backtracking.

1. **Observation:** What is one partial choice, and when is it invalid or complete?
2. **Pattern:** Generate all legal next choices while maintaining a path invariant.
3. **Next step:** Restore mutable state after recursion and copy returned paths; justify pruning rather than guessing it.

[Instruction](16-backtracking/02-subsets-permutations/README.md) · [Standalone Java](16-backtracking/leetcode-solutions/90/Solution.java)

## 47

[47. Permutations II](https://leetcode.com/problems/permutations-ii/) — reported Medium; Must Do. Topic tags: Array, Backtracking, Sorting.

1. **Observation:** What is one partial choice, and when is it invalid or complete?
2. **Pattern:** Generate all legal next choices while maintaining a path invariant.
3. **Next step:** Restore mutable state after recursion and copy returned paths; justify pruning rather than guessing it.

[Instruction](16-backtracking/02-subsets-permutations/README.md) · [Standalone Java](16-backtracking/leetcode-solutions/47/Solution.java)

## 77

[77. Combinations](https://leetcode.com/problems/combinations/) — reported Medium; Must Do. Topic tags: Backtracking.

1. **Observation:** What is one partial choice, and when is it invalid or complete?
2. **Pattern:** Generate all legal next choices while maintaining a path invariant.
3. **Next step:** Restore mutable state after recursion and copy returned paths; justify pruning rather than guessing it.

[Instruction](16-backtracking/03-combinations-sums/README.md) · [Standalone Java](16-backtracking/leetcode-solutions/77/Solution.java)

## 216

[216. Combination Sum III](https://leetcode.com/problems/combination-sum-iii/) — reported Medium; Must Do. Topic tags: Array, Backtracking.

1. **Observation:** What is one partial choice, and when is it invalid or complete?
2. **Pattern:** Generate all legal next choices while maintaining a path invariant.
3. **Next step:** Restore mutable state after recursion and copy returned paths; justify pruning rather than guessing it.

[Instruction](16-backtracking/03-combinations-sums/README.md) · [Standalone Java](16-backtracking/leetcode-solutions/216/Solution.java)

## 37

[37. Sudoku Solver](https://leetcode.com/problems/sudoku-solver/) — reported Hard; Must Do. Topic tags: Array, Hash Table, Backtracking, Matrix, Algorithm X, Dancing Links.

1. **Observation:** What is one partial choice, and when is it invalid or complete?
2. **Pattern:** Generate all legal next choices while maintaining a path invariant.
3. **Next step:** Restore mutable state after recursion and copy returned paths; justify pruning rather than guessing it.

[Instruction](16-backtracking/05-sudoku-csp/README.md) · [Standalone Java](16-backtracking/leetcode-solutions/37/Solution.java)

## 17

[17. Letter Combinations of a Phone Number](https://leetcode.com/problems/letter-combinations-of-a-phone-number/) — reported Medium; Recommended. Topic tags: Hash Table, String, Backtracking.

1. **Observation:** What is one partial choice, and when is it invalid or complete?
2. **Pattern:** Generate all legal next choices while maintaining a path invariant.
3. **Next step:** Restore mutable state after recursion and copy returned paths; justify pruning rather than guessing it.

[Instruction](16-backtracking/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 140

[140. Word Break II](https://leetcode.com/problems/word-break-ii/) — reported Hard; Advanced. Topic tags: Trie, Memoization, Array, Hash Table, String, Dynamic Programming, Backtracking.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](20-tries/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 93

[93. Restore IP Addresses](https://leetcode.com/problems/restore-ip-addresses/) — reported Medium; Recommended. Topic tags: String, Backtracking.

1. **Observation:** What is one partial choice, and when is it invalid or complete?
2. **Pattern:** Generate all legal next choices while maintaining a path invariant.
3. **Next step:** Restore mutable state after recursion and copy returned paths; justify pruning rather than guessing it.

[Instruction](16-backtracking/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 113

[113. Path Sum II](https://leetcode.com/problems/path-sum-ii/) — reported Medium; Recommended. Topic tags: Tree, Depth-First Search, Backtracking, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/11-tree-paths/README.md) · [Standalone Java](13-trees/leetcode-solutions/113/Solution.java)

## 437

[437. Path Sum III](https://leetcode.com/problems/path-sum-iii/) — reported Medium; Recommended. Topic tags: Tree, Depth-First Search, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/11-tree-paths/README.md) · [Standalone Java](13-trees/leetcode-solutions/437/Solution.java)

## 543

[543. Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/) — reported Easy; Recommended. Topic tags: Tree, Depth-First Search, Binary Tree, Tree DP.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/07-bottom-up-metrics/README.md) · [Standalone Java](13-trees/leetcode-solutions/543/Solution.java)

## 572

[572. Subtree of Another Tree](https://leetcode.com/problems/subtree-of-another-tree) — reported Easy; Recommended. Topic tags: Tree, Depth-First Search, Binary Tree, String Matching, Hash Function.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/12-tree-relations/README.md) · [Standalone Java](13-trees/leetcode-solutions/572/Solution.java)

## 101

[101. Symmetric Tree](https://leetcode.com/problems/symmetric-tree/) — reported Easy; Recommended. Topic tags: Tree, Depth-First Search, Breadth-First Search, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/12-tree-relations/README.md) · [Standalone Java](13-trees/leetcode-solutions/101/Solution.java)

## 100

[100. Same Tree](https://leetcode.com/problems/same-tree/) — reported Easy; Recommended. Topic tags: Tree, Depth-First Search, Breadth-First Search, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/12-tree-relations/README.md) · [Standalone Java](13-trees/leetcode-solutions/100/Solution.java)

## 112

[112. Path Sum](https://leetcode.com/problems/path-sum/) — reported Easy; Recommended. Topic tags: Tree, Depth-First Search, Breadth-First Search, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/11-tree-paths/README.md) · [Standalone Java](13-trees/leetcode-solutions/112/Solution.java)

## 116

[116. Populating Next Right Pointers in Each Node](https://leetcode.com/problems/populating-next-right-pointers-in-each-node/) — reported Medium; Recommended. Topic tags: Tree, Depth-First Search, Breadth-First Search, Linked List, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 117

[117. Populating Next Right Pointers in Each Node II](https://leetcode.com/problems/populating-next-right-pointers-in-each-node-ii/) — reported Medium; Recommended. Topic tags: Tree, Depth-First Search, Breadth-First Search, Linked List, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 114

[114. Flatten Binary Tree to Linked List](https://leetcode.com/problems/flatten-binary-tree-to-linked-list/) — reported Medium; Recommended. Topic tags: Stack, Tree, Depth-First Search, Linked List, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/13-tree-transformations/README.md) · [Standalone Java](13-trees/leetcode-solutions/114/Solution.java)

## 129

[129. Sum Root to Leaf Numbers](https://leetcode.com/problems/sum-root-to-leaf-numbers/) — reported Medium; Recommended. Topic tags: Tree, Depth-First Search, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 450

[450. Delete Node in a BST](https://leetcode.com/problems/delete-node-in-a-bst/) — reported Medium; Recommended. Topic tags: Tree, Binary Search Tree, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](14-binary-search-trees/01-search-update/README.md) · [Standalone Java](14-binary-search-trees/leetcode-solutions/450/Solution.java)

## 173

[173. Binary Search Tree Iterator](https://leetcode.com/problems/binary-search-tree-iterator/) — reported Medium; Recommended. Topic tags: Stack, Tree, Design, Binary Search Tree, Binary Tree, Iterator.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](14-binary-search-trees/02-order-queries/README.md) · [Standalone Java](14-binary-search-trees/leetcode-solutions/173/BSTIterator.java)

## 108

[108. Convert Sorted Array to Binary Search Tree](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/) — reported Easy; Recommended. Topic tags: Tree, Binary Search Tree, Array, Divide and Conquer, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](14-binary-search-trees/03-recovery-balanced-build/README.md) · [Standalone Java](14-binary-search-trees/leetcode-solutions/108/Solution.java)

## 109

[109. Convert Sorted List to Binary Search Tree](https://leetcode.com/problems/convert-sorted-list-to-binary-search-tree/) — reported Medium; Recommended. Topic tags: Tree, Binary Search Tree, Linked List, Divide and Conquer, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](14-binary-search-trees/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 99

[99. Recover Binary Search Tree](https://leetcode.com/problems/recover-binary-search-tree/) — reported Medium; Recommended. Topic tags: Tree, Depth-First Search, Binary Search Tree, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](14-binary-search-trees/03-recovery-balanced-build/README.md) · [Standalone Java](14-binary-search-trees/leetcode-solutions/99/Solution.java)

## 225

[225. Implement Stack using Queues](https://leetcode.com/problems/implement-stack-using-queues/) — reported Easy; Recommended. Topic tags: Stack, Design, Queue.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](12-queues-deques/02-deques-adapters/README.md) · [Standalone Java](12-queues-deques/leetcode-solutions/225/MyStack.java)

## 232

[232. Implement Queue using Stacks](https://leetcode.com/problems/implement-queue-using-stacks/) — reported Easy; Recommended. Topic tags: Stack, Design, Queue.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](12-queues-deques/02-deques-adapters/README.md) · [Standalone Java](12-queues-deques/leetcode-solutions/232/MyQueue.java)

## 394

[394. Decode String](https://leetcode.com/problems/decode-string/) — reported Medium; Recommended. Topic tags: Stack, Recursion, String.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](11-stacks/06-simulations-decoding/README.md) · [Standalone Java](11-stacks/leetcode-solutions/394/Solution.java)

## 496

[496. Next Greater Element I](https://leetcode.com/problems/next-greater-element-i/) — reported Easy; Recommended. Topic tags: Stack, Array, Hash Table, Monotonic Stack.

1. **Observation:** Which earlier candidate becomes permanently dominated by a closer candidate?
2. **Pattern:** Store indices and choose strict versus nonstrict comparisons explicitly.
3. **Next step:** Charge each pop to a unique push and derive the span/boundary from the remaining top.

[Instruction](11-stacks/04-monotonic-neighbors/README.md) · [Standalone Java](11-stacks/leetcode-solutions/496/Solution.java)

## 503

[503. Next Greater Element II](https://leetcode.com/problems/next-greater-element-ii/) — reported Medium; Recommended. Topic tags: Stack, Array, Monotonic Stack.

1. **Observation:** Which earlier candidate becomes permanently dominated by a closer candidate?
2. **Pattern:** Store indices and choose strict versus nonstrict comparisons explicitly.
3. **Next step:** Charge each pop to a unique push and derive the span/boundary from the remaining top.

[Instruction](11-stacks/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 901

[901. Online Stock Span](https://leetcode.com/problems/online-stock-span/) — reported Medium; Recommended. Topic tags: Stack, Design, Data Stream, Monotonic Stack.

1. **Observation:** Which earlier candidate becomes permanently dominated by a closer candidate?
2. **Pattern:** Store indices and choose strict versus nonstrict comparisons explicitly.
3. **Next step:** Charge each pop to a unique push and derive the span/boundary from the remaining top.

[Instruction](11-stacks/04-monotonic-neighbors/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 862

[862. Shortest Subarray with Sum at Least K](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/) — reported Hard; Advanced. Topic tags: Queue, Array, Binary Search, Prefix Sum, Sliding Window, Monotonic Queue, Heap (Priority Queue).

1. **Observation:** Can a newer candidate dominate an older one for every future window?
2. **Pattern:** Keep candidate indices in monotone value order and expire by index.
3. **Next step:** Separate removing expired front entries from discarding dominated back entries.

[Instruction](05-sliding-window/06-failure-signed/README.md) · [Standalone Java](05-sliding-window/leetcode-solutions/862/Solution.java)

## 460

[460. LFU Cache](https://leetcode.com/problems/lfu-cache/) — reported Hard; Advanced. Topic tags: Design, Hash Table, Linked List, Doubly-Linked List.

1. **Observation:** Which earlier information can be summarized as a key and value/count?
2. **Pattern:** Define precisely what entries mean before processing the current item.
3. **Next step:** Distinguish one witness from all witnesses; query/update order and multiplicity affect correctness.

[Instruction](10-linked-lists/07-lfu/README.md) · [Standalone Java](10-linked-lists/leetcode-solutions/460/LFUCache.java)

## 203

[203. Remove Linked List Elements](https://leetcode.com/problems/remove-linked-list-elements/) — reported Easy; Recommended. Topic tags: Recursion, Linked List.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](10-linked-lists/01-node-structures/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 160

[160. Intersection of Two Linked Lists](https://leetcode.com/problems/intersection-of-two-linked-lists/) — reported Easy; Recommended. Topic tags: Hash Table, Linked List, Two Pointers.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](10-linked-lists/02-reversal-cycles/README.md) · [Standalone Java](10-linked-lists/leetcode-solutions/160/Solution.java)

## 142

[142. Linked List Cycle II](https://leetcode.com/problems/linked-list-cycle-ii/) — reported Medium; Recommended. Topic tags: Hash Table, Linked List, Two Pointers, Floyd Cycle Detection.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](04-two-pointers/05-fast-slow/README.md) · [Standalone Java](04-two-pointers/leetcode-solutions/142/Solution.java)

## 148

[148. Sort List](https://leetcode.com/problems/sort-list/) — reported Medium; Recommended. Topic tags: Linked List, Two Pointers, Divide and Conquer, Sorting, Merge Sort.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](10-linked-lists/03-sorted-merges/README.md) · [Standalone Java](10-linked-lists/leetcode-solutions/148/Solution.java)

## 25

[25. Reverse Nodes in k-Group](https://leetcode.com/problems/reverse-nodes-in-k-group/) — reported Hard; Advanced. Topic tags: Recursion, Linked List.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](10-linked-lists/04-rearrangements/README.md) · [Standalone Java](10-linked-lists/leetcode-solutions/25/Solution.java)

## 61

[61. Rotate List](https://leetcode.com/problems/rotate-list/) — reported Medium; Recommended. Topic tags: Linked List, Two Pointers.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](10-linked-lists/04-rearrangements/README.md) · [Standalone Java](10-linked-lists/leetcode-solutions/61/Solution.java)

## 234

[234. Palindrome Linked List](https://leetcode.com/problems/palindrome-linked-list/) — reported Easy; Recommended. Topic tags: Stack, Recursion, Linked List, Two Pointers.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](10-linked-lists/04-rearrangements/README.md) · [Standalone Java](10-linked-lists/leetcode-solutions/234/Solution.java)

## 328

[328. Odd Even Linked List](https://leetcode.com/problems/odd-even-linked-list/) — reported Medium; Recommended. Topic tags: Linked List.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](10-linked-lists/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 287

[287. Find the Duplicate Number](https://leetcode.com/problems/find-the-duplicate-number/) — reported Medium; Recommended. Topic tags: Bit Manipulation, Array, Two Pointers, Binary Search, Floyd Cycle Detection, Pigeonhole Principle.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](04-two-pointers/05-fast-slow/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 202

[202. Happy Number](https://leetcode.com/problems/happy-number/) — reported Easy; Recommended. Topic tags: Hash Table, Math, Two Pointers, Floyd Cycle Detection.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](22-mathematics/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 136

[136. Single Number](https://leetcode.com/problems/single-number/) — reported Easy; Recommended. Topic tags: Bit Manipulation, Array.

1. **Observation:** What fixed-width bit property cancels or isolates the desired information?
2. **Pattern:** State signed versus unsigned interpretation and occurrence assumptions.
3. **Next step:** Trace zero/MIN/sign bit and distinguish wrapped, checked and clamped arithmetic.

[Instruction](21-bit-manipulation/03-xor-occurrences/README.md) · [Standalone Java](21-bit-manipulation/leetcode-solutions/136/Solution.java)

## 137

[137. Single Number II](https://leetcode.com/problems/single-number-ii/) — reported Medium; Recommended. Topic tags: Bit Manipulation, Array.

1. **Observation:** What fixed-width bit property cancels or isolates the desired information?
2. **Pattern:** State signed versus unsigned interpretation and occurrence assumptions.
3. **Next step:** Trace zero/MIN/sign bit and distinguish wrapped, checked and clamped arithmetic.

[Instruction](21-bit-manipulation/03-xor-occurrences/README.md) · [Standalone Java](21-bit-manipulation/leetcode-solutions/137/Solution.java)

## 260

[260. Single Number III](https://leetcode.com/problems/single-number-iii/) — reported Medium; Recommended. Topic tags: Bit Manipulation, Array.

1. **Observation:** What fixed-width bit property cancels or isolates the desired information?
2. **Pattern:** State signed versus unsigned interpretation and occurrence assumptions.
3. **Next step:** Trace zero/MIN/sign bit and distinguish wrapped, checked and clamped arithmetic.

[Instruction](21-bit-manipulation/03-xor-occurrences/README.md) · [Standalone Java](21-bit-manipulation/leetcode-solutions/260/Solution.java)

## 190

[190. Reverse Bits](https://leetcode.com/problems/reverse-bits/) — reported Easy; Recommended. Topic tags: Bit Manipulation, Divide and Conquer.

1. **Observation:** What fixed-width bit property cancels or isolates the desired information?
2. **Pattern:** State signed versus unsigned interpretation and occurrence assumptions.
3. **Next step:** Trace zero/MIN/sign bit and distinguish wrapped, checked and clamped arithmetic.

[Instruction](21-bit-manipulation/01-java-word-model/README.md) · [Standalone Java](21-bit-manipulation/leetcode-solutions/190/Solution.java)

## 191

[191. Number of 1 Bits](https://leetcode.com/problems/number-of-1-bits/) — reported Easy; Recommended. Topic tags: Bit Manipulation, Divide and Conquer.

1. **Observation:** What fixed-width bit property cancels or isolates the desired information?
2. **Pattern:** State signed versus unsigned interpretation and occurrence assumptions.
3. **Next step:** Trace zero/MIN/sign bit and distinguish wrapped, checked and clamped arithmetic.

[Instruction](21-bit-manipulation/02-set-bit-counts/README.md) · [Standalone Java](21-bit-manipulation/leetcode-solutions/191/Solution.java)

## 268

[268. Missing Number](https://leetcode.com/problems/missing-number/) — reported Easy; Recommended. Topic tags: Bit Manipulation, Array, Hash Table, Math, Binary Search, Sorting.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](21-bit-manipulation/03-xor-occurrences/README.md) · [Standalone Java](21-bit-manipulation/leetcode-solutions/268/Solution.java)

## 371

[371. Sum of Two Integers](https://leetcode.com/problems/sum-of-two-integers/) — reported Medium; Recommended. Topic tags: Bit Manipulation, Math.

1. **Observation:** What fixed-width bit property cancels or isolates the desired information?
2. **Pattern:** State signed versus unsigned interpretation and occurrence assumptions.
3. **Next step:** Trace zero/MIN/sign bit and distinguish wrapped, checked and clamped arithmetic.

[Instruction](21-bit-manipulation/05-bitwise-arithmetic/README.md) · [Standalone Java](21-bit-manipulation/leetcode-solutions/371/Solution.java)

## 201

[201. Bitwise AND of Numbers Range](https://leetcode.com/problems/bitwise-and-of-numbers-range/) — reported Medium; Recommended. Topic tags: Bit Manipulation.

1. **Observation:** What fixed-width bit property cancels or isolates the desired information?
2. **Pattern:** State signed versus unsigned interpretation and occurrence assumptions.
3. **Next step:** Trace zero/MIN/sign bit and distinguish wrapped, checked and clamped arithmetic.

[Instruction](21-bit-manipulation/08-word-tricks/README.md) · [Standalone Java](21-bit-manipulation/leetcode-solutions/201/Solution.java)

## 231

[231. Power of Two](https://leetcode.com/problems/power-of-two/) — reported Easy; Recommended. Topic tags: Bit Manipulation, Recursion, Math.

1. **Observation:** What fixed-width bit property cancels or isolates the desired information?
2. **Pattern:** State signed versus unsigned interpretation and occurrence assumptions.
3. **Next step:** Trace zero/MIN/sign bit and distinguish wrapped, checked and clamped arithmetic.

[Instruction](21-bit-manipulation/02-set-bit-counts/README.md) · [Standalone Java](21-bit-manipulation/leetcode-solutions/231/Solution.java)

## 50

[50. Pow(x, n)](https://leetcode.com/problems/powx-n/) — reported Medium; Recommended. Topic tags: Recursion, Math.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](22-mathematics/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 204

[204. Count Primes](https://leetcode.com/problems/count-primes/) — reported Medium; Recommended. Topic tags: Array, Math, Enumeration, Number Theory, Primality Test, Sieve, Sieve of Eratosthenes.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](22-mathematics/02-primes-sieves-factors/README.md) · [Standalone Java](22-mathematics/leetcode-solutions/204/Solution.java)

## 172

[172. Factorial Trailing Zeroes](https://leetcode.com/problems/factorial-trailing-zeroes/) — reported Medium; Recommended. Topic tags: Math.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](22-mathematics/05-exact-combinatorics/README.md) · [Standalone Java](22-mathematics/leetcode-solutions/172/Solution.java)

## 168

[168. Excel Sheet Column Title](https://leetcode.com/problems/excel-sheet-column-title/) — reported Easy; Recommended. Topic tags: Math, String.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](22-mathematics/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 171

[171. Excel Sheet Column Number](https://leetcode.com/problems/excel-sheet-column-number/) — reported Easy; Recommended. Topic tags: Math, String.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](22-mathematics/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 89

[89. Gray Code](https://leetcode.com/problems/gray-code/) — reported Medium; Recommended. Topic tags: Bit Manipulation, Math, Backtracking.

1. **Observation:** What is one partial choice, and when is it invalid or complete?
2. **Pattern:** Generate all legal next choices while maintaining a path invariant.
3. **Next step:** Restore mutable state after recursion and copy returned paths; justify pruning rather than guessing it.

[Instruction](21-bit-manipulation/07-gray-code/README.md) · [Standalone Java](21-bit-manipulation/leetcode-solutions/89/Solution.java)

## 96

[96. Unique Binary Search Trees](https://leetcode.com/problems/unique-binary-search-trees/) — reported Medium; Recommended. Topic tags: Tree, Binary Search Tree, Math, Dynamic Programming, Binary Tree.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](22-mathematics/05-exact-combinatorics/README.md) · [Standalone Java](22-mathematics/leetcode-solutions/96/Solution.java)

## 95

[95. Unique Binary Search Trees II](https://leetcode.com/problems/unique-binary-search-trees-ii/) — reported Medium; Recommended. Topic tags: Tree, Binary Search Tree, Dynamic Programming, Backtracking, Binary Tree.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](14-binary-search-trees/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 120

[120. Triangle](https://leetcode.com/problems/triangle/) — reported Medium; Recommended. Topic tags: Array, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/09-triangle-falling/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/120/Solution.java)

## 123

[123. Best Time to Buy and Sell Stock III](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/) — reported Hard; Advanced. Topic tags: Array, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/23-stock-transaction-limits/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/123/Solution.java)

## 174

[174. Dungeon Game](https://leetcode.com/problems/dungeon-game/) — reported Hard; Advanced. Topic tags: Array, Dynamic Programming, Matrix.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 354

[354. Russian Doll Envelopes](https://leetcode.com/problems/russian-doll-envelopes/) — reported Hard; Advanced. Topic tags: Array, Binary Search, Dynamic Programming, Sorting, Longest Increasing Subsequence.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 368

[368. Largest Divisible Subset](https://leetcode.com/problems/largest-divisible-subset/) — reported Medium; Recommended. Topic tags: Array, Math, Dynamic Programming, Sorting.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 377

[377. Combination Sum IV](https://leetcode.com/problems/combination-sum-iv/) — reported Medium; Recommended. Topic tags: Array, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/13-coin-variants/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/377/Solution.java)

## 403

[403. Frog Jump](https://leetcode.com/problems/frog-jump/) — reported Hard; Advanced. Topic tags: Array, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/06-frog-states/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/403/Solution.java)

## 464

[464. Can I Win](https://leetcode.com/problems/can-i-win/) — reported Medium; Recommended. Topic tags: Bit Manipulation, Memoization, Math, Dynamic Programming, Bitmask, Game Theory.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 486

[486. Predict the Winner](https://leetcode.com/problems/predict-the-winner/) — reported Medium; Recommended. Topic tags: Recursion, Minimax, Array, Math, Dynamic Programming, Game Theory, Zero-Sum Game.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/30-game-dp/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/486/Solution.java)

## 375

[375. Guess Number Higher or Lower II](https://leetcode.com/problems/guess-number-higher-or-lower-ii/) — reported Medium; Recommended. Topic tags: Minimax, Math, Dynamic Programming, Game Theory.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 330

[330. Patching Array](https://leetcode.com/problems/patching-array/) — reported Hard; Advanced. Topic tags: Greedy, Array.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](17-greedy/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 329

[329. Longest Increasing Path in a Matrix](https://leetcode.com/problems/longest-increasing-path-in-a-matrix/) — reported Hard; Advanced. Topic tags: Depth-First Search, Breadth-First Search, Graph, Topological Sort, Memoization, Array, Dynamic Programming, Directed Acyclic Graph, Matrix.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](18-graphs/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 332

[332. Reconstruct Itinerary](https://leetcode.com/problems/reconstruct-itinerary/) — reported Hard; Advanced. Topic tags: Depth-First Search, Graph, Array, String, Sorting, Eulerian Path, Eulerian Circuit, Heap (Priority Queue), Semi-Eulerian Graph.

1. **Observation:** Is the graph directed, weighted, acyclic or subject to an additional resource budget?
2. **Pattern:** Choose traversal/shortest-path/state modeling from those constraints.
3. **Next step:** State visited/dist/state meaning and include every dimension that changes future feasibility.

[Instruction](18-graphs/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 399

[399. Evaluate Division](https://leetcode.com/problems/evaluate-division/) — reported Medium; Recommended. Topic tags: Depth-First Search, Breadth-First Search, Union Find, Graph, Array, String, Shortest Path, Floyd–Warshall, Bellman–Ford.

1. **Observation:** Are the needed relationships undirected equivalence classes under additions?
2. **Pattern:** Represent components by roots and merge only distinct roots.
3. **Next step:** Use size/rank linking with compression; do not apply ordinary DSU to deletions or directed reachability.

[Instruction](18-graphs/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 721

[721. Accounts Merge](https://leetcode.com/problems/accounts-merge/) — reported Medium; Recommended. Topic tags: Depth-First Search, Breadth-First Search, Union Find, Array, Hash Table, String, Sorting.

1. **Observation:** Are the needed relationships undirected equivalence classes under additions?
2. **Pattern:** Represent components by roots and merge only distinct roots.
3. **Next step:** Use size/rank linking with compression; do not apply ordinary DSU to deletions or directed reachability.

[Instruction](18-graphs/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 778

[778. Swim in Rising Water](https://leetcode.com/problems/swim-in-rising-water/) — reported Hard; Advanced. Topic tags: Depth-First Search, Breadth-First Search, Union Find, Minimax, Array, Binary Search, Matrix, Dijkstra, Heap (Priority Queue).

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](18-graphs/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 834

[834. Sum of Distances in Tree](https://leetcode.com/problems/sum-of-distances-in-tree/) — reported Hard; Advanced. Topic tags: Tree, Depth-First Search, Graph, Dynamic Programming, Tree DP.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](13-trees/19-rerooting-distance-sums/README.md) · [Standalone Java](13-trees/leetcode-solutions/834/Solution.java)

## 847

[847. Shortest Path Visiting All Nodes](https://leetcode.com/problems/shortest-path-visiting-all-nodes/) — reported Hard; Advanced. Topic tags: Bit Manipulation, Breadth-First Search, Graph, Dynamic Programming, Bitmask.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](18-graphs/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 6

[6. Zigzag Conversion](https://leetcode.com/problems/zigzag-conversion/) — reported Medium; Recommended. Topic tags: String.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](02-strings/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 7

[7. Reverse Integer](https://leetcode.com/problems/reverse-integer/) — reported Medium; Recommended. Topic tags: Math.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](22-mathematics/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 8

[8. String to Integer (atoi)](https://leetcode.com/problems/string-to-integer-atoi/) — reported Medium; Recommended. Topic tags: String.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](02-strings/04-parsing-framing/README.md) · [Standalone Java](02-strings/leetcode-solutions/8/Solution.java)

## 9

[9. Palindrome Number](https://leetcode.com/problems/palindrome-number/) — reported Easy; Recommended. Topic tags: Math.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](22-mathematics/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 12

[12. Integer to Roman](https://leetcode.com/problems/integer-to-roman/) — reported Medium; Recommended. Topic tags: Hash Table, Math, String.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](22-mathematics/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 13

[13. Roman to Integer](https://leetcode.com/problems/roman-to-integer/) — reported Easy; Recommended. Topic tags: Hash Table, Math, String.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](22-mathematics/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 14

[14. Longest Common Prefix](https://leetcode.com/problems/longest-common-prefix/) — reported Easy; Recommended. Topic tags: Trie, Array, String.

1. **Observation:** Which prefixes must be distinguished, and what alphabet/word-ending policy is required?
2. **Pattern:** Separate exact-word endings from shared-prefix paths.
3. **Next step:** Combine traversal with the required output/state; a trie alone may not solve segmentation or board constraints.

[Instruction](02-strings/03-sequences-transformations/README.md) · [Standalone Java](02-strings/leetcode-solutions/14/Solution.java)

## 16

[16. 3Sum Closest](https://leetcode.com/problems/3sum-closest/) — reported Medium; Recommended. Topic tags: Array, Two Pointers, Sorting.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](04-two-pointers/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 18

[18. 4Sum](https://leetcode.com/problems/4sum/) — reported Medium; Recommended. Topic tags: Array, Two Pointers, Sorting.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](04-two-pointers/01-sorted-sums/README.md) · [Standalone Java](04-two-pointers/leetcode-solutions/18/Solution.java)

## 24

[24. Swap Nodes in Pairs](https://leetcode.com/problems/swap-nodes-in-pairs/) — reported Medium; Recommended. Topic tags: Recursion, Linked List.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](10-linked-lists/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 28

[28. Find the Index of the First Occurrence in a String](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/) — reported Easy; Recommended. Topic tags: Two Pointers, String, String Matching, KMP, Boyer–Moore, Extended KMP.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](02-strings/06-prefix-kmp/README.md) · [Standalone Java](02-strings/leetcode-solutions/28/Solution.java)

## 29

[29. Divide Two Integers](https://leetcode.com/problems/divide-two-integers/) — reported Medium; Recommended. Topic tags: Bit Manipulation, Math.

1. **Observation:** What fixed-width bit property cancels or isolates the desired information?
2. **Pattern:** State signed versus unsigned interpretation and occurrence assumptions.
3. **Next step:** Trace zero/MIN/sign bit and distinguish wrapped, checked and clamped arithmetic.

[Instruction](21-bit-manipulation/05-bitwise-arithmetic/README.md) · [Standalone Java](21-bit-manipulation/leetcode-solutions/29/Solution.java)

## 30

[30. Substring with Concatenation of All Words](https://leetcode.com/problems/substring-with-concatenation-of-all-words/) — reported Hard; Advanced. Topic tags: Hash Table, String, Sliding Window.

1. **Observation:** Does adding/removing a boundary affect validity monotonically?
2. **Pattern:** Maintain exactly the current window’s sum/frequencies and define when to shrink.
3. **Next step:** Negative values or a different objective may require prefixes/deques instead of the same window.

[Instruction](05-sliding-window/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 32

[32. Longest Valid Parentheses](https://leetcode.com/problems/longest-valid-parentheses/) — reported Hard; Advanced. Topic tags: Stack, String, Dynamic Programming, Parentheses.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](11-stacks/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 36

[36. Valid Sudoku](https://leetcode.com/problems/valid-sudoku/) — reported Medium; Recommended. Topic tags: Array, Hash Table, Matrix.

1. **Observation:** Which earlier information can be summarized as a key and value/count?
2. **Pattern:** Define precisely what entries mean before processing the current item.
3. **Next step:** Distinguish one witness from all witnesses; query/update order and multiplicity affect correctness.

[Instruction](03-hashing/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 38

[38. Count and Say](https://leetcode.com/problems/count-and-say/) — reported Medium; Recommended. Topic tags: String.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](02-strings/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 41

[41. First Missing Positive](https://leetcode.com/problems/first-missing-positive/) — reported Hard; Advanced. Topic tags: Array, Hash Table.

1. **Observation:** Which earlier information can be summarized as a key and value/count?
2. **Pattern:** Define precisely what entries mean before processing the current item.
3. **Next step:** Distinguish one witness from all witnesses; query/update order and multiplicity affect correctness.

[Instruction](03-hashing/README.md) · [Standalone Java](01-arrays/leetcode-solutions/41/Solution.java)

## 43

[43. Multiply Strings](https://leetcode.com/problems/multiply-strings/) — reported Medium; Recommended. Topic tags: Math, String, Simulation.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](22-mathematics/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 52

[52. N-Queens II](https://leetcode.com/problems/n-queens-ii/) — reported Hard; Advanced. Topic tags: Backtracking, Algorithm X.

1. **Observation:** What is one partial choice, and when is it invalid or complete?
2. **Pattern:** Generate all legal next choices while maintaining a path invariant.
3. **Next step:** Restore mutable state after recursion and copy returned paths; justify pruning rather than guessing it.

[Instruction](16-backtracking/04-n-queens/README.md) · [Standalone Java](16-backtracking/leetcode-solutions/52/Solution.java)

## 58

[58. Length of Last Word](https://leetcode.com/problems/length-of-last-word/) — reported Easy; Recommended. Topic tags: String.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](02-strings/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 60

[60. Permutation Sequence](https://leetcode.com/problems/permutation-sequence/) — reported Hard; Advanced. Topic tags: Recursion, Math.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](22-mathematics/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 63

[63. Unique Paths II](https://leetcode.com/problems/unique-paths-ii/) — reported Medium; Recommended. Topic tags: Array, Dynamic Programming, Matrix.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/07-grid-path-counts/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/63/Solution.java)

## 65

[65. Valid Number](https://leetcode.com/problems/valid-number/) — reported Hard; Advanced. Topic tags: String.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](02-strings/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 66

[66. Plus One](https://leetcode.com/problems/plus-one/) — reported Easy; Recommended. Topic tags: Array, Math.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](22-mathematics/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 67

[67. Add Binary](https://leetcode.com/problems/add-binary/) — reported Easy; Recommended. Topic tags: Bit Manipulation, Math, String, Simulation.

1. **Observation:** What fixed-width bit property cancels or isolates the desired information?
2. **Pattern:** State signed versus unsigned interpretation and occurrence assumptions.
3. **Next step:** Trace zero/MIN/sign bit and distinguish wrapped, checked and clamped arithmetic.

[Instruction](21-bit-manipulation/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 68

[68. Text Justification](https://leetcode.com/problems/text-justification/) — reported Hard; Advanced. Topic tags: Array, String, Simulation.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](02-strings/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 69

[69. Sqrt(x)](https://leetcode.com/problems/sqrtx/) — reported Easy; Recommended. Topic tags: Math, Binary Search, Newton's Method.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](07-searching/05-sqrt-exponential/README.md) · [Standalone Java](07-searching/leetcode-solutions/69/Solution.java)

## 71

[71. Simplify Path](https://leetcode.com/problems/simplify-path/) — reported Medium; Recommended. Topic tags: Stack, String.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](11-stacks/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 80

[80. Remove Duplicates from Sorted Array II](https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/) — reported Medium; Recommended. Topic tags: Array, Two Pointers.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](04-two-pointers/02-compaction-partition/README.md) · [Standalone Java](04-two-pointers/leetcode-solutions/80/Solution.java)

## 81

[81. Search in Rotated Sorted Array II](https://leetcode.com/problems/search-in-rotated-sorted-array-ii/) — reported Medium; Recommended. Topic tags: Array, Binary Search.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](07-searching/02-rotated-arrays/README.md) · [Standalone Java](07-searching/leetcode-solutions/81/Solution.java)

## 82

[82. Remove Duplicates from Sorted List II](https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/) — reported Medium; Recommended. Topic tags: Linked List, Two Pointers.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](10-linked-lists/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 83

[83. Remove Duplicates from Sorted List](https://leetcode.com/problems/remove-duplicates-from-sorted-list/) — reported Easy; Recommended. Topic tags: Linked List.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](10-linked-lists/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 85

[85. Maximal Rectangle](https://leetcode.com/problems/maximal-rectangle/) — reported Hard; Advanced. Topic tags: Stack, Array, Dynamic Programming, Matrix, Monotonic Stack.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](11-stacks/05-rectangles/README.md) · [Standalone Java](11-stacks/leetcode-solutions/85/Solution.java)

## 86

[86. Partition List](https://leetcode.com/problems/partition-list/) — reported Medium; Recommended. Topic tags: Linked List, Two Pointers.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](10-linked-lists/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 87

[87. Scramble String](https://leetcode.com/problems/scramble-string/) — reported Hard; Advanced. Topic tags: String, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 92

[92. Reverse Linked List II](https://leetcode.com/problems/reverse-linked-list-ii/) — reported Medium; Recommended. Topic tags: Linked List.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](10-linked-lists/04-rearrangements/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 103

[103. Binary Tree Zigzag Level Order Traversal](https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/) — reported Medium; Recommended. Topic tags: Tree, Breadth-First Search, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/09-tree-views/README.md) · [Standalone Java](13-trees/leetcode-solutions/103/Solution.java)

## 106

[106. Construct Binary Tree from Inorder and Postorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-inorder-and-postorder-traversal/) — reported Medium; Recommended. Topic tags: Tree, Array, Hash Table, Divide and Conquer, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/17-traversal-reconstruction/README.md) · [Standalone Java](13-trees/leetcode-solutions/106/Solution.java)

## 107

[107. Binary Tree Level Order Traversal II](https://leetcode.com/problems/binary-tree-level-order-traversal-ii/) — reported Medium; Recommended. Topic tags: Tree, Breadth-First Search, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 111

[111. Minimum Depth of Binary Tree](https://leetcode.com/problems/minimum-depth-of-binary-tree/) — reported Easy; Recommended. Topic tags: Tree, Depth-First Search, Breadth-First Search, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/07-bottom-up-metrics/README.md) · [Standalone Java](13-trees/leetcode-solutions/111/Solution.java)

## 118

[118. Pascal's Triangle](https://leetcode.com/problems/pascals-triangle/) — reported Easy; Recommended. Topic tags: Array, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](22-mathematics/05-exact-combinatorics/README.md) · [Standalone Java](22-mathematics/leetcode-solutions/118/Solution.java)

## 119

[119. Pascal's Triangle II](https://leetcode.com/problems/pascals-triangle-ii/) — reported Easy; Recommended. Topic tags: Array, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 122

[122. Best Time to Buy and Sell Stock II](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/) — reported Medium; Recommended. Topic tags: Greedy, Array, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/23-stock-transaction-limits/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/122/Solution.java)

## 126

[126. Word Ladder II](https://leetcode.com/problems/word-ladder-ii/) — reported Hard; Advanced. Topic tags: Breadth-First Search, Hash Table, String, Backtracking, Bidirectional Search.

1. **Observation:** What is one partial choice, and when is it invalid or complete?
2. **Pattern:** Generate all legal next choices while maintaining a path invariant.
3. **Next step:** Restore mutable state after recursion and copy returned paths; justify pruning rather than guessing it.

[Instruction](16-backtracking/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 132

[132. Palindrome Partitioning II](https://leetcode.com/problems/palindrome-partitioning-ii/) — reported Hard; Advanced. Topic tags: String, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/18-palindrome-dp/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/132/Solution.java)

## 147

[147. Insertion Sort List](https://leetcode.com/problems/insertion-sort-list/) — reported Medium; Recommended. Topic tags: Linked List, Sorting.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](08-sorting/01-elementary-shell/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 149

[149. Max Points on a Line](https://leetcode.com/problems/max-points-on-a-line/) — reported Hard; Advanced. Topic tags: Geometry, Array, Hash Table, Math, Greatest Common Divisor, Euclidean Algorithm.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](22-mathematics/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 151

[151. Reverse Words in a String](https://leetcode.com/problems/reverse-words-in-a-string/) — reported Medium; Recommended. Topic tags: Two Pointers, String.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](02-strings/03-sequences-transformations/README.md) · [Standalone Java](02-strings/leetcode-solutions/151/Solution.java)

## 154

[154. Find Minimum in Rotated Sorted Array II](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array-ii/) — reported Hard; Advanced. Topic tags: Array, Binary Search.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](07-searching/02-rotated-arrays/README.md) · [Standalone Java](07-searching/leetcode-solutions/154/Solution.java)

## 156

[156. Binary Tree Upside Down 🔒](https://leetcode.com/problems/binary-tree-upside-down/) — reported Medium; Recommended. Topic tags: Tree, Depth-First Search, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 157

[157. Read N Characters Given Read4 🔒](https://leetcode.com/problems/read-n-characters-given-read4/) — reported Easy; Recommended. Topic tags: Array, Interactive, Simulation.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](01-arrays/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 158

[158. Read N Characters Given read4 II - Call Multiple Times 🔒](https://leetcode.com/problems/read-n-characters-given-read4-ii-call-multiple-times/) — reported Hard; Advanced. Topic tags: Array, Interactive, Simulation.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](01-arrays/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 159

[159. Longest Substring with At Most Two Distinct Characters 🔒](https://leetcode.com/problems/longest-substring-with-at-most-two-distinct-characters/) — reported Medium; Recommended. Topic tags: Hash Table, String, Sliding Window.

1. **Observation:** Does adding/removing a boundary affect validity monotonically?
2. **Pattern:** Maintain exactly the current window’s sum/frequencies and define when to shrink.
3. **Next step:** Negative values or a different objective may require prefixes/deques instead of the same window.

[Instruction](05-sliding-window/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 161

[161. One Edit Distance 🔒](https://leetcode.com/problems/one-edit-distance/) — reported Medium; Recommended. Topic tags: Two Pointers, String.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](04-two-pointers/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 163

[163. Missing Ranges 🔒](https://leetcode.com/problems/missing-ranges/) — reported Easy; Recommended. Topic tags: Array.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](01-arrays/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 164

[164. Maximum Gap](https://leetcode.com/problems/maximum-gap/) — reported Medium; Recommended. Topic tags: Array, Bucket Sort, Radix Sort, Sorting, Pigeonhole Principle.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](08-sorting/05-distribution-sorts/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 165

[165. Compare Version Numbers](https://leetcode.com/problems/compare-version-numbers/) — reported Medium; Recommended. Topic tags: Two Pointers, String.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](04-two-pointers/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 166

[166. Fraction to Recurring Decimal](https://leetcode.com/problems/fraction-to-recurring-decimal/) — reported Medium; Recommended. Topic tags: Hash Table, Math, String.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](22-mathematics/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 167

[167. Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) — reported Medium; Recommended. Topic tags: Array, Two Pointers, Binary Search.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](04-two-pointers/01-sorted-sums/README.md) · [Standalone Java](04-two-pointers/leetcode-solutions/167/Solution.java)

## 170

[170. Two Sum III - Data structure design 🔒](https://leetcode.com/problems/two-sum-iii-data-structure-design/) — reported Easy; Recommended. Topic tags: Design, Array, Hash Table, Two Pointers, Data Stream.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](04-two-pointers/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 175

[175. Combine Two Tables](https://leetcode.com/problems/combine-two-tables/) — reported Easy; Recommended. Topic tags: Database.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](01-arrays/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 2536

[2536. Increment Submatrices by One](https://leetcode.com/problems/increment-submatrices-by-one/) — reported Medium; Recommended. Topic tags: Array, Matrix, Prefix Sum.

1. **Observation:** Can a range property be expressed using two cumulative states?
2. **Pattern:** Derive the exact relation between current and earlier prefixes.
3. **Next step:** Distinguish counting earlier prefixes, subtracting static sums and maintaining a monotone prefix deque.

[Instruction](06-prefix-range/03-difference-updates/README.md) · [Standalone Java](06-prefix-range/leetcode-solutions/2536/Solution.java)

## 2385

[2385. Amount of Time for Binary Tree to Be Infected](https://leetcode.com/problems/amount-of-time-for-binary-tree-to-be-infected) — reported Medium; Recommended. Topic tags: Tree, Depth-First Search, Breadth-First Search, Hash Table, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/14-ancestor-distance-index/README.md) · [Standalone Java](13-trees/leetcode-solutions/2385/Solution.java)

## 1824

[1824. Minimum Sideway Jumps](https://leetcode.com/problems/minimum-sideway-jumps/) — reported Medium; Recommended. Topic tags: Greedy, Array, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 179

[179. Largest Number](https://leetcode.com/problems/largest-number/) — reported Medium; Recommended. Topic tags: Greedy, Array, String, Sorting.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](08-sorting/07-java-selection/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 1552

[1552. Magnetic Force Between Two Balls](https://leetcode.com/problems/magnetic-force-between-two-balls/) — reported Medium; Recommended. Topic tags: Array, Binary Search, Sorting.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](07-searching/04-answer-greedy/README.md) · [Standalone Java](07-searching/leetcode-solutions/1552/Solution.java)

## 181

[181. Employees Earning More Than Their Managers](https://leetcode.com/problems/employees-earning-more-than-their-managers/) — reported Easy; Recommended. Topic tags: Database.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](01-arrays/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 182

[182. Duplicate Emails](https://leetcode.com/problems/duplicate-emails/) — reported Easy; Recommended. Topic tags: Database.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](01-arrays/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 183

[183. Customers Who Never Order](https://leetcode.com/problems/customers-who-never-order/) — reported Easy; Recommended. Topic tags: Database.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](01-arrays/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 1462

[1462. Course Schedule IV](https://leetcode.com/problems/course-schedule-iv/) — reported Medium; Recommended. Topic tags: Depth-First Search, Breadth-First Search, Graph, Topological Sort.

1. **Observation:** Is the graph directed, weighted, acyclic or subject to an additional resource budget?
2. **Pattern:** Choose traversal/shortest-path/state modeling from those constraints.
3. **Next step:** State visited/dist/state meaning and include every dimension that changes future feasibility.

[Instruction](18-graphs/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 185

[185. Department Top Three Salaries](https://leetcode.com/problems/department-top-three-salaries/) — reported Hard; Advanced. Topic tags: Database.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](01-arrays/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 1456

[1456. Maximum Number of Vowels in a Substring of Given Length](https://leetcode.com/problems/maximum-number-of-vowels-in-a-substring-of-given-length/) — reported Medium; Recommended. Topic tags: String, Sliding Window.

1. **Observation:** Does adding/removing a boundary affect validity monotonically?
2. **Pattern:** Maintain exactly the current window’s sum/frequencies and define when to shrink.
3. **Next step:** Negative values or a different objective may require prefixes/deques instead of the same window.

[Instruction](05-sliding-window/01-fixed-variable/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 187

[187. Repeated DNA Sequences](https://leetcode.com/problems/repeated-dna-sequences/) — reported Medium; Recommended. Topic tags: Bit Manipulation, Hash Table, String, Sliding Window, Hash Function, Rolling Hash, Boyer–Moore, Extended KMP.

1. **Observation:** Does adding/removing a boundary affect validity monotonically?
2. **Pattern:** Maintain exactly the current window’s sum/frequencies and define when to shrink.
3. **Next step:** Negative values or a different objective may require prefixes/deques instead of the same window.

[Instruction](02-strings/08-hashing-rabin-karp/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 1438

[1438. Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit](https://leetcode.com/problems/longest-continuous-subarray-with-absolute-diff-less-than-or-equal-to-limit/) — reported Medium; Recommended. Topic tags: Queue, Array, Ordered Set, Sliding Window, Monotonic Queue, Heap (Priority Queue).

1. **Observation:** Can a newer candidate dominate an older one for every future window?
2. **Pattern:** Keep candidate indices in monotone value order and expire by index.
3. **Next step:** Separate removing expired front entries from discarding dominated back entries.

[Instruction](05-sliding-window/05-monotonic-deque/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 193

[193. Valid Phone Numbers](https://leetcode.com/problems/valid-phone-numbers/) — reported Easy; Recommended. Topic tags: Shell.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](01-arrays/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 1334

[1334. Find the City With the Smallest Number of Neighbors at a Threshold Distance](https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/) — reported Medium; Recommended. Topic tags: Graph, Dynamic Programming, Shortest Path, Dijkstra, Floyd–Warshall, Bellman–Ford.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](18-graphs/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 195

[195. Tenth Line](https://leetcode.com/problems/tenth-line/) — reported Easy; Recommended. Topic tags: Shell.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](01-arrays/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 196

[196. Delete Duplicate Emails](https://leetcode.com/problems/delete-duplicate-emails/) — reported Easy; Recommended. Topic tags: Database.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](01-arrays/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 197

[197. Rising Temperature](https://leetcode.com/problems/rising-temperature/) — reported Easy; Recommended. Topic tags: Database.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](01-arrays/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 205

[205. Isomorphic Strings](https://leetcode.com/problems/isomorphic-strings/) — reported Easy; Recommended. Topic tags: Hash Table, String.

1. **Observation:** Which earlier information can be summarized as a key and value/count?
2. **Pattern:** Define precisely what entries mean before processing the current item.
3. **Next step:** Distinguish one witness from all witnesses; query/update order and multiplicity affect correctness.

[Instruction](03-hashing/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 209

[209. Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/) — reported Medium; Recommended. Topic tags: Array, Binary Search, Prefix Sum, Sliding Window.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](05-sliding-window/01-fixed-variable/README.md) · [Standalone Java](05-sliding-window/leetcode-solutions/209/Solution.java)

## 214

[214. Shortest Palindrome](https://leetcode.com/problems/shortest-palindrome/) — reported Hard; Advanced. Topic tags: String, String Matching, Manacher, Hash Function, Rolling Hash, KMP, Extended KMP.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](02-strings/06-prefix-kmp/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 217

[217. Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) — reported Easy; Recommended. Topic tags: Array, Hash Table, Sorting.

1. **Observation:** Which earlier information can be summarized as a key and value/count?
2. **Pattern:** Define precisely what entries mean before processing the current item.
3. **Next step:** Distinguish one witness from all witnesses; query/update order and multiplicity affect correctness.

[Instruction](03-hashing/01-tables-chaining/README.md) · [Standalone Java](01-arrays/leetcode-solutions/217/Solution.java)

## 218

[218. The Skyline Problem](https://leetcode.com/problems/the-skyline-problem/) — reported Hard; Advanced. Topic tags: Binary Indexed Tree, Segment Tree, Array, Divide and Conquer, Ordered Set, Sorting, Sweep Line, Heap (Priority Queue).

1. **Observation:** Which candidate must be repeatedly selected as current best?
2. **Pattern:** Define the heap comparison key and what stale entries mean.
3. **Next step:** State heap size, tie policy and whether updates insert new versions or remove existing entries.

[Instruction](23-advanced-data-structures/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 219

[219. Contains Duplicate II](https://leetcode.com/problems/contains-duplicate-ii/) — reported Easy; Recommended. Topic tags: Array, Hash Table, Sliding Window.

1. **Observation:** Does adding/removing a boundary affect validity monotonically?
2. **Pattern:** Maintain exactly the current window’s sum/frequencies and define when to shrink.
3. **Next step:** Negative values or a different objective may require prefixes/deques instead of the same window.

[Instruction](03-hashing/03-java-keys-order/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 220

[220. Contains Duplicate III](https://leetcode.com/problems/contains-duplicate-iii/) — reported Hard; Advanced. Topic tags: Array, Bucket Sort, Ordered Set, Sorting, Sliding Window.

1. **Observation:** Does adding/removing a boundary affect validity monotonically?
2. **Pattern:** Maintain exactly the current window’s sum/frequencies and define when to shrink.
3. **Next step:** Negative values or a different objective may require prefixes/deques instead of the same window.

[Instruction](05-sliding-window/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 1314

[1314. Matrix Block Sum](https://leetcode.com/problems/matrix-block-sum/) — reported Medium; Recommended. Topic tags: Array, Matrix, Prefix Sum.

1. **Observation:** Can a range property be expressed using two cumulative states?
2. **Pattern:** Derive the exact relation between current and earlier prefixes.
3. **Next step:** Distinguish counting earlier prefixes, subtracting static sums and maintaining a monotone prefix deque.

[Instruction](06-prefix-range/04-two-dimensional-prefix/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 1310

[1310. XOR Queries of a Subarray](https://leetcode.com/problems/xor-queries-of-a-subarray/) — reported Medium; Recommended. Topic tags: Bit Manipulation, Array, Prefix Sum.

1. **Observation:** Can a range property be expressed using two cumulative states?
2. **Pattern:** Derive the exact relation between current and earlier prefixes.
3. **Next step:** Distinguish counting earlier prefixes, subtracting static sums and maintaining a monotone prefix deque.

[Instruction](06-prefix-range/01-prefix-relations/README.md) · [Standalone Java](06-prefix-range/leetcode-solutions/1310/Solution.java)

## 224

[224. Basic Calculator](https://leetcode.com/problems/basic-calculator/) — reported Hard; Advanced. Topic tags: Stack, Recursion, Math, String.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](11-stacks/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 1292

[1292. Maximum Side Length of a Square with Sum Less than or Equal to Threshold](https://leetcode.com/problems/maximum-side-length-of-a-square-with-sum-less-than-or-equal-to-threshold/) — reported Medium; Recommended. Topic tags: Array, Binary Search, Matrix, Prefix Sum.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](06-prefix-range/04-two-dimensional-prefix/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 228

[228. Summary Ranges](https://leetcode.com/problems/summary-ranges/) — reported Easy; Recommended. Topic tags: Array.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](01-arrays/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 229

[229. Majority Element II](https://leetcode.com/problems/majority-element-ii/) — reported Medium; Recommended. Topic tags: Array, Hash Table, Counting, Sorting, Boyer-Moore Voting.

1. **Observation:** Which earlier information can be summarized as a key and value/count?
2. **Pattern:** Define precisely what entries mean before processing the current item.
3. **Next step:** Distinguish one witness from all witnesses; query/update order and multiplicity affect correctness.

[Instruction](08-sorting/README.md) · [Standalone Java](01-arrays/leetcode-solutions/229/Solution.java)

## 233

[233. Number of Digit One](https://leetcode.com/problems/number-of-digit-one/) — reported Hard; Advanced. Topic tags: Recursion, Math, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 1268

[1268. Search Suggestions System](https://leetcode.com/problems/search-suggestions-system/) — reported Medium; Recommended. Topic tags: Trie, Array, String, Binary Search, Sorting, Heap (Priority Queue).

1. **Observation:** Which prefixes must be distinguished, and what alphabet/word-ending policy is required?
2. **Pattern:** Separate exact-word endings from shared-prefix paths.
3. **Next step:** Combine traversal with the required output/state; a trie alone may not solve segmentation or board constraints.

[Instruction](20-tries/02-map-dictionary-memory/README.md) · [Standalone Java](20-tries/leetcode-solutions/1268/Solution.java)

## 240

[240. Search a 2D Matrix II](https://leetcode.com/problems/search-a-2d-matrix-ii/) — reported Medium; Recommended. Topic tags: Array, Binary Search, Divide and Conquer, Matrix.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](07-searching/README.md) · [Standalone Java](01-arrays/leetcode-solutions/240/Solution.java)

## 1167

[1167. Minimum Cost to Connect Sticks](https://leetcode.com/problems/minimum-cost-to-connect-sticks) — reported Medium; Recommended. Topic tags: Greedy, Array, Heap (Priority Queue).

1. **Observation:** Which candidate must be repeatedly selected as current best?
2. **Pattern:** Define the heap comparison key and what stale entries mean.
3. **Next step:** State heap size, tie policy and whether updates insert new versions or remove existing entries.

[Instruction](15-heaps/06-scheduling-greedy-lazy/README.md) · [Standalone Java](15-heaps/leetcode-solutions/1167/Solution.java)

## 243

[243. Shortest Word Distance 🔒](https://leetcode.com/problems/shortest-word-distance/) — reported Easy; Recommended. Topic tags: Array, String.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](02-strings/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 1109

[1109. Corporate Flight Bookings](https://leetcode.com/problems/corporate-flight-bookings/) — reported Medium; Recommended. Topic tags: Array, Prefix Sum.

1. **Observation:** Can a range property be expressed using two cumulative states?
2. **Pattern:** Derive the exact relation between current and earlier prefixes.
3. **Next step:** Distinguish counting earlier prefixes, subtracting static sums and maintaining a monotone prefix deque.

[Instruction](06-prefix-range/03-difference-updates/README.md) · [Standalone Java](06-prefix-range/leetcode-solutions/1109/Solution.java)

## 1094

[1094. Car Pooling](https://leetcode.com/problems/car-pooling/) — reported Medium; Recommended. Topic tags: Array, Prefix Sum, Sorting, Simulation, Heap (Priority Queue).

1. **Observation:** Can a range property be expressed using two cumulative states?
2. **Pattern:** Derive the exact relation between current and earlier prefixes.
3. **Next step:** Distinguish counting earlier prefixes, subtracting static sums and maintaining a monotone prefix deque.

[Instruction](06-prefix-range/06-sweep-line/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 246

[246. Strobogrammatic Number 🔒](https://leetcode.com/problems/strobogrammatic-number/) — reported Easy; Recommended. Topic tags: Hash Table, Two Pointers, String.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](04-two-pointers/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 986

[986. Interval List Intersections](https://leetcode.com/problems/interval-list-intersections/) — reported Medium; Recommended. Topic tags: Array, Two Pointers, Sweep Line.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](04-two-pointers/README.md) · [Standalone Java](01-arrays/leetcode-solutions/986/Solution.java)

## 248

[248. Strobogrammatic Number III 🔒](https://leetcode.com/problems/strobogrammatic-number-iii/) — reported Hard; Advanced. Topic tags: Recursion, Array, String.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](02-strings/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 974

[974. Subarray Sums Divisible by K](https://leetcode.com/problems/subarray-sums-divisible-by-k/) — reported Medium; Recommended. Topic tags: Array, Hash Table, Prefix Sum.

1. **Observation:** Can a range property be expressed using two cumulative states?
2. **Pattern:** Derive the exact relation between current and earlier prefixes.
3. **Next step:** Distinguish counting earlier prefixes, subtracting static sums and maintaining a monotone prefix deque.

[Instruction](03-hashing/05-prefix-relations/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 931

[931. Minimum Falling Path Sum](https://leetcode.com/problems/minimum-falling-path-sum/) — reported Medium; Recommended. Topic tags: Array, Dynamic Programming, Matrix.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/09-triangle-falling/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/931/Solution.java)

## 912

[912. Sort an Array](https://leetcode.com/problems/sort-an-array/) — reported Medium; Recommended. Topic tags: Array, Divide and Conquer, Bucket Sort, Counting Sort, Radix Sort, Sorting, Heap (Priority Queue), Merge Sort.

1. **Observation:** Which candidate must be repeatedly selected as current best?
2. **Pattern:** Define the heap comparison key and what stale entries mean.
3. **Next step:** State heap size, tie policy and whether updates insert new versions or remove existing entries.

[Instruction](08-sorting/04-heap-sort/README.md) · [Standalone Java](08-sorting/leetcode-solutions/912/Solution.java)

## 252

[252. Meeting Rooms 🔒](https://leetcode.com/problems/meeting-rooms/) — reported Easy; Recommended. Topic tags: Array, Sorting, Quick Sort.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](08-sorting/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 253

[253. Meeting Rooms II 🔒](https://leetcode.com/problems/meeting-rooms-ii/) — reported Medium; Recommended. Topic tags: Greedy, Array, Two Pointers, Prefix Sum, Sorting, Heap (Priority Queue).

1. **Observation:** Can a range property be expressed using two cumulative states?
2. **Pattern:** Derive the exact relation between current and earlier prefixes.
3. **Next step:** Distinguish counting earlier prefixes, subtracting static sums and maintaining a monotone prefix deque.

[Instruction](15-heaps/06-scheduling-greedy-lazy/README.md) · [Standalone Java](15-heaps/leetcode-solutions/253/Solution.java)

## 904

[904. Fruit Into Baskets](https://leetcode.com/problems/fruit-into-baskets/) — reported Medium; Recommended. Topic tags: Array, Hash Table, Sliding Window.

1. **Observation:** Does adding/removing a boundary affect validity monotonically?
2. **Pattern:** Maintain exactly the current window’s sum/frequencies and define when to shrink.
3. **Next step:** Negative values or a different objective may require prefixes/deques instead of the same window.

[Instruction](05-sliding-window/02-distinct-counts/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 863

[863. All Nodes Distance K in Binary Tree](https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree) — reported Medium; Recommended. Topic tags: Tree, Depth-First Search, Breadth-First Search, Hash Table, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/14-ancestor-distance-index/README.md) · [Standalone Java](13-trees/leetcode-solutions/863/Solution.java)

## 852

[852. Peak Index in a Mountain Array](https://leetcode.com/problems/peak-index-in-a-mountain-array/) — reported Medium; Recommended. Topic tags: Array, Binary Search, Ternary Search.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](07-searching/03-peaks-ternary/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 257

[257. Binary Tree Paths](https://leetcode.com/problems/binary-tree-paths/) — reported Easy; Recommended. Topic tags: Tree, Depth-First Search, String, Backtracking, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 258

[258. Add Digits](https://leetcode.com/problems/add-digits/) — reported Easy; Recommended. Topic tags: Math, Number Theory, Simulation.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](22-mathematics/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 785

[785. Is Graph Bipartite](https://leetcode.com/problems/is-graph-bipartite/) — reported Medium; Recommended. Topic tags: Depth-First Search, Breadth-First Search, Union Find, Graph, Graph Coloring, Bipartite Graph.

1. **Observation:** Are the needed relationships undirected equivalence classes under additions?
2. **Pattern:** Represent components by roots and merge only distinct roots.
3. **Next step:** Use size/rank linking with compression; do not apply ordinary DSU to deletions or directed reachability.

[Instruction](18-graphs/07-components-cycles-coloring/README.md) · [Standalone Java](18-graphs/leetcode-solutions/785/Solution.java)

## 740

[740. Delete and Earn](https://leetcode.com/problems/delete-and-earn/) — reported Medium; Recommended. Topic tags: Array, Hash Table, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 262

[262. Trips and Users](https://leetcode.com/problems/trips-and-users/) — reported Hard; Advanced. Topic tags: Database.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](01-arrays/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 263

[263. Ugly Number](https://leetcode.com/problems/ugly-number/) — reported Easy; Recommended. Topic tags: Math.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](22-mathematics/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 735

[735. Asteroid Collision](https://leetcode.com/problems/asteroid-collision/) — reported Medium; Recommended. Topic tags: Stack, Array, Simulation.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](11-stacks/06-simulations-decoding/README.md) · [Standalone Java](11-stacks/leetcode-solutions/735/Solution.java)

## 265

[265. Paint House II 🔒](https://leetcode.com/problems/paint-house-ii/) — reported Hard; Advanced. Topic tags: Array, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 266

[266. Palindrome Permutation 🔒](https://leetcode.com/problems/palindrome-permutation/) — reported Easy; Recommended. Topic tags: Bit Manipulation, Hash Table, String.

1. **Observation:** What fixed-width bit property cancels or isolates the desired information?
2. **Pattern:** State signed versus unsigned interpretation and occurrence assumptions.
3. **Next step:** Trace zero/MIN/sign bit and distinguish wrapped, checked and clamped arithmetic.

[Instruction](21-bit-manipulation/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 714

[714. Best Time to Buy and Sell Stock with Transaction Fee](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-transaction-fee/) — reported Medium; Recommended. Topic tags: Greedy, Array, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/24-stock-fee-cooldown/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/714/Solution.java)

## 269

[269. Alien Dictionary 🔒](https://leetcode.com/problems/alien-dictionary/) — reported Hard; Advanced. Topic tags: Depth-First Search, Breadth-First Search, Graph, Topological Sort, Array, String, Directed Acyclic Graph.

1. **Observation:** Is the graph directed, weighted, acyclic or subject to an additional resource budget?
2. **Pattern:** Choose traversal/shortest-path/state modeling from those constraints.
3. **Next step:** State visited/dist/state meaning and include every dimension that changes future feasibility.

[Instruction](18-graphs/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 270

[270. Closest Binary Search Tree Value 🔒](https://leetcode.com/problems/closest-binary-search-tree-value/) — reported Easy; Recommended. Topic tags: Tree, Depth-First Search, Binary Search Tree, Binary Search, Binary Tree.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](14-binary-search-trees/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 713

[713. Subarray Product Less Than K](https://leetcode.com/problems/subarray-product-less-than-k/) — reported Medium; Recommended. Topic tags: Array, Binary Search, Prefix Sum, Sliding Window.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](05-sliding-window/04-positive-products/README.md) · [Standalone Java](05-sliding-window/leetcode-solutions/713/Solution.java)

## 272

[272. Closest Binary Search Tree Value II 🔒](https://leetcode.com/problems/closest-binary-search-tree-value-ii/) — reported Hard; Advanced. Topic tags: Stack, Tree, Depth-First Search, Binary Search Tree, Two Pointers, Binary Tree, Heap (Priority Queue).

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](14-binary-search-trees/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 273

[273. Integer to English Words](https://leetcode.com/problems/integer-to-english-words/) — reported Hard; Advanced. Topic tags: Recursion, Math, String.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](22-mathematics/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 707

[707. Design Linked List](https://leetcode.com/problems/design-linked-list/) — reported Medium; Recommended. Topic tags: Design, Linked List.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](10-linked-lists/01-node-structures/README.md) · [Standalone Java](10-linked-lists/leetcode-solutions/707/MyLinkedList.java)

## 701

[701. Insert into a Binary Search Tree](https://leetcode.com/problems/insert-into-a-binary-search-tree) — reported Medium; Recommended. Topic tags: Tree, Binary Search Tree, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](14-binary-search-trees/01-search-update/README.md) · [Standalone Java](14-binary-search-trees/leetcode-solutions/701/Solution.java)

## 673

[673. Number of Longest Increasing Subsequence](https://leetcode.com/problems/number-of-longest-increasing-subsequence/) — reported Medium; Recommended. Topic tags: Binary Indexed Tree, Segment Tree, Array, Dynamic Programming, Longest Increasing Subsequence.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/21-lis-counts/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/673/Solution.java)

## 662

[662. Maximum Width of Binary Tree](https://leetcode.com/problems/maximum-width-of-binary-tree) — reported Medium; Recommended. Topic tags: Tree, Depth-First Search, Breadth-First Search, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/10-positional-width/README.md) · [Standalone Java](13-trees/leetcode-solutions/662/Solution.java)

## 278

[278. First Bad Version](https://leetcode.com/problems/first-bad-version/) — reported Easy; Recommended. Topic tags: Binary Search, Interactive.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](07-searching/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 641

[641. Design Circular Deque](https://leetcode.com/problems/design-circular-deque) — reported Medium; Recommended. Topic tags: Design, Queue, Array, Linked List.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](12-queues-deques/02-deques-adapters/README.md) · [Standalone Java](12-queues-deques/leetcode-solutions/641/MyCircularDeque.java)

## 622

[622. Design Circular Queue](https://leetcode.com/problems/design-circular-queue) — reported Medium; Recommended. Topic tags: Design, Queue, Array, Linked List.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](12-queues-deques/01-fifo-representations/README.md) · [Standalone Java](12-queues-deques/leetcode-solutions/622/MyCircularQueue.java)

## 282

[282. Expression Add Operators](https://leetcode.com/problems/expression-add-operators/) — reported Hard; Advanced. Topic tags: Math, String, Backtracking.

1. **Observation:** What is one partial choice, and when is it invalid or complete?
2. **Pattern:** Generate all legal next choices while maintaining a path invariant.
3. **Next step:** Restore mutable state after recursion and copy returned paths; justify pruning rather than guessing it.

[Instruction](16-backtracking/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 567

[567. Permutation in String](https://leetcode.com/problems/permutation-in-string/) — reported Medium; Recommended. Topic tags: Hash Table, Two Pointers, String, Sliding Window.

1. **Observation:** Does adding/removing a boundary affect validity monotonically?
2. **Pattern:** Maintain exactly the current window’s sum/frequencies and define when to shrink.
3. **Next step:** Negative values or a different objective may require prefixes/deques instead of the same window.

[Instruction](05-sliding-window/03-frequency-windows/README.md) · [Standalone Java](05-sliding-window/leetcode-solutions/567/Solution.java)

## 542

[542. 01 Matrix](https://leetcode.com/problems/01-matrix/) — reported Medium; Recommended. Topic tags: Breadth-First Search, Array, Dynamic Programming, Matrix.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](12-queues-deques/05-breadth-first-frontiers/README.md) · [Standalone Java](12-queues-deques/leetcode-solutions/542/Solution.java)

## 516

[516. Longest Palindromic Subsequence](https://leetcode.com/problems/longest-palindromic-subsequence/) — reported Medium; Recommended. Topic tags: String, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/18-palindrome-dp/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/516/Solution.java)

## 491

[491. Non-decreasing Subsequences](https://leetcode.com/problems/non-decreasing-subsequences/) — reported Medium; Recommended. Topic tags: Bit Manipulation, Array, Hash Table, Backtracking.

1. **Observation:** What is one partial choice, and when is it invalid or complete?
2. **Pattern:** Generate all legal next choices while maintaining a path invariant.
3. **Next step:** Restore mutable state after recursion and copy returned paths; justify pruning rather than guessing it.

[Instruction](16-backtracking/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 454

[454. 4Sum II](https://leetcode.com/problems/4sum-ii/) — reported Medium; Recommended. Topic tags: Array, Hash Table.

1. **Observation:** Which earlier information can be summarized as a key and value/count?
2. **Pattern:** Define precisely what entries mean before processing the current item.
3. **Next step:** Distinguish one witness from all witnesses; query/update order and multiplicity affect correctness.

[Instruction](03-hashing/04-frequency-complements/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 1480

[1480. Running Sum of 1d Array](https://leetcode.com/problems/running-sum-of-1d-array/) — reported Easy; Recommended. Topic tags: Array, Prefix Sum.

1. **Observation:** Can a range property be expressed using two cumulative states?
2. **Pattern:** Derive the exact relation between current and earlier prefixes.
3. **Next step:** Distinguish counting earlier prefixes, subtracting static sums and maintaining a monotone prefix deque.

[Instruction](06-prefix-range/01-prefix-relations/README.md) · [Standalone Java](06-prefix-range/leetcode-solutions/1480/Solution.java)

## 443

[443. String Compression](https://leetcode.com/problems/string-compression/) — reported Medium; Recommended. Topic tags: Two Pointers, String.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](02-strings/04-parsing-framing/README.md) · [Standalone Java](02-strings/leetcode-solutions/443/Solution.java)

## 292

[292. Nim Game](https://leetcode.com/problems/nim-game/) — reported Easy; Recommended. Topic tags: Brainteaser, Minimax, Math, Game Theory, Nim Game, Impartial Game.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](22-mathematics/08-probability-nim-grundy/README.md) · [Standalone Java](22-mathematics/leetcode-solutions/292/Solution.java)

## 1122

[1122. Relative Sort Array](https://leetcode.com/problems/relative-sort-array/) — reported Easy; Recommended. Topic tags: Array, Hash Table, Bubble Sort, Counting Sort, Sorting, Quick Sort.

1. **Observation:** Which earlier information can be summarized as a key and value/count?
2. **Pattern:** Define precisely what entries mean before processing the current item.
3. **Next step:** Distinguish one witness from all witnesses; query/update order and multiplicity affect correctness.

[Instruction](08-sorting/05-distribution-sorts/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 438

[438. Find All Anagrams in a String](https://leetcode.com/problems/find-all-anagrams-in-a-string/) — reported Medium; Recommended. Topic tags: Hash Table, String, Sliding Window.

1. **Observation:** Does adding/removing a boundary affect validity monotonically?
2. **Pattern:** Maintain exactly the current window’s sum/frequencies and define when to shrink.
3. **Next step:** Negative values or a different objective may require prefixes/deques instead of the same window.

[Instruction](05-sliding-window/03-frequency-windows/README.md) · [Standalone Java](05-sliding-window/leetcode-solutions/438/Solution.java)

## 296

[296. Best Meeting Point 🔒](https://leetcode.com/problems/best-meeting-point/) — reported Hard; Advanced. Topic tags: Array, Math, Matrix, Sorting.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](22-mathematics/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 430

[430. Flatten a Multilevel Doubly Linked List](https://leetcode.com/problems/flatten-a-multilevel-doubly-linked-list/) — reported Medium; Recommended. Topic tags: Depth-First Search, Linked List, Doubly-Linked List.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](10-linked-lists/05-topology-copies/README.md) · [Standalone Java](10-linked-lists/leetcode-solutions/430/Solution.java)

## 421

[421. Maximum XOR of Two Numbers in an Array](https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/) — reported Medium; Recommended. Topic tags: Bit Manipulation, Trie, Array, Hash Table.

1. **Observation:** Which prefixes must be distinguished, and what alphabet/word-ending policy is required?
2. **Pattern:** Separate exact-word endings from shared-prefix paths.
3. **Next step:** Combine traversal with the required output/state; a trie alone may not solve segmentation or board constraints.

[Instruction](21-bit-manipulation/06-prefix-maximum-xor/README.md) · [Standalone Java](21-bit-manipulation/leetcode-solutions/421/Solution.java)

## 301

[301. Remove Invalid Parentheses](https://leetcode.com/problems/remove-invalid-parentheses/) — reported Hard; Advanced. Topic tags: Breadth-First Search, String, Backtracking.

1. **Observation:** What is one partial choice, and when is it invalid or complete?
2. **Pattern:** Generate all legal next choices while maintaining a path invariant.
3. **Next step:** Restore mutable state after recursion and copy returned paths; justify pruning rather than guessing it.

[Instruction](16-backtracking/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 302

[302. Smallest Rectangle Enclosing Black Pixels 🔒](https://leetcode.com/problems/smallest-rectangle-enclosing-black-pixels/) — reported Hard; Advanced. Topic tags: Depth-First Search, Breadth-First Search, Array, Binary Search, Matrix.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](07-searching/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 305

[305. Number of Islands II 🔒](https://leetcode.com/problems/number-of-islands-ii/) — reported Hard; Advanced. Topic tags: Union Find, Array, Hash Table.

1. **Observation:** Are the needed relationships undirected equivalence classes under additions?
2. **Pattern:** Represent components by roots and merge only distinct roots.
3. **Next step:** Use size/rank linking with compression; do not apply ordinary DSU to deletions or directed reachability.

[Instruction](18-graphs/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 380

[380. Insert Delete GetRandom O(1)](https://leetcode.com/problems/insert-delete-getrandom-o1/) — reported Medium; Recommended. Topic tags: Design, Array, Hash Table, Math, Randomized.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](03-hashing/08-hash-designs/README.md) · [Standalone Java](03-hashing/leetcode-solutions/380/RandomizedSet.java)

## 337

[337. House Robber III](https://leetcode.com/problems/house-robber-iii/) — reported Medium; Recommended. Topic tags: Tree, Depth-First Search, Dynamic Programming, Binary Tree, Tree DP.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](13-trees/18-tree-dynamic-programming/README.md) · [Standalone Java](13-trees/leetcode-solutions/337/Solution.java)

## 317

[317. Shortest Distance from All Buildings 🔒](https://leetcode.com/problems/shortest-distance-from-all-buildings/) — reported Hard; Advanced. Topic tags: Breadth-First Search, Array, Matrix.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](01-arrays/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 321

[321. Create Maximum Number](https://leetcode.com/problems/create-maximum-number/) — reported Hard; Advanced. Topic tags: Stack, Greedy, Array, Two Pointers, Monotonic Stack.

1. **Observation:** Which earlier candidate becomes permanently dominated by a closer candidate?
2. **Pattern:** Store indices and choose strict versus nonstrict comparisons explicitly.
3. **Next step:** Charge each pop to a unique push and derive the span/boundary from the remaining top.

[Instruction](11-stacks/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 938

[938. Range Sum of BST](https://leetcode.com/problems/range-sum-of-bst) — reported Easy; Recommended. Topic tags: Tree, Depth-First Search, Binary Search Tree, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](14-binary-search-trees/02-order-queries/README.md) · [Standalone Java](14-binary-search-trees/leetcode-solutions/938/Solution.java)

## 335

[335. Self Crossing](https://leetcode.com/problems/self-crossing/) — reported Hard; Advanced. Topic tags: Geometry, Array, Math.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](22-mathematics/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 2290

[2290. Minimum Obstacle Removal to Reach Corner](https://leetcode.com/problems/minimum-obstacle-removal-to-reach-corner/) — reported Hard; Advanced. Topic tags: Breadth-First Search, Graph, Array, Matrix, Shortest Path, Dijkstra, Heap (Priority Queue), 0-1 BFS.

1. **Observation:** Is the graph directed, weighted, acyclic or subject to an additional resource budget?
2. **Pattern:** Choose traversal/shortest-path/state modeling from those constraints.
3. **Next step:** State visited/dist/state meaning and include every dimension that changes future feasibility.

[Instruction](18-graphs/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 876

[876. Middle of the Linked List](https://leetcode.com/problems/middle-of-the-linked-list/) — reported Easy; Recommended. Topic tags: Linked List, Two Pointers.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](04-two-pointers/05-fast-slow/README.md) · [Standalone Java](04-two-pointers/leetcode-solutions/876/Solution.java)

## 344

[344. Reverse String](https://leetcode.com/problems/reverse-string/) — reported Easy; Recommended. Topic tags: Two Pointers, String.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](09-recursion-divide-conquer/03-arrays-strings/README.md) · [Standalone Java](09-recursion-divide-conquer/leetcode-solutions/344/Solution.java)

## 796

[796. Rotate String](https://leetcode.com/problems/rotate-string/) — reported Easy; Recommended. Topic tags: String, String Matching.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](02-strings/03-sequences-transformations/README.md) · [Standalone Java](02-strings/leetcode-solutions/796/Solution.java)

## 706

[706. Design HashMap](https://leetcode.com/problems/design-hashmap/) — reported Easy; Recommended. Topic tags: Design, Array, Hash Table, Linked List, Hash Function.

1. **Observation:** Which earlier information can be summarized as a key and value/count?
2. **Pattern:** Define precisely what entries mean before processing the current item.
3. **Next step:** Distinguish one witness from all witnesses; query/update order and multiplicity affect correctness.

[Instruction](03-hashing/01-tables-chaining/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 705

[705. Design HashSet](https://leetcode.com/problems/design-hashset/) — reported Easy; Recommended. Topic tags: Design, Array, Hash Table, Linked List, Hash Function.

1. **Observation:** Which earlier information can be summarized as a key and value/count?
2. **Pattern:** Define precisely what entries mean before processing the current item.
3. **Next step:** Distinguish one witness from all witnesses; query/update order and multiplicity affect correctness.

[Instruction](03-hashing/01-tables-chaining/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 703

[703. Kth Largest Element in a Stream](https://leetcode.com/problems/kth-largest-element-in-a-stream/) — reported Easy; Recommended. Topic tags: Tree, Design, Binary Search Tree, Binary Tree, Data Stream, Heap (Priority Queue).

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](15-heaps/03-top-k/README.md) · [Standalone Java](15-heaps/leetcode-solutions/703/KthLargest.java)

## 1489

[1489. Find Critical and Pseudo-Critical Edges in Minimum Spanning Tree](https://leetcode.com/problems/find-critical-and-pseudo-critical-edges-in-minimum-spanning-tree/) — reported Hard; Advanced. Topic tags: Union Find, Graph, Kruskal, Minimum Spanning Tree, Prim, Sorting, Strongly Connected Component, Borůvka.

1. **Observation:** Are the needed relationships undirected equivalence classes under additions?
2. **Pattern:** Represent components by roots and merge only distinct roots.
3. **Next step:** Use size/rank linking with compression; do not apply ordinary DSU to deletions or directed reachability.

[Instruction](18-graphs/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 1483

[1483. Kth Ancestor of a Tree Node](https://leetcode.com/problems/kth-ancestor-of-a-tree-node) — reported Hard; Advanced. Topic tags: Bit Manipulation, Tree, Depth-First Search, Breadth-First Search, Design, Binary Search, Dynamic Programming, Binary Lifting.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](13-trees/15-euler-binary-lifting/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 700

[700. Search in a Binary Search Tree](https://leetcode.com/problems/search-in-a-binary-search-tree) — reported Easy; Recommended. Topic tags: Tree, Binary Search Tree, Binary Tree.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](14-binary-search-trees/01-search-update/README.md) · [Standalone Java](14-binary-search-trees/leetcode-solutions/700/Solution.java)

## 1368

[1368. Minimum Cost to Make at Least One Valid Path in a Grid](https://leetcode.com/problems/minimum-cost-to-make-at-least-one-valid-path-in-a-grid/) — reported Hard; Advanced. Topic tags: Breadth-First Search, Graph, Array, Matrix, Shortest Path, Dijkstra, Heap (Priority Queue), 0-1 BFS.

1. **Observation:** Is the graph directed, weighted, acyclic or subject to an additional resource budget?
2. **Pattern:** Choose traversal/shortest-path/state modeling from those constraints.
3. **Next step:** State visited/dist/state meaning and include every dimension that changes future feasibility.

[Instruction](18-graphs/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 367

[367. Valid Perfect Square](https://leetcode.com/problems/valid-perfect-square/) — reported Easy; Recommended. Topic tags: Math, Binary Search.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](07-searching/05-sqrt-exponential/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 643

[643. Maximum Average Subarray I](https://leetcode.com/problems/maximum-average-subarray-i/) — reported Easy; Recommended. Topic tags: Array, Sliding Window.

1. **Observation:** Does adding/removing a boundary affect validity monotonically?
2. **Pattern:** Maintain exactly the current window’s sum/frequencies and define when to shrink.
3. **Next step:** Negative values or a different objective may require prefixes/deques instead of the same window.

[Instruction](05-sliding-window/01-fixed-variable/README.md) · [Standalone Java](05-sliding-window/leetcode-solutions/643/Solution.java)

## 381

[381. Insert Delete GetRandom O(1) - Duplicates allowed](https://leetcode.com/problems/insert-delete-getrandom-o1-duplicates-allowed/) — reported Hard; Advanced. Topic tags: Design, Array, Hash Table, Math, Randomized.

1. **Observation:** What exact identity transforms the search into arithmetic?
2. **Pattern:** State number domains, divisibility conditions and zero conventions before applying it.
3. **Next step:** Bound intermediate values; use exact modular multiplication or BigInteger when necessary.

[Instruction](03-hashing/08-hash-designs/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 541

[541. Reverse String II](https://leetcode.com/problems/reverse-string-ii/) — reported Easy; Recommended. Topic tags: Two Pointers, String.

1. **Observation:** Which ordering allows one endpoint move to discard candidates safely?
2. **Pattern:** Prove why the discarded side cannot contain a missed answer.
3. **Next step:** Handle duplicates, distinct indices and mutation/index recovery if sorting is used.

[Instruction](02-strings/01-java-text/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 509

[509. Fibonacci Number](https://leetcode.com/problems/fibonacci-number/) — reported Easy; Recommended. Topic tags: Recursion, Memoization, Math, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](19-dynamic-programming/04-memo-tabulation/README.md) · [Standalone Java](19-dynamic-programming/leetcode-solutions/509/Solution.java)

## 459

[459. Repeated Substring Pattern](https://leetcode.com/problems/repeated-substring-pattern/) — reported Easy; Recommended. Topic tags: String, String Matching, KMP, Extended KMP.

1. **Observation:** What are all valid candidates under the exact contract?
2. **Pattern:** Write a correct baseline and identify its repeated work.
3. **Next step:** Define the retained state and prove the optimized decision preserves all valid answers.

[Instruction](02-strings/06-prefix-kmp/README.md) · [Standalone Java](02-strings/leetcode-solutions/459/Solution.java)

## 1044

[1044. Longest Duplicate Substring](https://leetcode.com/problems/longest-duplicate-substring/) — reported Hard; Advanced. Topic tags: String, Binary Search, Suffix Array, Suffix Tree, Sliding Window, Hash Function, Rolling Hash, Boyer–Moore, Extended KMP, Suffix Automato.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](02-strings/08-hashing-rabin-karp/README.md) · No standalone adapter for this candidate; use the linked concept and derive its specific contract.

## 392

[392. Is Subsequence](https://leetcode.com/problems/is-subsequence/) — reported Easy; Recommended. Topic tags: Two Pointers, String, Dynamic Programming.

1. **Observation:** Which past choices affect future legal moves? Define the state before selecting a table.
2. **Pattern:** Write a complete recurrence, base cases and evaluation order.
3. **Next step:** Check whether a rolling update reads the previous layer or accidentally reuses this layer.

[Instruction](02-strings/03-sequences-transformations/README.md) · [Standalone Java](02-strings/leetcode-solutions/392/Solution.java)

## 448

[448. Find All Numbers Disappeared in an Array](https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/) — reported Easy; Recommended. Topic tags: Array, Hash Table.

1. **Observation:** Which earlier information can be summarized as a key and value/count?
2. **Pattern:** Define precisely what entries mean before processing the current item.
3. **Next step:** Distinguish one witness from all witnesses; query/update order and multiplicity affect correctness.

[Instruction](03-hashing/README.md) · [Standalone Java](01-arrays/leetcode-solutions/448/Solution.java)

## 992

[992. Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/) — reported Hard; Advanced. Topic tags: Array, Hash Table, Counting, Sliding Window.

1. **Observation:** Does adding/removing a boundary affect validity monotonically?
2. **Pattern:** Maintain exactly the current window’s sum/frequencies and define when to shrink.
3. **Next step:** Negative values or a different objective may require prefixes/deques instead of the same window.

[Instruction](05-sliding-window/02-distinct-counts/README.md) · [Standalone Java](05-sliding-window/leetcode-solutions/992/Solution.java)

## 987

[987. Vertical Order Traversal of a Binary Tree](https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree) — reported Hard; Advanced. Topic tags: Tree, Depth-First Search, Breadth-First Search, Hash Table, Binary Tree, Sorting.

1. **Observation:** Does the answer combine independent child summaries or require ancestor/path context?
2. **Pattern:** Write the summary returned by a subtree and its base case.
3. **Next step:** Distinguish node identity from value, account for height/stack and include a degenerate chain.

[Instruction](13-trees/09-tree-views/README.md) · [Standalone Java](13-trees/leetcode-solutions/987/Solution.java)

## 493

[493. Reverse Pairs](https://leetcode.com/problems/reverse-pairs/) — reported Hard; Advanced. Topic tags: Binary Indexed Tree, Segment Tree, Array, Binary Search, Divide and Conquer, Ordered Set, Treap, Merge Sort.

1. **Observation:** What quantity is ordered, or which feasibility predicate is monotone?
2. **Pattern:** State a half-open partition invariant and a strictly shrinking unknown interval.
3. **Next step:** Handle duplicate boundaries and absent-result position before dereferencing the returned index.

[Instruction](08-sorting/06-order-pair-counts/README.md) · [Standalone Java](08-sorting/leetcode-solutions/493/Solution.java)

