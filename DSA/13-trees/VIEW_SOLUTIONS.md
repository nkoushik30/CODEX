# Tree view/width answers

Sample vertical[[4],[2],[1,5],[3],[6]],top[4,2,1,3,6],bottom[4,2,5,3,6],left[1,2,4],right[1,3,6],zigzag[[1],[3,2],[4,5,6]],boundary[1,2,4,5,6,3],width4. Boundary excludes leaves from both side contours,so4/5/6appear once as nodes;duplicate payloads remain legal.

Tie tree root0,left1/right2,left.right9/right.left3hasvertical[[1],[0,3,9],[2]],top[1,0,2],bottom[1,3,2],left[0,1,9],right[0,2,3],zigzag[[0],[2,1],[9,3]],boundary[0,1,9,3,2]. Vertical center sorts byrow/value;bottom useslastBFSencounter3,notmaximumvalue9. Null outputs empty;singleton7once;rightchain1→2→3boundary[1,3,2].

DFS can independently collect every node's depth,column,encounter ordinal,absolute BigInteger index and root-to-leaf paths. Group/sort coordinates for views;first/last path interior plus all leaves yields boundary. At every depth,maxIndex−minIndex+1giveswidth. Sample positions3,4,6span4despite3nodes. Subtract a common per-level base:all next child positions shift by twice that base,so differences stay unchanged. Two extremearmsatdepthdhavewidth2^d;normalizationdoesnotmakeanexponentialgapfitlong. Exact BigInteger bit costs depend onheight;662adapterusesintValueExactinstead of truncation.

[Complete code](examples/TreeViews.java),[independent oracle tests](tests/TreeViewChecks.java),[canonical zigzag](examples/TraversalExercises.java),[views proof/traces](09-tree-views/README.md),[width proof/traces](10-positional-width/README.md). [Exercises](VIEW_EXERCISES.md).
