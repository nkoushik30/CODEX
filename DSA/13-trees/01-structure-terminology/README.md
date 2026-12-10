# Rooted tree structure, terminology and shape predicates

## A — Purpose and contract

A tree is a connected acyclic undirected graph;selecting one vertex as root gives parent/child direction. For n>0,it has n−1edges and exactly one simple path between any pair. A forest is an acyclic graph whose components are trees. Binary nodes have two ORDERED child slots,left/right;an N-ary node has an ordered list of arbitrary children in this implementation. Payload equality does not make two nodes identical. Implementations reject repeated child identities where a proper rooted tree is required.

## B — Invariant and correctness

Every nonroot node has exactly one parent,and following parents eventually reaches root. A node's descendants are nodes reached through child edges;ancestors lie on its root path. Parent is the immediate ancestor;children share a parent when they are siblings. Some definitions include a node itself among ancestors/descendants;here these relations are strict unless explicitly called reflexive. A subtree includes a chosen node and ALL descendants;removing edges can partition a tree into a forest. An internal node has at least one child,a leaf none. Rooted child degree counts children;undirected graph degree also counts a parent for nonroot nodes.

## C — Model

```text
        A
       / \
      B   C
     / \   \
    D   E   F
```

RootA;parent(D)=B;siblingsD/E;strictancestors(E)={B,A};descendants(B)={D,E};leavesD/E/F;internalA/B/C. Child degrees2/2/1/0/0/0;undirecteddegree(B)=3because its parent edge counts. SubtreeBcontainsB,D,E. RemovingA−Bedgeleavescomponents{A,C,F}/{B,D,E}. There are6nodes/5edges.

## D — Steps

Classify a binary tree by scanning child slots in BFS order. Full/proper means every node has0or2children. Complete means no occupied slot appears after the first empty child slot in level order. Perfect means full and all leaves have the same depth. Degenerate means each internal node has exactly one child,so the tree is a path;left/right choices may alternate. A strictly left-skewed or right-skewed tree is a special degenerate tree. Null satisfies the shape predicates by this API's explicit convention. For arbitrary-arity trees,count nodes/leaves/degrees and level sizes,checking identity discovery once per node.

## E — Complete Java

[TreeStructures.java](../examples/TreeStructures.java):classify,immutable NaryNode,analyzeNary. [TreeMetrics.java](../examples/TreeMetrics.java) supplies validated depths/balance. [TreeStructureChecks.java](../tests/TreeStructureChecks.java) checks shape definitions against independent heap-position occupancy/leaf depths and N-ary stars. Compile instructions are in the[construction lesson](../02-representations-construction/README.md#e--complete-java). The shape API counts child degree,not undirected graph degree.

## F — Normal and boundary dry runs

Binary normal sampleA/B/C/D/E/Fabove:degrees2,2,1,0,0,0;leaves3,maxchilddegree2. Full=falsebecauseC hasonechild. During level-slot scan,C's missing left sets gap;its present rightFviolates completeness. Perfect=false;degenerate=falsebecauseA/Bbranch. Its maximum/minimum node depths are3/3,and it is height-balanced despite being neither full nor complete.

Boundary singletonXhasdegree0,leafcount1,and all four shape predicates true. ChainX→leftY→leftZhasdegrees1/1/0,fullfalse,completefalse,perfectfalse,degeneratetrue;its root height imbalance is2. Null has0leaves/degree0 and all shape predicates true by convention. A full root with two leaf children is perfect and complete,but not degenerate.

N-ary normal root1withthree distinct equal-valued leaf nodes7hasnodes4,edges3,leaves3,degree3,levels[1,3]. Boundary a single leaf7hasnodes1,edges0,leaves1,degree0,levels[1]. Referencing the SAME leaf twice rejects;two separately allocated leaves with equal values remain distinct valid children.

## G — Approaches

A pointer representation is natural for sparse binary trees;an ordered children list supports general/N-ary trees;parent arrays and edge lists support other algorithms. Numeric heap positions make completeness easy to characterize but sparse deep trees waste array slots. BFS gap detection avoids allocating conceptual missing descendants. Balance is a separate invariant:height-balanced means child heights differ≤1at EVERY node;asymptotic balanced-tree families require an explicit condition giving O(log n)height. Full alone does not ensure logarithmic height.

## H — Complexity

classify is O(n)expected time/O(n)workspace because its ownership-validating TreeMetrics pass retains maps;the subsequent BFS itself needs O(width)queue. analyzeNary is O(n+edges)=O(n)expected time/O(n)discovery/queue plus O(height)level-size output. Child lists are immutable snapshots;records do not imply identity equality automatically,so the validator deliberately uses IdentityHashMap. Tree height can be n−1edges;recursive algorithms must account for this.

## I — Recognition

Use terminology precisely before choosing an algorithm. Complete-tree array arithmetic applies only to the positional representation. “Balanced” must state which balance rule;full,complete,perfect and balanced are different predicates. Nodes with the same payload may have different parents,depths or subtree roles.

## J — Common mistakes

Do not confuse root degree with every node's graph degree,include only some descendants in a subtree,assume full means perfect,or allow a right child after a missing left in a complete tree. Do not infer structure from values. A DAG with a shared child is acyclic but is not a proper rooted tree;cycle-free alone does not establish single-parent ownership. Null has no root;its predicate values are an API convention.

## K — Practice

Original Must Do:label every relationship in the diagram,classify singleton/chain/sample/perfectroot,and build N-ary stars with duplicate payloads. Recommended[958.Check Completeness of a Binary Tree](https://leetcode.com/problems/check-completeness-of-a-binary-tree/) and[559.Maximum Depth of N-ary Tree](https://leetcode.com/problems/maximum-depth-of-n-ary-tree/). Metadata/access unverified;Not Started. Prove each property before writing a predicate.

## L — Worked task

Consider root1withchildren2/3,and node2withchildren4/5. It is full:degrees2,2,0,0,0. It is complete:heap slots0..4are occupied. It is not perfect:leaves3atdepth1and4/5atdepth2differ. It is height-balanced and not degenerate. This counterexample separates four often-confused properties with one concrete tree.

## M — Exercises

1. Classify the normal/boundary trees and justify every flag using definitions,including undirected versus child degree.
2. Derive edges=n−1by adding one leaf at a time,and explain what changes for a forest with ccomponents. [Separate answers](../STRUCTURE_SOLUTIONS.md).

## N — Interview checks

Can a full tree have linear height? Yes,each internal node may continue one long branch while its other child is a leaf. Does complete imply perfect? No,the last level may be partial. Can two nodes share a value? Yes. Can two parents share the same child in a proper rooted tree? No. Forest edges? n−c,including isolated vertices as components.

## O — Revision and references

Reconstruct the definitions and counterexamples rather than memorizing names. The original Java17 shape/representation suite passed46,036checks;actual observed sample flags are allfalse,leaves3,maxdegree2. Shared pinned Java identity/deque references appear in[receipts](../../research/source-checks.json). Code/examples/proofs are original. [Exercises](../STRUCTURE_EXERCISES.md),[answers](../STRUCTURE_SOLUTIONS.md).

[Chapter](../README.md) · [Construction](../02-representations-construction/README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [226. Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#226) | Not Started |
| [110. Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) | Easy | Tree, Depth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#110) | Not Started |
| [104. Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) | Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#104) | Not Started |

[Previous lesson](../../12-queues-deques/05-breadth-first-frontiers/README.md) · [Next lesson](../02-representations-construction/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
