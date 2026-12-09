# Isolated linked-list and cache judge adapters

Each numbered folder has one self-contained primary source and JudgeChecks. Compile separately because names repeat. The [root validator](../../scripts/README.md) supplies ListNode, exact random-Node(138) or multilevel-Node(430) fixtures as appropriate, and recognizes LRUCache/LFUCache/MyLinkedList conventional classes. Extra fixtures do not suppress interface-check execution.

| Candidate | Primary class/method | Approach |
|---:|---|---|
|206|Solution.reverseList|Iterative existing-node reversal|
|21|Solution.mergeTwoLists|Stable destructive disjoint merge|
|23|Solution.mergeKLists|Heap frontier,value/origin tie|
|19|Solution.removeNthFromEnd|Dummy gap,detach removed|
|25|Solution.reverseKGroup|Complete-group precheck/reversal|
|234|Solution.isPalindrome|Half reverse/compare/restore|
|61|Solution.rotateRight|Normalized temporary ring/cut|
|143|Solution.reorderList|Split/reverse/weave|
|160|Solution.getIntersectionNode|Acyclic identity head switching|
|148|Solution.sortList|Stable cut/merge recursion|
|138|Solution.copyRandomList|Read-only validating identity map|
|430|Solution.flatten|Child-first DFS,prev/child repair|
|146|LRUCache|Manual key-map+doubly sentinel|
|460|LFUCache|Frequency/recency buckets+minimum|
|707|MyLinkedList|Encapsulated singly with conventional API policies|

Every submission includes its computational helper code. Source fields value/previous translate to judge val/prev. Sorted merges trust sorted/disjoint ownership; transforms trust finite acyclic input except dedicated cycle APIs.707 maps invalid get to−1, ignores invalid deletions/too-large insertion and clamps negative insertion tohead; standalone structure uses OptionalInt/explicit exceptions. Cache missing returns conventional−1 while broader APIs distinguish every payload via OptionalInt. LFU updates count asaccess; frequency increments checked. These are local implementations/checks, not online accepted submissions; official current metadata/constraints/access remain unverified.

Manual146 is canonical for this chapter; the earlier03 library variant remains separately compiled. The index chooses a solution in its canonical lesson folder when variants coexist. Existing04 cycle/middle adapters remain shared. [Worked answers](../SOLUTIONS.md) · [Metadata provenance](../../problems.json).
