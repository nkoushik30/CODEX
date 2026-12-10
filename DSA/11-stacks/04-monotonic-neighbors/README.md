# Monotonic candidates: nearest strict neighbors, stock spans and temperatures

## A — Purpose and contract

nearest(a,right,greater) returns the nearest index on the chosen side with strictly greater or strictly smaller value; missing index−1. Input is unchanged and every int value is valid. Four combinations cover next/previous greater/smaller. stockSpan includes today and consecutive preceding prices≤today. dailyTemperatures returns distance to a strictly warmer future day, or0 when absent.

## B — Invariant and correctness

Scan toward the queried side: right-neighbor queries scan right-to-left; previous queries scan left-to-right. Before pushing i, remove stack candidates that cannot satisfy its strict comparison. Such a removed j is dominated for future queries by i: i is closer to those future positions and at least as good in the requested value ordering. After removal, top is the nearest surviving qualifying candidate. Greater queries retain strictly decreasing values bottom-to-top; smaller queries strictly increasing. Each index enters once/leaves at most once, proving both correctness and linear aggregate work.

## C — Model

```text
next greater: scan from right to left; pop value<=current
previous greater: scan left to right; pop value<=current
next smaller / previous smaller: pop value>=current
stack stores INDICES, enabling both identity and distances
```

## D — Steps

For each i, pop the invalid top repeatedly; answer its surviving top or−1; then push i. Span=i−previousGreater[i], with−1 naturally giving i+1. Temperature distance=nextGreater[i]−i, with missing converted to0. Compute indices first to avoid ambiguity between a missing neighbor and a valid neighbor with value−1.

## E — Complete Java

[MonotonicStacks.java](../examples/MonotonicStacks.java): nearest,stockSpan,dailyTemperatures. [StackChecks.java](../tests/StackChecks.java) independently scans each side, extends spans backward and checks duplicate/signed arrays without relying on another monotonic implementation. Adapters[496](../leetcode-solutions/496/Solution.java),[739](../leetcode-solutions/739/Solution.java).496 requires distinct nums2 values and nums1 membership so a value→answer map is unambiguous.

## F — Normal and boundary dry runs

Normal a=[2,1,2,4,3]: next greater indices[3,2,3,−1,−1]; previous greater[−1,0,−1,−1,3]; next smaller[1,−1,−1,4,−1]; previous smaller[−1,−1,1,2,2]. For next greater, starti4 stack[4];i3 pops4 as3≤4,answer−1,push3;i2 sees4at3,answer3; i1 sees2at2,answer2; i0 pops1at1and2at2,answer3. Boundary[2,2] has no strict greater OR smaller neighbor on either side; all four results[−1,−1]. Using< instead of≤ would incorrectly retain equal values for greater queries.

Stock normal[100,80,60,70,60,75,85] yields[1,1,1,2,1,4,6]; at75 the previous greater is80at1,span5−1=4. Boundary[5,5,5] yields[1,2,3] because equals belong in the span. Temperatures normal[73,74,75,71,69,72,76,73]→[1,1,4,2,1,1,0,0]; day2waits to6. Boundary[30,30]→[0,0], not[1,0], because equal is not warmer. Empty arrays yield empty outputs.

## G — Approaches

Brute force scans O(n²) in monotone worst cases and is a useful oracle. Sorting destroys positional nearestness. A segment tree can answer richer threshold queries in O(log n) with more setup, but this offline adjacent-candidate pattern needs only a monotonic stack. An online stock-span variant stores(price,aggregated span); each popped span can be merged into today's rather than retaining every index.

## H — Complexity

O(n) time and O(n) auxiliary/output space; an individual iteration may pop many items but total pushes/pops≤2n. The potential argument charges each pop to its unique earlier push. Output index arrays cost O(n); ArrayDeque stores at most n indices. Values may be negative/extreme because comparisons do not subtract.

## I — Recognition

“First greater/smaller to a side,” “days until warmer,” and “consecutive preceding no-greater prices” expose nearest qualifying boundaries. Identify strict versus nonstrict before choosing a pop inequality. If candidates can become useful again after removal, the dominance proof has failed and this pattern may not apply.

## J — Common mistakes

Do not confuse scan direction with answer direction, use values where duplicate identity matters, retain equals for strict queries, promise each iteration is O(1), or sort before seeking nearest positions. Missing−1 is an index sentinel; converting to a value requires an API-specific choice, as496 does.

## K — Practice

Must Do496 (reported Easy,25min),739 (Medium,30min). Recommended[901. Online Stock Span](https://leetcode.com/problems/online-stock-span/) (Medium,35min) after deriving aggregated online spans.901 is practice only; the current source is the offline stockSpan. Metadata/access unverified; Not Started.

## L — Worked task

For496 nums1[4,1,2],nums2[1,3,4,2], next greater indices in nums2 are[1,2,−1,−1], so map values1→3,3→4,4→−1,2→−1 and return[−1,3,−1]. Mapping by value is justified only by the problem's distinct-value domain. General duplicate arrays use index outputs from nearest instead.

## M — Exercises

1. Derive all four nearest arrays for[2,1,2,4,3], then change the question to greater-or-equal and adjust the pop rule.
2. Explain[5,5,5] stock spans versus[30,30] warmer-day distances. [Answers](../SOLUTIONS.md#4-monotonic-neighbors).

## N — Interview checks

Why can a popped candidate never return? The newer/closer dominator handles every future position for which it could qualify. Why is total work linear? Each index has one push and at most one pop. Why do equal stock prices merge but equal temperatures not answer? Their predicates are≤for span continuation versus>for warming.

## O — Revision and references

Rebuild the candidate-dominance proof rather than memorize four inequalities. CP minimum-stack/queue and OpenJDK ArrayDeque snapshots were retrieved/read; [receipts](../../research/source-checks.json). Nearest implementations, brute-force tests and traces here are original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [739. Daily Temperatures](https://leetcode.com/problems/daily-temperatures/) | Medium | Stack, Array, Monotonic Stack | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#739) | Not Started |
| [496. Next Greater Element I](https://leetcode.com/problems/next-greater-element-i/) | Easy | Stack, Array, Hash Table, Monotonic Stack | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#496) | Not Started |
| [901. Online Stock Span](https://leetcode.com/problems/online-stock-span/) | Medium | Stack, Design, Data Stream, Monotonic Stack | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#901) | Not Started |

[Previous lesson](../03-expressions/README.md) · [Next lesson](../05-rectangles/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
