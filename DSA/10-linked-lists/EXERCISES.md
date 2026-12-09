# Linked Lists — exercises

Attempt before [SOLUTIONS.md](SOLUTIONS.md). State topology, ownership, identity/mutation/empty/invalid policies, invariant, normal/edge traces and complexity including traversal versus known-node edit.

1. Implement encapsulated singly/doubly/circular structures and compare edits/gets/rotations with simple lists; verify size/tail/sentinel/bidirectional/cycle invariants.
2. Reverse iteratively/recursively, find upper middle, detect/locate cycles and intersect acyclic chains by identity. Include repeated values, all short cycle entries, shared/disjoint suffixes and deep iterative reversal.
3. Destructively stable-merge2/K sorted disjoint chains and merge-sort one finite list. Verify exact node order/ties, no new payload nodes, null inputs and2-node shrinking.
4. Implement removeNth, full K-groups, restore-after-palindrome, long rotation and reorder. Compare identity permutations, invalid pre-mutation rejection, removed-node detach and exact restored links.
5. Flatten unique multilevel next/child hierarchies child-first and deep-copy random pointers by map/interleaving. Compare topology, backward links, clone/source disjointness, self/cross/null targets and original restoration.
6. Implement manual sentinel/map LRU and compare all operations with map+recency-list reference; test cap0/1, existing updates, misses and every int payload.
7. Implement exact LFU with recency buckets/minimum and compare with a slow frequency/last-use scan; test tied frequency, promotion of last minimum, existing-key put and absence policies.

Full sources/oracle suites are linked in [the route](README.md). Diagnostic helpers allocate linear snapshot space; do not count them as part of core constant-workspace methods. Learner progress is not precompleted; official metadata/access/online acceptance remain unverified.
