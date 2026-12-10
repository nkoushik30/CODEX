# References and Research Notes

External metadata is treated as volatile. Verify title, ID, difficulty, tags, access requirements and canonical URL at the official source before marking a problem verified. No LeetCode problem should be called verified merely because its URL looks plausible.

## Primary problem source

- [LeetCode Problemset](https://leetcode.com/problemset/)
- [LeetCode 75](https://leetcode.com/studyplan/leetcode-75/)
- [Top Interview 150](https://leetcode.com/studyplan/top-interview-150/)
- [Binary Search study plan](https://leetcode.com/studyplan/binary-search/)
- [Graph Theory study plan](https://leetcode.com/studyplan/graph-theory/)
- [Dynamic Programming study plan](https://leetcode.com/studyplan/dynamic-programming/)

## Algorithm and data-structure references

- [CP-Algorithms](https://cp-algorithms.com/)
- [Princeton Algorithms, 4th edition resources](https://algs4.cs.princeton.edu/)
- [VisuAlgo](https://visualgo.net/en)
- [GeeksforGeeks DSA portal](https://www.geeksforgeeks.org/)
- [NeetCode roadmap](https://neetcode.io/roadmap)

## Java and Markdown

- [Java 17 API documentation](https://docs.oracle.com/en/java/javase/17/docs/api/)
- [OpenJDK Java language and library documentation](https://docs.oracle.com/en/java/)
- [GitHub Markdown diagrams](https://docs.github.com/en/get-started/writing-on-github/working-with-advanced-formatting/creating-diagrams)

## Verification log

| Source/data | Checked on | Result |
|---|---|---|
| External links and live LeetCode metadata | Not yet checked in this generation | Unverified; do not infer live availability or difficulty from local files. |

## Retrieved reference snapshots — 2026-12-09

- [Pinned CP-Algorithms repository revision](https://github.com/cp-algorithms/cp-algorithms/tree/9392ad98aabadd2bc2feab65b91881918dfe560e): Bellman–Ford, Floyd–Warshall, 0–1 BFS and Kruskal source articles were retrieved through raw GitHub and read to cross-check the graph lessons' recurrence/ordering assumptions. Direct cp-algorithms.com access returned proxy HTTP 403.
- [Pinned OpenJDK 17u ArrayDeque source](https://github.com/openjdk/jdk17u/blob/fc0500fdcd9a31d4c7292a2fc98a5e68ade21e4a/src/java.base/share/classes/java/util/ArrayDeque.java): retrieved and read. It corroborates null rejection, lack of thread safety, amortized endpoint costs and linear arbitrary-search/removal exceptions. Direct Oracle documentation access returned proxy HTTP 403.
- [Pinned doocs/leetcode revision](https://github.com/doocs/leetcode/tree/d48ee9565dbee85b98dd8289ef4f85d3cd8a5527): 675 secondary metadata records were retrieved; 400 were curated into the handbook. Only identifiers, titles, URLs, tags, reported difficulties and provenance are retained. Explanations and implementations here are original. Current official LeetCode verification remains pending for every record; unknown access/premium status is recorded as null.

[Source retrieval receipts](research/source-checks.json) store HTTP result, byte count and SHA-256 for research snapshots. [Secondary metadata pool](research/secondary-problem-pool.json) and [curated problem data](problems.json) preserve the source revision and checked date. These receipts are successful retrievals, not proof that every live external link or metadata field was verified officially.

## Array-source cross-checks — 2026-12-09

Retrieved/read the pinned [Princeton Quick.java](https://github.com/kevin-wayne/algs4/blob/7bb62c32f03fec900f0cc796a548ab992feffe4e/src/main/java/edu/princeton/cs/algs4/Quick.java) selection loop and [CP-Algorithms kth-statistic article](https://github.com/cp-algorithms/cp-algorithms/blob/9392ad98aabadd2bc2feab65b91881918dfe560e/src/sequences/k-th.md). They use different partition/index conventions from this handbook; their shared interval/rank reasoning and need for randomization support the independent three-way implementation and expected-time discussion. Third-party implementation bodies are not copied into the repository.

Retrieved/read pinned [OpenJDK17 ArrayList.java](https://github.com/openjdk/jdk17u/blob/fc0500fdcd9a31d4c7292a2fc98a5e68ade21e4a/src/java.base/share/classes/java/util/ArrayList.java) grow/size methods and [Math.java](https://github.com/openjdk/jdk17u/blob/fc0500fdcd9a31d4c7292a2fc98a5e68ade21e4a/src/java.base/share/classes/java/lang/Math.java) floorMod source/docs. The teaching dynamic array doubles capacity; actual ArrayList preferred growth is implementation-specific and is not asserted to be identical. floorMod behavior is cross-checked against actual Java17 execution. The source receipt file now records these four additional snapshots alongside the earlier five.

## Stack expression parsing

Retrieved/read the pinned [CP-Algorithms expression-parsing article](https://github.com/cp-algorithms/cp-algorithms/blob/9392ad98aabadd2bc2feab65b91881918dfe560e/src/string/expression_parsing.md) on2026-12-09. It explains reverse Polish evaluation, precedence and right associativity. The handbook's original Java parser uses a deliberately binary-only checked-long grammar; the article's unary extension is discussed as a different grammar rather than silently claimed implemented. Original generated-tree/BigInteger tests validate conversions/evaluation. [Exact retrieval receipt](research/source-checks.json).

## Queue breadth-first reference cross-check

Retrieved/read pinned [CP-Algorithms BFS](https://github.com/cp-algorithms/cp-algorithms/blob/9392ad98aabadd2bc2feab65b91881918dfe560e/src/graph/breadth-first-search.md) on2026-12-09. Its conceptual description and C++queue use FIFO. The pinned Java illustration calls LinkedList.push/pop at the same end,which instead gives LIFO; the handbook uses original addLast/removeFirst code and an explicit shortest-distance counterexample regression. Independent Floyd-Warshall/source-minimum and Manhattan oracles cross-check behavior. [Receipt](research/source-checks.json).

## Binary lifting and subtree intervals

Retrieved/read pinned [CP-Algorithms LCA/binary lifting](https://github.com/cp-algorithms/cp-algorithms/blob/9392ad98aabadd2bc2feab65b91881918dfe560e/src/graph/lca_binary_lifting.md) on2026-12-09. It explains power-of-two ancestors, ancestor tests and depth-alignment queries. The original Java index uses iterative entry-only half-open subtree intervals and captured topology; these differ from the reference's classic two-event clock. Independent parent-chain, subtree-enumeration and all-pairs BFS tests check the actual conventions. [Receipt](research/source-checks.json).

## Treap conventions and multiway teaching structures

Retrieved/read pinned [CP-Algorithms treap](https://github.com/cp-algorithms/cp-algorithms/blob/9392ad98aabadd2bc2feab65b91881918dfe560e/src/data_structures/treap.md) concepts/split/merge/erase sections on2026-12-09. Its max-priority and inclusive split convention differ from the original Java implementation's unsigned min-priority and<p split. The private-node AVL/LLRB and in-memory B/B+ implementations have original proofs and independent TreeSet/structural tests;no disk-engine behavior or copied TreeMap implementation is claimed. [Receipt](research/source-checks.json).

## Huffman greedy merge cross-check

Retrieved/read pinned [Princeton Huffman](https://github.com/kevin-wayne/algs4/blob/7bb62c32f03fec900f0cc796a548ab992feffe4e/src/main/java/edu/princeton/cs/algs4/Huffman.java) on2026-12-09. It combines the two least frequent trees and encodes with a trie. The original handbook model instead exposes explicit textual bit strings, deterministic minimum-symbol ties, BigInteger frequency sums/costs, iterative code-table traversal and a decoded-output cap. Its one-symbol alphabet uses code0 so an external decoded-length field is unnecessary. It does not implement the reference's binary file framing. An independent full-prefix-tree subset DP checks optimal weighted length on small alphabets; roundtrips check model behavior. [Receipt](research/source-checks.json).

## Graph foundations and iterative ownership

Retrieved/read pinned CP-Algorithms [DFS](https://github.com/cp-algorithms/cp-algorithms/blob/9392ad98aabadd2bc2feab65b91881918dfe560e/src/graph/depth-first-search.md), [topological order](https://github.com/cp-algorithms/cp-algorithms/blob/9392ad98aabadd2bc2feab65b91881918dfe560e/src/graph/topological-sort.md), [Dijkstra](https://github.com/cp-algorithms/cp-algorithms/blob/9392ad98aabadd2bc2feab65b91881918dfe560e/src/graph/dijkstra.md) and [DSU](https://github.com/cp-algorithms/cp-algorithms/blob/9392ad98aabadd2bc2feab65b91881918dfe560e/src/data_structures/disjoint_set_union.md) on2026-12-09. Original GraphCore uses immutable edge-ID multigraph snapshots, explicit DFS frames, lazy-heap exact BigInteger distances and separate unreachable nulls. Its undirected parent-edge handling covers parallel edges/self-loops; the bidirectional BFS uses reverse edges and complete layers. DisjointSets implements both rank/size and iterative full compression; the inverse-Ackermann amortized theorem is cited, not claimed reproved in full. Independent Floyd/assignment/label-model/fixed-point tests check actual conventions. [Receipts](research/source-checks.json).

## SCC, low-link and Euler references

Retrieved/read pinned CP-Algorithms SCC/Kosaraju, bridge-searching, cutpoints and Euler-path articles on2026-12-09. [Receipts](research/source-checks.json) contain exact source URLs/digests. Original Java GraphConnectivity uses explicit suspension frames for Kosaraju/Tarjan/low-links and stable parent edge IDs for multigraphs. Tarjan's active-component stack is distinguished from its DFS frame stack. Hierholzer returns both vertex and edge-ID witnesses, validates all edges consumed and supports directed imbalance as well as undirected odd degree. FunctionalGraph's indegree peel, cycle lists and long-jump modulo logic are original and checked against first-repeat enumeration; no unrecorded external verification is claimed.

## Residual flow and matching cross-checks

Retrieved/read pinned CP-Algorithms Ford–Fulkerson/Edmonds–Karp, Dinic and Kuhn matching articles on2026-12-09;58actual [receipts](research/source-checks.json) now record research. Original GraphFlows uses separate paired residual arcs for parallel/antiparallel input, iterative searches/blocking paths, checked long residuals, BigInteger total/cut and an explicit augmentation cap. Its matching implementation is a Dinic unit-capacity reduction, not a copied Kuhn routine. A* uses a proved consistent-potential transformation to nonnegative Dijkstra; Held–Karp uses original exact subset DP and permutation-oracle validation. No additional unrecorded A*/TSP source retrieval is claimed.

## DP states and update direction

Retrieved/read pinned CP-Algorithms DP introduction and knapsack on2026-12-10; [receipts](research/source-checks.json) record exact sources. They motivate repeated-state sharing and distinguish descending0/1 from ascending unlimited-capacity updates. Original Java examples use exact BigInteger counts/costs, explicit recursive teaching caps, both frog variants and separate signed grid/triangle/falling contracts. Independent tiling-combination, route-tree and exhaustive obstacle models validate behavior instead of copying the recurrence as an oracle.931 metadata was extracted from the first5000 bytes of a pinned doocs secondary page; title/difficulty/tags are secondary, official/access/premium remain unverified.

## Monotone subsequences and stock-state contracts

Retrieved/read pinned CP LIS on2026-12-10, including ending-state recurrence, minimal-tail dominance, reconstruction and count limitations. [Receipt](research/source-checks.json) records full article digest. Original Java uses strict full-int comparisons, parent indices and exact indexed counts; ordinary one-tail summaries are not claimed sufficient for counting. Stock(day,sells,holding) derivations and fee/cooldown machines are original, cross-checked with exhaustive action trees.714 metadata was extracted from an actually read pinned secondary header; official/access/premium unverified.

## Mathematics and final advanced material — 2026-12-10

Pinned CP-Algorithms primality, generalized Chinese Remainder Theorem and binary exponentiation articles were retrieved and read; exact URLs/digests/dates are in [source-checks.json](research/source-checks.json). Original mathematics code uses the seven fixed Miller–Rabin bases, exact Bézout/CRT arithmetic and explicit zero/modulus conventions. Advanced range/suffix/tree structures, optimization/transform examples and interview/revision explanations are original derivations; no additional unperformed research or execution is claimed. Existing textbook/reference links provide further context, with live access/verification limits preserved.
