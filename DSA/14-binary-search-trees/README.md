# Chapter 14 — Binary Search Trees

Eight A–O lessons cover22 base topics with six original Java17 examples/suites,ten isolated judge adapters,paired traces,proofs and separate exercises/answers. Instructional coverage remains subject to the final per-topic audit.

| Lesson | Scope | Complete Java |
|---|---|---|
| [1.Search/update](01-search-update/README.md) | Strict properties,search,insert,transplant deletion | [BstAlgorithms](examples/BstAlgorithms.java) |
| [2.Ordered queries](02-order-queries/README.md) | Extrema,bounds,validation,kth,range,LCA,iterator | [BstAlgorithms](examples/BstAlgorithms.java) |
| [3.Recovery/build](03-recovery-balanced-build/README.md) | Swapped-key repair with rollback,balanced sorted construction | [BstAlgorithms](examples/BstAlgorithms.java) |
| [4.AVL/rotations](04-avl-rotations/README.md) | Height balance,updates,cached rank/select | [BalancedSets](examples/BalancedSets.java) |
| [5.Red-black](05-red-black/README.md) | LLRB colors,black height,top-down deletion | [RedBlackSet](examples/RedBlackSet.java) |
| [6.B/B+ trees](06-multiway-btrees/README.md) | Occupancy,splits,borrow/merge,linked-leaf ranges | [BTreeSet](examples/BTreeSet.java),[BPlusSet](examples/BPlusSet.java) |
| [7.Treaps](07-treaps/README.md) | Randomized heap priorities,consuming split/join | [BalancedSets](examples/BalancedSets.java) |
| [8.Ordered maps/apps](08-ordered-map-applications/README.md) | Comparator order,calendar,counted window floors | [OrderedApplications](examples/OrderedApplications.java) |

```mermaid
flowchart TD
    A[Define strict key and ownership policies] --> B[Search and update by subtree order]
    B --> C[Validate global bounds and iterator order]
    B --> D[Maintain height, color or priority invariants]
    D --> E[AVL, red-black or treap repairs]
    B --> F[Multiway occupancy and separator invariants]
    F --> G[B-tree data or B+ linked-leaf ranges]
    C --> H[Ordered-map navigation and rank applications]
```

Core keys are unique ints;absence uses OptionalInt/null as explicitly documented. Basic operations trust proper strict BST input;validate checks ownership/order. Caller must retain returned roots. Basic deletion transplants identities;private balanced-set nodes expose only content. Basic recovery uses mutable keys and rolls back failed repairs. Iterators require stable structure/keys and are not fail-fast. AVL/red-black guarantee logarithmic update height;treaps have expected bounds and linear worst case. B/B+ APIs are in-memory teaching structures,not disk engines. Calendar uses half-open long endpoints;window floors retain duplicate counts.

From repository root:

```sh
mkdir -p /tmp/dsa-bst-all
javac --release 17 -Xlint:all -Werror -d /tmp/dsa-bst-all DSA/14-binary-search-trees/examples/*.java DSA/14-binary-search-trees/tests/*.java
java -cp /tmp/dsa-bst-all BstChecks
java -cp /tmp/dsa-bst-all BalancedSetChecks
java -cp /tmp/dsa-bst-all RedBlackChecks
java -cp /tmp/dsa-bst-all BTreeChecks
java -cp /tmp/dsa-bst-all BPlusChecks
java -cp /tmp/dsa-bst-all OrderedApplicationChecks
```

Models use TreeSet/sorted lists,exact removed identities,random swaps/rollback,all small red-black permutations,treap split/join models,multiway occupancy/leaf-depth/separator/link audits,interval rescans and window rescans. Full validation isolates [ten judge interfaces](leetcode-solutions/README.md),including conventional BSTIterator.java. No online acceptance is claimed.

[Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Problems](PROBLEMS.md) · [Cheat sheet](CHEAT_SHEET.md) · [Revision](REVISION.md).

Pinned OpenJDK TreeMap and CP-Algorithms treap references were retrieved/read;[receipts](../research/source-checks.json),[research limitations](../REFERENCES.md). Conventions differ explicitly:our treap uses unsigned min-priority and split<p,while the cited article illustrates max-priority and another boundary. Implementations/proofs/tests are original;official metadata/access remain unverified.

[Previous: trees](../13-trees/README.md) · [Handbook](../README.md) · [Next: heaps](../15-heaps/README.md)

<!-- generated-chapter-index -->

## Complete subtopic index

- [Strict BST search, insertion and identity-preserving deletion](01-search-update/README.md)
- [Bounds, global validation, ranks, ranges, BST LCA and lazy iteration](02-order-queries/README.md)
- [Recovering two swapped BST keys and building a balanced tree from sorted input](03-recovery-balanced-build/README.md)
- [AVL balance, rotations, deletion repair and cached order statistics](04-avl-rotations/README.md)
- [Left-leaning red-black sets: colors, black height and top-down deletion](05-red-black/README.md)
- [B-trees and B+ trees: occupancy, splits, deletion repair and leaf ranges](06-multiway-btrees/README.md)
- [Treaps: randomized priorities, rotations, split/merge and ownership](07-treaps/README.md)
- [Ordered sets/maps: comparator order, interval booking and counted windows](08-ordered-map-applications/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).
