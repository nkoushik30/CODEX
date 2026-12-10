# Tree views: level sides, zigzag, boundaries and ordered vertical coordinates

## A — Purpose and contract

For a proper binary tree,return vertical columns,top/bottom views,left/right views and anticlockwise boundary. Root coordinate(row0,column0);left adds(row+1,column−1),right(row+1,column+1). Vertical output orders columns,left-to-right,then rows,then VALUES for ties at one coordinate. Top chooses first left-to-right BFS occurrence at a column;bottom chooses last. Side views choose first/last node per depth. Zigzag reverses alternate level output. Validate ownership through TreeMetrics;inputs remain unchanged,duplicate values are valid.

## B — Invariant and correctness

Each queued Position carries its true depth/horizontal displacement by induction on edges. BFS processes rows increasingly and each row left-to-right. Therefore first at a column has minimum row with left-first tie,while last has maximum row/right-last tie. Capturing level size isolates a row,so its first/last values are side views. Vertical traversal additionally sorts same-row coordinate collisions by value;BFS order alone cannot enforce that distinct rule. Boundary partitions nodes into root,nonleaf left boundary,all leaves in left-to-right order,and reversed nonleaf right boundary. These sets exclude duplicated endpoints and cover exactly the chosen contour.

## C — Model

```text
        1 (0,0)
       / \
      2   3
     / \   \
    4   5   6
columns -2 -1  0  1  2
values   4  2 1,5 3  6
```

A view is a projection with an explicit ordering/tie rule,not a new kind of traversal that can ignore collisions. Root depth0is used for coordinates;other lessons' node-counted height is a separate convention.

## D — Steps

Validate proper identity ownership. Queue root Position;for each captured level,record first/last,insert each node in its column list,and update first/last column maps. Queue left then right. Sort each column by(row,value),return immutable nested lists. For boundary,handle null/singleton first;append root,left contour excluding leaves,DFS leaves using right-before-left stack pushes,then reverse right contour excluding leaves. Zigzag uses canonical ordinary levelOrder and reverses odd-indexed result levels,avoiding repeated front insertion.

## E — Complete Java

[TreeViews.java](../examples/TreeViews.java):analyze,boundary;[TraversalExercises.java](../examples/TraversalExercises.java):zigzag;[TreeTraversals.java](../examples/TreeTraversals.java):levelOrder. [TreeViewChecks.java](../tests/TreeViewChecks.java) uses independent recursive DFS coordinate/absolute-index gathering and root-to-leaf paths as an oracle;zigzag has existing[TraversalExercisesChecks](../tests/TraversalExercisesChecks.java). Judge[987](../leetcode-solutions/987/Solution.java)sorts coordinate ties;[199](../leetcode-solutions/199/Solution.java)and[103](../leetcode-solutions/103/Solution.java)use direct level grouping.

## F — Normal and boundary dry runs

Normal sample levels[[1],[2,3],[4,5,6]]:left[1,2,4],right[1,3,6],zigzag[[1],[3,2],[4,5,6]]. Column groups yield vertical[[4],[2],[1,5],[3],[6]],top[4,2,1,3,6],bottom[4,2,5,3,6]. Boundary appendsroot1,leftnonleaf2,leaves4/5/6,rightnonleaf3reversed→[1,2,4,5,6,3]. Notice5replaces1onlyinbottom,notverticalor top.

Coordinate-tie boundary root0,children1/2,left.right9,right.left3:column0contains(0,0),(2,9),(2,3);verticalsort→[0,3,9],top0,bottom3because3is the later BFS encounter. Sorting by value to choose bottom would incorrectly select9. Side views areleft[0,1,9],right[0,2,3],zigzag[[0],[2,1],[9,3]]. Boundary[0,1,9,3,2].

Null yields all empty lists. Singleton7gives each projection[7],vertical[[7]],zigzag[[7]],boundary[7]exactly once. Rightchain1→2→3has both sideviews[1,2,3],vertical[[1],[2],[3]],boundary[1,3,2];leftchain boundary[1,2,3]. For root1,left2,right3,left2.right5,the last level contains only5so right view ends5even though it belongs to the root's left subtree.

