# Tree structure/construction answers

Sample root1children2/3,node2children4/5,node3right6:leaves4/5/6,internal1/2/3,childdegrees2/2/1/0/0/0,graphdegree2=3. Strictancestors5are2/1;subtree2contains2/4/5. Adding one nonroot leaf adds one vertex/oneedge,so connected trees have n−1edges;sum component formulas gives forest n−c.

The sample is balanced but neither full,complete nor perfect. Singleton satisfies all predicates;chain1→2→3is degenerate,not full/complete/perfect/balanced. Root1with2/3and2with4/5is full/complete/balanced but not perfect:leaf depths differ. A full tree can have a long internal spine with one extra leaf at each step,so full does not guarantee logarithmic height. Distinct equal-valued N-ary leaves are valid;reusing one leaf identity twice violates proper ownership.

Positional builders use child indices2i+1/2i+2and reject occupied nodes with nullparents. Normal input builds preorder[1,2,4,5,3,6]. [7,null,8]hasright8;[7,8]hasleft8. Right-right9needsindex6underpositional format,but only the next queued-parent child token under compressed BFS. Positional arrays can waste exponential slots for skewed shapes. Recursive construction uses logarithmic-in-array-length indexdepth;iterative usesO(m)auxiliary node references. Both output freshnodes and leaveinputunchanged.

[Complete source](examples/TreeStructures.java),[independent tests](tests/TreeStructureChecks.java),[structure proof/traces](01-structure-terminology/README.md),[construction proof/traces](02-representations-construction/README.md). [Exercises](STRUCTURE_EXERCISES.md).
