# Strict BST search, insertion and identity-preserving deletion

## A — Purpose and contract

A strict BST has every left descendant smaller than its node and every right descendant larger. Keys are unique ints; inserting an existing key is a no-op. search returns the existing Node or null. insert/delete return the possibly new root, which the caller must retain. Deletion reuses surviving node identities and detaches the removed node's children. Ordinary operations trust a proper strict BST; validation is separate. This chapter's mutable-key Node supports recovery; it does not change TreeTraversals.Node's final payload.

## B — Invariant and correctness

Search maintains that any matching key lies in the current subtree. Comparing with its root eliminates one whole side under the GLOBAL ordering invariant. Insertion follows the same comparisons and links a fresh node at the unique missing position, preserving all ancestor bounds. Delete with at most one child substitutes that child. With two children, the smallest node in the right subtree has no left child; detach it from its old position and transplant it at the deleted node, with the old left subtree and remaining right subtree. All left keys remain smaller and all right keys larger.

## C — Model

```text
        4                 delete4 ->       5
       / \                               /       2   6                             2   6
     / \ / \                           / \       1  3 5  7                         1   3   7
```

The actual node5 moves. Deleted node4 ends with left/right null; no surviving payload is copied into that removed identity.

## D — Steps

Search iteratively compares key/root. Insert stops on equality or attaches at the first empty selected child. Delete uses a private dummy parent for root replacement, finds the target/parent and handles child counts. For a deeper successor, replace its old parent's left link with successor.right before attaching the remaining right subtree. An immediate right-child successor keeps its existing right subtree. Reconnect the target's parent, clear the target links and return dummy.left.

## E — Complete Java

[BstAlgorithms.java](../examples/BstAlgorithms.java):Node,search,insert,delete. [BstChecks.java](../tests/BstChecks.java) compares randomized operations with TreeSet and checks removed identities are detached. Adapters[700](../leetcode-solutions/700/Solution.java),[701](../leetcode-solutions/701/Solution.java),[450](../leetcode-solutions/450/Solution.java)use TreeNode.val while preserving the same algorithms.

## F — Normal and boundary dry runs

Search normal on the diagram: find5 visits4→6→5 and returns that node. Boundary find9 visits4→6→7→null,returns null; empty root also returns null. Insert8 visits4/6/7 and links7.right=8; inserting4 again changes nothing. Empty insertMIN returns a new root containingMIN.

Delete normal4:successor5 has parent6;set6.left=5.right(null),5.right=6,5.left=2,replace dummy.left with5,detach4. Sorted output[1,2,3,5,6,7]. Boundary delete6 from a tree where it has only right7 replaces6 with7; deleting a singleton returns null. A missing key leaves root and all live keys unchanged. An immediate-right successor must not point its right link back to itself.

## G — Approaches

Unsorted arrays require linear search;sorted arrays give binary search but insertion/deletion shift elements. A BST trades contiguous storage for pointer navigation and local updates. An ordinary BST does not balance itself:sorted insertion can produce a chain. Balanced BST variants in later lessons guarantee or randomize height. Payload-copy deletion is another valid private-node technique, but it does not satisfy this core's explicit removed-identity contract.

## H — Complexity

Search/insert/delete O(h)time,where h is tree height,with O(1)auxiliary navigation/dummy space. Worst-case h=n for a chain;balanced h=O(log n). New insertion allocates one persistent node;duplicate insertion none. Deletion may navigate to the right-subtree minimum but total work stays O(h). No automatic O(n)ownership pass is hidden in these operations.

## I — Recognition

Ordered dynamic membership suggests a BST when predecessor/range queries also matter. Decide uniqueness and mutation/identity policies first. The strict property applies to entire subtrees,not just immediate children. A binary tree with left<parent<right locally can still violate an ancestor bound.

## J — Common mistakes

Do not discard the returned root,copy a successor key while claiming the removed node identity was detached,lose successor.right,create a self-cycle with an immediate successor,or promise logarithmic time without a balancing rule. Public Node edits can violate the trusted precondition;call validate when accepting untrusted structures.

## K — Practice

Must Do[700.Search BST](https://leetcode.com/problems/search-in-a-binary-search-tree/)(reportedEasy),[701.Insert BST](https://leetcode.com/problems/insert-into-a-binary-search-tree/),[450.Delete BST](https://leetcode.com/problems/delete-node-in-a-bst/)(Medium),20–40minutes. Metadata/access unverified;learner status Not Started.

## L — Worked task

450root2(left1,right3)deletes2 by transplanting node3,attaching node1 as its left child and clearing node2.left/right. The result root is a different identity,so ignoring the return value leaves the caller pointing at a detached node. The local interface check verifies this exact case.

## M — Exercises

1. Trace every pointer edit for leaf,one-child,two-child,deeper-successor and immediate-successor deletion.
2. Compare set contents with TreeSet and separately verify removed identities/root replacement. [Answers](../SOLUTIONS.md#1-search-and-updates).

## N — Interview checks

Why successor has no left child? It is the minimum of that subtree. Why its right child is safe at the old position? Those keys remain between the same ancestor bounds. Why is search O(h)? Each comparison descends one edge. Can duplicate insertion create another node? Not under this set contract.

## O — Revision and references

Original basic suite compares12000mixed operations with TreeSet,extreme keys and a20000-node chain. Source/proofs/oracles are original;shared Java ordered-map references appear in[receipts](../../research/source-checks.json). No online acceptance is claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [450. Delete Node in a BST](https://leetcode.com/problems/delete-node-in-a-bst/) | Medium | Tree, Binary Search Tree, Binary Tree | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#450) | Not Started |
| [701. Insert into a Binary Search Tree](https://leetcode.com/problems/insert-into-a-binary-search-tree) | Medium | Tree, Binary Search Tree, Binary Tree | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#701) | Not Started |
| [700. Search in a Binary Search Tree](https://leetcode.com/problems/search-in-a-binary-search-tree) | Easy | Tree, Binary Search Tree, Binary Tree | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#700) | Not Started |

[Previous lesson](../../13-trees/19-rerooting-distance-sums/README.md) · [Next lesson](../02-order-queries/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
