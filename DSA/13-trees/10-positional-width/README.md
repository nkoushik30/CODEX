# Maximum positional width: sparse gaps and exact normalized indices

## A — Purpose and contract

Return maximum width of a proper binary tree as BigInteger. Width counts positions between the leftmost/rightmost occupied node of one level,INCLUDING missing internal positions. Null width0,singleton1. It differs from the count of actual nodes on a level. Input unchanged;ownership validated through TreeMetrics. The662judge adapter uses checked int conversion under its bounded-answer contract.

## B — Invariant and correctness

Assign rootindex0,leftchild2i+1,rightchild2i+2. At any level width=lastIndex−firstIndex+1. FIFO preserves positional order. Subtract the first index from every node in a level before generating children:all next-level child indices undergo the same translation,so differences and widths remain unchanged. This bounds unnecessary common leading offset without losing gaps. Normalization alone does NOT bound all indices to long:two sparse extreme paths can have exponential separation. BigInteger preserves exact differences.

## C — Model

```text
        1               level width1
       / \
      2   3             level width2
     / \   \
    4   5   6           positions3,4,6 -> width6-3+1=4
```

Three actual nodes span four positions. With only the extreme left/right descendants at depth130,the width is2^130even though that level has only two nodes.

## D — Steps

Validate ownership;enqueue(root,0). Capture level size/base=frontindex. For each node compute normalized=index−base,remember its final value aslast,and enqueue children at2*normalized+1/+2. After that level update best=max(best,last+1). Using the same base for the whole level is essential. Return exact BigInteger,not a saturated sentinel or silently wrapped long.

## E — Complete Java

[TreeViews.java](../examples/TreeViews.java):maximumWidth,Indexed. [TreeViewChecks.java](../tests/TreeViewChecks.java) independently gathers ABSOLUTE heap positions by recursive DFS on small trees,then takes per-depth min/max. It also constructs two depth130arms and checks exact2^130. Adapter[662](../leetcode-solutions/662/Solution.java)exposes widthOfBinaryTree with intValueExact.

## F — Normal and boundary dry runs

Sample rootlevelnormalized0→width1. Nextindices1/2,base1,normalized0/1→width2. Nextchildrenindices1/2/4,base1,normalized0/1/3→width4. The omitted position between5and6stillcounts. Best4.

Boundary a one-sided chain has one node per level:subtracting its own base always gives0,so width1at every depth. Two extreme arms have widths1,2,4,8,...;depth130requires1361129467683753853853498429727072845824(2^130). A long-only normalized algorithm would still overflow. Null returns0and does not enqueue a null node;singleton7returns1. Repeated values do not alter positions.

## G — Approaches

Counting level size computes a different statistic. Absolute int/long heap indices can overflow on sparse deep trees. Normalized long indices work only with an explicit bound on every level's span. Exact BigInteger plus normalization supports the declared result domain while reducing redundant common offsets. DFS depth min/max gives another correct approach and serves as the independent oracle.

## H — Complexity

O(n)queue operations,plus BigInteger bit costs. At depthh,indices needO(h)bits;loose boundO(nh)bit work for shifts/add/subtract/compare andO(width*h)bits in the queue,plusO(n)ownership maps. Width result needsO(h)bits. Do not describe arbitrary-precision arithmetic as universally constant time. On ordinary bounded-depth inputs these are small integers,but the exact domain includes much larger spans.

## I — Recognition

When missing positions count,model conceptual complete-tree indices instead of node counts. Ask whether the answer fits the required primitive type before picking arithmetic. Sparse structure can encode exponential numeric distances without exponentially many allocated nodes.

## J — Common mistakes

Do not return queue.size(),forget+1,normalize every node against itself,use different bases within a level,or assume normalization eliminates exponential relative gaps. Do not cast BigInteger to int with truncation. Do not count root depth differently when deriving2^depthwidth.

## K — Practice

Must Do[662.Maximum Width of Binary Tree](https://leetcode.com/problems/maximum-width-of-binary-tree/)(reported Medium,40minutes),then original depth130extension. Metadata/access unverified;Not Started. The judge's bounded answer and the handbook's exact wider API are explicit separate contracts.

## L — Worked task

At a level with indices3,4,6,the count is3but width4. Subtract3toobtain0,1,3;last+1remains4. Its children's indices change by one common even translation,which cancels in all differences. That algebra justifies normalization and keeps a one-node deep chain nearzero.

## M — Exercises

1. Trace normalized indices in the sample and derive the width of two extreme paths at depthd.
2. Compare with an absolute-index DFS oracle;explain primitive-overflow and checked-adapter behavior. [Separate answers](../VIEW_SOLUTIONS.md).

## N — Interview checks

Why BigInteger if normalized? Relative gaps can still be2^depth. Why include null gaps? That is the positional-width definition. Why no explicit null enqueue? Indices encode missing positions without allocating them. What is the answer's bit size? O(height),even when its numeric value is exponential.

## O — Revision and references

Re-derive translation invariance and count arbitrary-precision costs. Original TreeViewChecks includes21,016focused assertions with exact2^130boundary. JavaBigInteger semantics are executed on actualJava17;no external receipt for an unperformed live documentation lookup is claimed. Shared tree/queue references:[receipts](../../research/source-checks.json). [Exercises](../VIEW_EXERCISES.md),[answers](../VIEW_SOLUTIONS.md).

[Chapter](../README.md) · [Tree views](../09-tree-views/README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [662. Maximum Width of Binary Tree](https://leetcode.com/problems/maximum-width-of-binary-tree) | Medium | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#662) | Not Started |
| [226. Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#226) | Not Started |
| [110. Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/) | Easy | Tree, Depth-First Search, Binary Tree | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#110) | Not Started |

[Previous lesson](../09-tree-views/README.md) · [Next lesson](../11-tree-paths/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