## G — Approaches

DFS can gather coordinates then sort,as the independent oracle does. BFS naturally resolves top/bottom depth and side ties. Hash maps require a later column sort;TreeMap maintains column order incrementally. Sorting every column provides987's value tie rule. A simpler vertical-order question preserving left-to-right encounter order is a different contract. Boundary can be assembled from root-to-leaf path endpoints but storing all paths can costO(nh);the production contour/leaf scans are linear.

## H — Complexity

Combined analyze O(nlog n)time/O(n)workspace+output because it collects/sorts vertical coordinates and validates ownership. Top/bottom/side projections alone can be obtained inO(n)with BFS plus appropriate ordered-column output;the combined API still pays sorting. BoundaryO(n)time/O(n)space including ownership validation,withO(h)explicit DFS stack. ZigzagO(n)time/O(n)result/O(width)queue through levelOrder;reversal work totalsO(n).199's separate direct-level adapter isO(n),not the combined analyze'sO(nlog n).

## I — Recognition

“Seen from above/below/left/right” requires a projection and tie convention. “Vertical traversal” needs clarification about equal coordinates. “Boundary” follows a contour with leaves once,not all nodes in column order. Draw coordinates before choosing BFS/DFS.

## J — Common mistakes

Do not take the largest value as bottom view,assume BFS resolves987's value ties,emit leaves twice at boundary joins,always follow only left links on a left boundary that sometimes needs right fallback,or reverse the entire zigzag traversal instead of alternate levels. Equal payloads may legitimately repeat in output;deduplicate NODE roles,not values. Avoid ArrayList.add(0,...)for every zigzag node because shifting can be quadratic.

## K — Practice

Must Do[103.Binary Tree Zigzag Level Order Traversal](https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/),[199.Binary Tree Right Side View](https://leetcode.com/problems/binary-tree-right-side-view/)(reported Medium),[987.Vertical Order Traversal of a Binary Tree](https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/)(Hard). Original top/bottom/left/boundary exercises. Metadata/access unverified;Not Started;estimate30–50minutes each.

## L — Worked task

987's tie example in sectionFmust produce center column[0,3,9]although BFS sees9before3. Store row/value pairs andsort(row,value)rather than sorting all values regardless of depth.199's sparse example ends5:choose the last ACTUAL node of each level,not blindly follow right pointers.103 reverses level1onlyin a three-level tree;input child links never change.

## M — Exercises

1. Reproduce every view and boundary for both sectionFtrees,including equal-coordinate tie rules.
2. Build a DFS-coordinate/root-to-leaf oracle independent of production BFS/contour scans. [Separate answers](../VIEW_SOLUTIONS.md).

## N — Interview checks

Can vertical and bottom use the same tie sort? No,the declared policies differ. Is the right view the rightmost pointer chain? No,a deeper left descendant may be the only visible node at that depth. Why exclude leaves from side contours? They are emitted by the leaf phase. Why snapshot level size? Children queued during processing belong to the next row.

## O — Revision and references

Original TreeViewChecks passed21,016focused assertions across3000random duplicate-valued trees,manual sample and exact-width boundary. Existing traversal exercises validate zigzag independently. Shared pinned Java container references:[receipts](../../research/source-checks.json). Implementations/proofs/tests are original;no live official metadata or online acceptance claim. [Exercises](../VIEW_EXERCISES.md),[answers](../VIEW_SOLUTIONS.md).

[Chapter](../README.md) · [Width](../10-positional-width/README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [199. Binary Tree Right Side View](https://leetcode.com/problems/binary-tree-right-side-view/) | Medium | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#199) | Not Started |
| [103. Binary Tree Zigzag Level Order Traversal](https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/) | Medium | Tree, Breadth-First Search, Binary Tree | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#103) | Not Started |
| [987. Vertical Order Traversal of a Binary Tree](https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree) | Hard | Tree, Depth-First Search, Breadth-First Search, Hash Table, Binary Tree, Sorting | Advanced | 65 min | [Three prompts](../../PRACTICE_HINTS.md#987) | Not Started |

[Previous lesson](../08-morris-traversal/README.md) · [Next lesson](../10-positional-width/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
