# BST exercises — attempt before reading answers

Learner status:Not Started. For every task,state assumptions,invariant,two traces,time/space and a separate oracle.

1. **Search/updates:** implement unique-key search/insert/transplant deletion. Test leaf,one-child,deeper/immediate successor,root replacement,missing/duplicate keys and exact removed identity detachment.
2. **Ordered queries:** derive extrema/floor/ceil/strict predecessor/successor for present/absent/extreme keys. Validate global bounds,trace forward/reverse iterator,kth/range/LCA and absent membership.
3. **Recovery/build:** repair adjacent/separated swapped keys,rollback an unrepairable case,and build odd/even/empty sorted arrays with unique keys.
4. **AVL/rotations:** trace LL/RR/LR/RL height/size changes and deletion with a zero-balanced heavy child. Compare rank/select with sorted lists.
5. **Red-black:** trace1/2/3insertion,delete1,then delete-to-empty. Validate root color,leaning,red adjacency,black height and cached sizes after every operation.
6. **B/B+ trees:** reproduce t2keys1..8levels,delete1/4/8,force both borrow/merge directions/root collapse,and validate B+ separators/leaf ranges against TreeSet.
7. **Treaps:** reproduce seed42roots,partition at15,join consumes both owners. Check extreme pivots,invalid overlapping ranges and independent owner mutation.
8. **Ordered maps/apps:** prove calendar predecessor/successor conflict checks;test touching/extreme timestamps. Implement counted-window floors with duplicate eviction and direct rescans.

[Separate worked answers](SOLUTIONS.md) · [Lessons](README.md)
