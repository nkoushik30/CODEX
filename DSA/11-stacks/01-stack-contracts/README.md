# Stacks: LIFO contracts, bounded arrays, linked nodes and ArrayDeque

## A — Purpose and contract

A stack exposes push, pop and peek on one end: the last successfully pushed live value is the first removed. StackStructures.Fixed has an explicit nonnegative capacity, push returns false at capacity, and pop/peek return OptionalInt.empty at underflow. Linked has no configured capacity; memory and checked int size still bound it. All int values, including MIN_VALUE, are valid data. Examples are single-threaded; a compound peek/pop sequence is not atomic across threads.

## B — Invariant and correctness

For Fixed, 0≤size≤capacity and live values occupy data[0..size). Top is data[size−1]. Successful push extends that prefix; pop shortens it; failure leaves it unchanged. For Linked, head is the newest live node and following next enumerates decreasing insertion times. Publishing a new head retains the former chain, and pop advances exactly one link. Both representations simulate the same abstract sequence, proving LIFO and termination of each constant-size edit.

## C — Model

```text
bottom [4, -1, 7] top        Fixed: data[0..size), size=3
head -> 7 -> -1 -> 4 -> null Linked: newest first
push(9) appends at top       pop() removes only top
```

With ArrayDeque<Integer>, choose push/pop/peek consistently at the head. offerFirst/pollFirst/peekFirst are equivalent end choices with different failure contracts. Null elements are forbidden, making null a usable absence result. java.util.Stack is a legacy synchronized Vector subclass; ArrayDeque is the usual single-threaded stack choice.

## D — Steps

Fixed push first compares size with capacity, then writes and increments. Pop checks empty before decrement/read; stale primitive cells outside the live prefix are inaccessible and need not be cleared. Linked push checks size growth before publishing a newly allocated Link; pop saves value, advances head and decrements. For an object array, clear a popped slot to release its reference; that retention issue differs from this int[] example.

## E — Complete Java

[StackStructures.java](../examples/StackStructures.java) contains complete Fixed and Linked classes. [StackChecks.java](../tests/StackChecks.java) drives both against an ArrayList sequence model; the bounded model rejects exactly when full. It checks unchanged size/peek after failed operations and all int payload semantics. The chapter command compiles/runs both using Java17.

## F — Normal and boundary dry runs

Normal Fixed capacity3: push4→[4], push−1→[4,−1], peek→−1 without removal, pop→−1 leaving[4], pop→4 leaving[]. Linked with the same pushes/pops returns identical results; its head moves −1→4→null.

Boundary capacity1: pushMIN→true, push9→false leaves[MIN], peek→MIN, pop→MIN, next pop→empty. Capacity0 rejects every push while remaining empty. Empty Linked pop/peek return empty; its first successful push creates one node. These are domain-level overflow/underflow, not a demonstration of JVM call-stack exhaustion.

## G — Approaches

A fixed array gives predictable storage and worst-case constant-time accepted operations, at a chosen capacity. A resizing array offers amortized constant push with occasional O(n) copy and no configured full state. A linked stack avoids resizing but allocates a node per push and has poorer locality. ArrayDeque provides a mature resizable implementation, forbids null and boxes int. Choose based on required API and allocation behavior rather than assuming all stacks have identical overflow semantics.

## H — Complexity

Fixed construction O(capacity) initialization time/storage, then O(1) push/pop/peek/size. Linked O(1) structural work per operation, O(n) live nodes; actual allocation/GC costs are runtime dependent. ArrayDeque push/pop are amortized O(1), O(n) backing storage; a growth event is O(n). None of these bounds promises allocation can never fail. Iterating or copying a stack costs O(n) and is a separate operation.

## I — Recognition

Use a stack for most-recent unmatched work: nesting, undo, parser operators, unfinished DFS calls and nearest candidates. If the oldest item must leave first, that is a queue. If arbitrary minimum priorities must leave first, a heap may fit. A stack restricts the exposed operation order; it is not just another name for any list.

## J — Common mistakes

Do not mix addLast with pop (head removal), return −1 for underflow when −1 is valid, write before checking full, decrement an empty size, expose mutable internal links, or promise worst-case O(1) for a resizing implementation. Returning OptionalInt.empty and throwing NoSuchElementException are both defensible APIs, but callers must know which one applies.

## K — Practice

Original tasks: implement capacity0/1 stacks and match an ArrayList model; then replace the storage with ArrayDeque without changing observed LIFO behavior. Must Do: [155. Min Stack](https://leetcode.com/problems/min-stack/), reported Medium, after the next lesson. [20. Valid Parentheses](https://leetcode.com/problems/valid-parentheses/), reported Easy. Metadata/access unverified; learner status Not Started.

## L — Worked task

Suppose a caller pushes−1 and tests pop()==−1 to detect emptiness. That cannot distinguish valid data from failure. OptionalInt.of(−1) versus OptionalInt.empty fixes the ambiguity while preserving the entire int domain. A judge API may instead guarantee pop is called only when nonempty; that is a different precondition, not permission to hide absence in an undocumented sentinel.

## M — Exercises

1. Implement Fixed with explicit capacity and verify every operation against a sequence model.
2. Draw the exact linked-head changes for push4,push−1,pop,pop,pop. Identify which failed operation changes nothing. [Answers](../SOLUTIONS.md#1-stack-contracts).

## N — Interview checks

Why does Linked not become unbounded in real memory? Each live entry requires storage. What is the abstract state? The ordered live sequence, independent of representation. What differs between poll and pop in ArrayDeque? Empty poll returns null; pop throws. Why clear object-array slots? To avoid retaining logically removed objects.

## O — Revision and references

Rebuild the representation invariant before coding. Java17 ArrayDeque source/docs were retrieved/read at the pinned OpenJDK snapshot; [source receipts](../../research/source-checks.json). Actual JDK growth is implementation-specific, so no exact growth multiplier is claimed. This teaching fixed array and immutable Link implementation are original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [20. Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | Easy | Stack, String, Parentheses | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#20) | Not Started |
| [150. Evaluate Reverse Polish Notation](https://leetcode.com/problems/evaluate-reverse-polish-notation/) | Medium | Stack, Array, Math | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#150) | Not Started |
| [155. Min Stack](https://leetcode.com/problems/min-stack/) | Medium | Stack, Design | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#155) | Not Started |

[Previous lesson](../../10-linked-lists/07-lfu/README.md) · [Next lesson](../02-delimiters-minimum/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
