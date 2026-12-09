# BST worked answers

## 1. Search and updates

Comparisons eliminate one subtree under inherited strict order. Insert at the first absent selected edge;duplicate insertion changes nothing. Delete a leaf/one-child node by substitution. For root4in balanced1..7,detach successor5from6.left,attach5.left=2/right=6,replace root and clear removed4.left/right. An immediate-right successor keeps its own right subtree. Always retain the returned root. [Complete source](examples/BstAlgorithms.java),[TreeSet/identity tests](tests/BstChecks.java),[proof/traces](01-search-update/README.md).

## 2. Ordered queries

On[-2,0,3,5],query3givesfloor3/ceil3/pred0/succ5;query2gives0/3/0/3. QueryMINhas no lower result,MAXno upper. Minimum/maximum walk left/right. Global validation carries exclusive long bounds;root5,right8,left-of8=4fails though local4<8holds. Inorder iterator yields−2/0/3/5;reverse5/3/0/−2. kth is1-based,k0rejects,k>nempty. Range[−1,3]sums3;reversed bounds0. LCA(−2,0)=0,LCA(−2,5)=3,absent membernull. [Source](examples/BstAlgorithms.java),[models](tests/BstChecks.java),[lesson](02-order-queries/README.md).

## 3. Recovery and construction

Inorder[4,2,3,1]records first erroneous predecessor4and last erroneous current1;swap them. Adjacent[1,3,2,4]needs3/2. Already valid returnsfalse. Unrepairable[2,1,4,3]fails final validation,restores its attempted swap and rejects;duplicate keys also reject. Sorted1..7choosesroot4,left2/right6,then leaves1/3/5/7. Range halving givesO(log n)frames andO(n)work,whereas repeated sorted insertion degenerates. [Source](examples/BstAlgorithms.java),[swap/rollback tests](tests/BstChecks.java),[lesson](03-recovery-balanced-build/README.md).

## 4. AVL and rotations

Right rotation preserves A<x<B<y<C;repair demoted ybefore promoted x. LR30/10/20rotates10left then30right,endingroot20;height/size2/3. LL30/20/10and mirrored patterns also end20. Deleting1from2(left1,right4(children3,5))requires a SINGLE left rotation because the heavy child has equal-height sides. Cached sizes must change with links,so rank/select remain correct. [Source](examples/BalancedSets.java),[invariant/model tests](tests/BalancedSetChecks.java),[proof/traces](04-avl-rotations/README.md).

## 5. Red-black

Insert1black;insert2rotates left into2black/1red;insert3flips temporary red children then blackens root2with1/3black. Delete1prepares red capacity before descending and repairs to3black/2red. Sorted output alone does not prove black height or left leaning;the validator checks both plus order/sizes/root color. Recursive depth remains logarithmic under the color invariants. [Source](examples/RedBlackSet.java),[permutation/TreeSet tests](tests/RedBlackChecks.java),[lesson](05-red-black/README.md).

## 6. B-trees and B-plus trees

For t2andkeys1..8,B-tree levels are root[2,4,6],leaves[1]/[3]/[5]/[7,8]. Delete1/4/8ends root[3,6],leaves[2]/[5]/[7]. B+ levels instead root[3,5,7],leaves[1,2]/[3,4]/[5,6]/[7,8];after the same deletions root remains[3,5,7],leaves[2]/[3]/[5,6]/[7]. B+ separators copy right-child minima;data remains in leaves. Range3..6emits3/4/5/6before deletion,not duplicate root separators. Maintain occupancy/uniform depth,move associated children when borrowing,and collapse empty/one-child roots as appropriate. [B-tree](examples/BTreeSet.java),[B+ tree](examples/BPlusSet.java),[B-tree tests](tests/BTreeChecks.java),[B+ tests](tests/BPlusChecks.java),[proof/traces](06-multiway-btrees/README.md).

## 7. Treaps

Seed42insert10/20/15has roots10/20/15,final15with10/20. BST order and unsigned min-priority order both hold. partition15consumes the source into[10]and[15,20];join restores all and consumes both owners. Precheck disjoint ranges before mutation;lower[3]/upper[2]rejects unchanged. Split compares directly rather than using overflowing pivot±1. Expected logarithmic height is not a worst-case guarantee. [Source](examples/BalancedSets.java),[split/join/heap audits](tests/BalancedSetChecks.java),[lesson](07-treaps/README.md).

## 8. Ordered maps and applications

For nonoverlapping half-open intervals,only floorEntry(start)'s end and ceilingEntry(start)'s start can conflict. [10,20)and[20,30)touch without overlap;[15,25)conflicts. Do not subtract extreme long endpoints. Snapshot records are independent;nextAtOrAfter searches interval STARTS,not containment.

Window[2,2,5,1],width2,query3returns2/2/1. Removing one2must leave its other occurrence active;counts remove a key only at zero. Compare every full window with a direct scan and calendars with all stored intervals. [Source](examples/OrderedApplications.java),[independent models](tests/OrderedApplicationChecks.java),[proof/traces](08-ordered-map-applications/README.md).

[Exercises](EXERCISES.md) · [Chapter](README.md)
