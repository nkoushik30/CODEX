# Tree path, relation, transform and index answers

## 1. Paths

Sample paths are[1,2,4],[1,2,5],[1,3,6]; target8 retains[1,2,5]. Downward target7 matches1→2→4 and2→5, so count2. Shared path lists need immutable copies at leaves and exact exit rollback. Prefix frequencies start{0:1}; query before insertion and decrement on exit. Three zeros yield contributions1+2+3=6, not9: empty paths must be excluded. Signed2→−2→2 has three target2 paths, so positive-only pruning fails. If sum−target overflows, it cannot equal a representable stored prefix. [Source](examples/TreeRelations.java), [independent path/all-start tests](tests/TreeRelationChecks.java), [proof and paired traces](11-tree-paths/README.md).

## 2. Relations

Root1(left2) and root1(right2) share preorder values but differ in shape. Ordinary pair comparison sees(left2,null) and rejects. Mirrored comparison pairs opposite children instead. Root1(left2,right2) is symmetric. Candidate1 leaf is not a subtree of root1(left2): the extra child matters; candidate2 leaf is. Null candidate is accepted and null/null equality is true. Serialization oracles include explicit null markers and token boundaries. [Source](examples/TreeRelations.java), [tests](tests/TreeRelationChecks.java), [lesson](12-tree-relations/README.md).

## 3. Transformations

Inversion swaps every child pair. Applying it twice restores all original ordered links; independent mirrored serialization checks the intermediate result. Flatten must first save original right/left children on its pending stack, then connect the previous node to the next preorder identity. Sample chain is1→2→4→5→3→6, all left pointers null, final6.right null. Numeric output alone cannot prove node reuse. The core's ownership validation usesO(n)space even though the mutation stack alone isO(h). [Source](examples/TreeRelations.java), [identity/involution tests](tests/TreeRelationChecks.java), [proof/traces](13-tree-transformations/README.md).

## 4. Ancestor and distance index

LCA(4,6)=1, distance4; LCA(2,4)=2, distance1; LCA(4,4)=4, distance0. First align depths, then lift both through highest differing ancestors; their final common parent is the LCA. From2, distances in original root-BFS order are[1,0,2,1,1,3], so K2 returns3. Burning from4 has layers{4},{2},{1,5},{3},{6}, taking4 units. K0 returns the source; k≥n empty; negative K or outsider identity rejects. The index captures arrays once; later child edits do not alter its topology. Equal values do not establish membership. [Source](examples/TreeIndex.java), [parent-chain/all-pairs BFS tests](tests/TreeIndexChecks.java), [lesson](14-ancestor-distance-index/README.md).

## 5. Euler and binary lifting

DFS entries for nodes1,2,4,5,3,6 are0,1,2,3,4,5; exits6,4,3,4,6,6. Subtree2=[1,4) contains2/4/5. Ancestor-or-self is tin[u]≤tin[v]<tout[u]. Clock increments only on entry, so tout−tin is size and final clock=n. BFS IDs differ from tin; store subtree values at entry positions.

up[0] is parent; up[b][v]=up[b−1][up[b−1][v]]. For node4, k0→4,k1→2,k2→1,k3/MAX→empty. Public depth checks prevent internal root self-jumps from returning root for nonexistent ancestors. An n-entry flattening is not the2n−1 full Euler walk used for depth-RMQ LCA. [Source](examples/TreeIndex.java), [subtree/ancestor oracle tests](tests/TreeIndexChecks.java), [lesson](15-euler-binary-lifting/README.md).

[Exercises](RELATION_EXERCISES.md) · [Chapter](README.md)
