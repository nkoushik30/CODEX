# Heap exercises

Learner status:Not Started. State priority/tie/mutation policies,prove the invariant,trace normal/boundary inputs and compare with an independent model.

1. **Mechanics:** build min/max[5,3,8,1,2],add0,poll;remove a physical slot needing upward versus downward repair. Preserve caller arrays,duplicates and extreme values. Derive linear heapify.
2. **Sort/Java:** trace max-heap prefix/sorted suffix for[3,1,2];contrast sortedCopy storage. Design safe deterministic comparators and list PQ versus balanced-BST operations.
3. **Top-K:** track kth-largest2thresholds on[3,2,1,5,6,4],mirror for smallest,and derive frequency ties. Test all ranks,k0frequency and stream initialization.
4. **K-way:** trace arrays[1,4]/[1,3]/[]and corresponding annotated disjoint list nodes. Compare with concatenation sorting and exact node identities;explain alias rules.
5. **Medians:** trace5/1/9/2and empty/duplicate/MIN/MAX averages,comparing with sorted prefixes.
6. **Scheduling/greedy/lazy:** prove meeting peak and optimal pair-merging,trace versions/cancel/readiness,then verify stale-record and high-water bounds after repeated reschedules and long drains.

[Separate worked answers](SOLUTIONS.md) · [Lessons](README.md)
