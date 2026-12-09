# Tree codec, reconstruction, DP and rerooting answers

## 1. Codec

Right-only7→8 encodes7,#,8,#,#; left-only encodes7,8,#,#,#. Null is#, not an empty string. A real node consumes one pending slot and creates two; a null consumes one. Valid input exhausts slots/tokens together. Wrap nullable nodes in Slot records because ArrayDeque forbids actual null elements. Parse signed int tokens without whitespace/plus, check budget before allocating each nonnull child, and reject missing/extra/empty tokens. Duplicate payloads produce separate new identities. Core budget limits accepted nodes, not input-string/token memory. [Source](examples/TreeCodec.java), [independent grammar/deep tests](tests/TreeCodecChecks.java), [proof/traces](16-serialization-codec/README.md).

## 2. Reconstruction

Pre[1,2,3]/in[2,1,3]:create1, attach2left because top1 differs from next inorder2; pop2and1when they match, then attach3right of last popped1. Post[2,3,1]read backward uses root1/right3/left2 with reversed inorder. Pre[1,2]and in[1,2]create a right child; in[2,1]creates a left child. Equal value sets alone do not guarantee consistency:pre[1,2,3]/in[3,1,2]cannot drain the stack/cursor correctly. Distinct values are required for this reconstruction contract;duplicate payloads remain valid in the explicit-null codec. [Source](examples/TreeCodec.java), [traversal/input-preservation tests](tests/TreeCodecChecks.java), [lesson](17-traversal-reconstruction/README.md).

## 3. Tree DP

Independent take=value+sum(child skip), skip=sum(max(child states)). Sample leaves4/5/6 give(4,0),(5,0),(6,0);node2(2,9),node3(3,6),root(16,15),answer16. Empty set allowed makes a negative singleton answer0.

Cover take=1+sum(min(child states)),skip=sum(child take). Leaves(1,0),node2(1,2),node3(1,1),root(3,2),answer2 by choosing2/3. A singleton needs no cover vertex because it has no edges. Reverse parent-before-child BFS order supplies all child states without recursion. Enumerate independent subsets/edge covers as separate small-instance oracles. [Source](examples/TreeDynamic.java), [exhaustive tests](tests/TreeDynamicChecks.java), [proof/traces](18-tree-dynamic-programming/README.md).

## 4. Rerooting

Moving across a parent-child edge makes s child-side vertices one step closer and n−s others one farther;net n−2s. Binary sample root depth sum8 and subtree sizes lead to answers[8,8,10,12,12,14]in root-BFS order. General834example edges0−1,0−2,2−3,2−4,2−5 gives[8,12,6,10,10,10]. This graph includes degree4,so use the general adjacency method.

Compute subtree sizes in reverse captured order, then answers forward;vertex labels need not be topological order. Star center sum n−1,leaf2n−3;chain positioni sum i(i+1)/2+(n−1−i)(n−i)/2. Validate n−1edges/endpoints/no self-loops/no duplicate discovery/connectivity. Cycles break the edge-cut proof. [Source](examples/TreeDynamic.java), [Floyd/star/permuted-label/chain tests](tests/TreeDynamicChecks.java), [lesson](19-rerooting-distance-sums/README.md).

[Exercises](CODEC_DP_EXERCISES.md) · [Chapter](README.md)
