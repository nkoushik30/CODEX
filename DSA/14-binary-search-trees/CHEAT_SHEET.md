# BST revision sheet

| Topic | Invariant / contract | Cost |
|---|---|---|
| Basic strict BST | all left<node<all right,unique ints | search/updateO(h),worstO(n) |
| Delete | transplant surviving successor;retain returned root | O(h),removed node detached |
| Bounds | floor/ceil inclusive,pred/succ strict | O(h),OptionalInt absence |
| Validate | inherited long bounds plus proper ownership | O(n)time/space |
| Lazy iterator | pending chosen spine,no mutation during iteration | O(h)space,O(1)amortized next |
| Basic kth / range |1-based traversal / inclusive pruning | O(h+k) / O(n)worst |
| Recovery / sorted build | first/last inversion / middle ranges | O(n),validated rollback / logarithmic frames |
| AVL | height difference≤1,caches exact | O(log n)worst updates/rank/select |
| LLRB | rootblack,no redright/red-red,equalblackheight | O(log n)worst updates/rank/select |
| Treap | key BST+unsigned min-priority heap | expectedlog,worstlinear;consuming split/join |
| B-tree | actual keys in every node,uniform leaf depth | O(t log_t n)CPUupdates |
| B+ | data only linked leaves,right-minimum separators | localO(t)repairs;search then output range |
| TreeMap apps | sorted navigation/comparator key equivalence | logarithmic navigation;count duplicates |

Basic Node identity policy differs from private balanced-set nodes. Diagnostic keys/valid/levels costO(n);red-black height alsoO(n). B/B+ classes are in-memory and implement no persistence. Calendar endpoints are half-open longs;window floors returnOptionalInt.

[Lessons](README.md) · [Exercises](EXERCISES.md) · [Answers](SOLUTIONS.md)
