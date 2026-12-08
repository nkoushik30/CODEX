# Data structures and algorithms interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What does Big-O describe? | Asymptotic growth in stated input measure. | Calling exact runtime. | Constants? |
| 2 | What is amortized complexity? | Average cost over operation sequence under analysis. | Confusing with average-case distribution. | Dynamic array? |
| 3 | Array access complexity? | O(1) indexed access. | Ignoring insertion shifts. | Cache locality? |
| 4 | Linked-list indexed access? | O(n) traversal. | Claiming insertion always O(1). | Locate node? |
| 5 | Hash map expected lookup? | Expected O(1) under suitable hashing. | Guaranteeing worst-case O(1). | Collision? |
| 6 | Balanced tree lookup? | O(log n). | Ignoring comparator. | Ordered range? |
| 7 | Heap property? | Parent ordered relative to children; extremum at root. | Assuming full sorted order. | Top k? |
| 8 | Stack and queue? | LIFO versus FIFO. | Mixing operation ends. | BFS uses? |
| 9 | Binary search precondition? | Monotone/sorted search range. | Applying unsorted input. | Boundaries? |
| 10 | Why safe midpoint formula? | Avoids integer addition overflow. | `(lo+hi)/2`. | Formula? |
| 11 | Merge sort complexity? | O(n log n), O(n) auxiliary. | Claiming in-place. | Stability? |
| 12 | What is stability in sorting? | Equal keys preserve original relative order. | Confusing with thread safety. | Use case? |
| 13 | BFS complexity? | O(V+E) adjacency list. | Ignoring representation. | Shortest path? |
| 14 | DFS risk? | Recursion depth/stack overflow. | Ignoring large graph. | Iterative alternative? |
| 15 | When is Dijkstra valid? | Nonnegative edge weights. | Applying with negative edges. | Alternative? |
| 16 | What is dynamic programming? | Memo/tabulation of overlapping subproblems. | Storing arbitrary recursion. | State definition? |
| 17 | When use greedy algorithm? | When choice has a proof property (e.g. exchange). | Intuition alone. | Counterexample? |
| 18 | What is a loop invariant? | Property true before/after each iteration supporting correctness. | Only testing sample. | Binary search? |
| 19 | Why compare against reference? | Differential testing can reveal implementation errors. | Trusting only expected output. | Edge cases? |
| 20 | How handle duplicates in binary search? | Define arbitrary/find-first/find-last semantics. | Leaving behavior unspecified. | Lower bound? |
| 21 | What is hash collision? | Distinct keys map to same bucket/hash region. | Assuming equals not needed. | Key contracts? |
| 22 | What can adversarial complexity cause? | CPU/memory denial of service. | Treating only correctness. | Bound input? |
| 23 | Why use top-k heap? | O(n log k) with O(k) space for small k. | Sorting all unnecessarily. | Max/min heap? |
| 24 | How test sorting? | Generated/reference and adversarial boundary arrays. | Testing only random input. | Stability? |
| 25 | What does the lab cover? | Merge sort, lower bound and BFS contract examples. | Entire DSA syllabus. | Next module? |
