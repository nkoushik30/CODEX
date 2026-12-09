# Tree inversion and preorder flattening with original node identities

## A — Purpose and contract

invert swaps left/right at every node in place,returns the same root identity. flatten rewires original nodes into preorder right-only chain,sets every left=null and the last right=null. Null is accepted. Proper ownership is validated BEFORE editing;all nodes/payloads are reused unchanged. Operations require exclusive mutation access. An earlier TreeIndex remains a snapshot of its original topology.

## B — Invariant and correctness

Inversion processes each original node once;swapping its children reflects that local ordering,and applying the same operation to descendants mirrors the whole tree. Applying it twice restores every original ordered link. Flatten's pending stack contains original yet-unvisited subtrees in preorder. Push original right then left BEFORE editing the previous node;popnextis exactly the nextpreorderidentity. Connectprevious.right=next,clearprevious.left;atendclear both final links. Saving pending children before overwrites prevents losing subtrees.

## C — Model

```text
    1             invert:    1          flatten: 1 -> 2 -> 4 -> 5 -> 3 -> 6
   / \                     / \                  every left=null
  2   3                   3   2
 / \   \                 /   / 4   5   6               6   5   4
```

## D — Steps

Validate usingTreeMetrics. Invert stack popsnode,swapsleft/right,schedulespresentchildren. Flatten stack beginsroot;popnode,scheduleitsoriginalright/left;linkpreviousifpresent;setprevious=node. Finalclearleft/rightremoves stale terminal links. Validation can reject malformed ownership before any input edit. Normalallocation/runtimefailureatomicityduringmutation is not separately guaranteed.

## E — Complete Java

[TreeRelations.java](../examples/TreeRelations.java):invert,flatten. [TreeRelationChecks.java](../tests/TreeRelationChecks.java) compares inversion with an independently generated mirrored serialization,then repeats inversion and checks original serialization. Flatten checks every resulting node against an independently collected preorder IDENTITY list and verifies leftnull/tailnull. Adapters[226](../leetcode-solutions/226/Solution.java),[114](../leetcode-solutions/114/Solution.java).

## F — Normal and boundary dry runs

Invert normal samplepreorder1/2/4/5/3/6becomes1/3/6/2/5/4;second inversionrestoresallordering. Boundarysingleton7swapsnull/nullandreturnssame7;nullreturnssame null. A leftchain1→2→3becomesrightchain1→2→3andback.

Flatten normal:stack1;pop1push3then2;pop2push5then4,link1→2;pop4link2→4;pop5link4→5;pop3push6,link5→3;pop6link3→6,cleartail. Boundaryroot1(left2)ends1.right=2,allleftnull,2.rightnull;singletonkeepssameidentity/allnull. Repeatedequalvaluesmustnotcollapse distinctnodes. The iterative implementation handles20000-nodechains.

## G — Approaches

Recursive inversion is concise but linear-depth trees can exhaust JVM frames. Flatten can use recursive predecessor returns or an in-place predecessor rewiring strategy;their mutation/complexity proofs differ. This explicit preorder stack makes retained-subtree ownership visible. Allocating new nodes with the right values would not satisfy the declared original-identity transformation.

## H — Complexity

Both O(n)time. The actual validatedcore usesO(n)total auxiliary memory becauseTreeMetrics retains ownership/summarymaps;mutationstackaloneO(h). Judgeadapters omit validation underproper-treepreconditions,so retainO(h)explicitstackworkspace. Flatten returnsnoallocatednode/listoutput. Invert involution guarantees exact originaltopologyaftertwo successful complete calls.

## I — Recognition

Use inversion for full recursive mirror transformations. Flatten is an ordered destructive representation change,not value sorting and not an arbitrary DFS list. Preserve original children before writing links,then reason about which references still own future work.

## J — Common mistakes

Do not overwrite node.right before saving its original subtree,clear only someleftlinks,allocate replacementnodes,leave a nonnull tail,or claimO(1)spacewhileusinga stack/maps. Do not assume an oldindexdynamicallytracksrewiring. Do not reuse recursion on an unbounded chain without a depth policy.

## K — Practice

Must Do[226.Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/)(reportedEasy,20minutes),[114.Flatten Binary Tree to Linked List](https://leetcode.com/problems/flatten-binary-tree-to-linked-list/)(Medium,35minutes). Metadata/access unverified;Not Started.

## L — Worked task

114root1(left2,right3)must reuse identities[1,2,3],not just printvalues. Push3then2beforelinking;afterpop2,pending3stillowns the originalrightsubtreeeven when1.rightis overwritten to2. Finalchain1→2→3hasallleftnulland3.rightnull.

## M — Exercises

1. Snapshotlinkidentities,inverttwiceandcompareexactoriginaltopology.
2. Flattenwithduplicatevaluesandchecktheentireidentitysequence,notjustvalues. [Answers](../RELATION_SOLUTIONS.md#3-transformations).

## N — Interview checks

Why right-before-left pushes? LIFO visitsleftfirst. Why tailclear? Preventstaleedgesfromsurvivingthelastrewrite. Is inversionthe same as reversingpreorderoutput? No,it reflectseverylocalchildpair. Can the coreclaimO(h)totalspace? No,itsvalidationmapsarelinear.

## O — Revision and references

Original Java17transformchecksinclude randomtreeidentityordering,mirroredserialization/involution,anddeep20000-nodecaseswithin111,507combinedchecks. SharedJava identity/deque references:[receipts](../../research/source-checks.json);noonlineacceptanceclaim.

[Chapter](../README.md) · [Exercises](../RELATION_EXERCISES.md) · [Separate answers](../RELATION_SOLUTIONS.md)
