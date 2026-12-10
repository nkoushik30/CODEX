# Chapter 19: Dynamic Programming — Cheat Sheet

- Define input constraints and return contract before selecting an algorithm.
- State the invariant and prove why each update preserves it.
- Test empty, singleton, duplicate, extreme and overflow-sensitive cases.
- Java target: 17; prefer explicit types, safe arithmetic and `ArrayDeque` for stacks/queues.
- See [the Java reference](../JAVA_DSA_REFERENCE.md) and [complexity sheet](../COMPLEXITY_CHEAT_SHEET.md).

DP foundations: write state/meaning, legal transitions, base/unreachable semantics and dependency order. Cache null separately from zero. Exact F/stairs counts grow in bit width; rolling is constant references, not bytes. Frog energy uses index; crossing needs(index,lastJump). Right/down counts add disjoint last moves, blocked cells reset0. Signed grid costs use min and exact sums. Triangle c/c+1 permits left-to-right rolling; falling prior c−1/c/c+1 needs a fresh row.

Subset/Target Sum: indexed occurrences, descending sums; zeros preserve feasibility but double sign counts. Partition target total/2; signs minus subset(S−target)/2. Unlimited positive-weight max scans upward; bounded binary bundles scan downward. Coins: positive unique denominations, coin-outer unordered versus amount-outer ordered; minimum impossible is absent. Rod: mandatory exact fill, null unreachable, negative optima retained. Numeric cap1,000,000 is a resource contract, not a false/zero shortcut.

Text DP: LCS prefix mismatch=max skips; common substring ending mismatch=0/globalmax. Edit prefix=min insert/delete/substitute; distinct subsequences sum exclude/include with descending target indices. Glob star skips1 or consumes1, regex star skips2 or repeats its atom; validate grammar and full-string semantics. LPS interval pairs equal endpoints; palindrome cuts reuse interval predicate then prefixminimum with internalcuts0=-1/publicempty0. All rawUTF16, exact counts and explicit cell/work cap.

LIS/LDS: ending DP quadratic withparents; tails use a dominating boundary and binarysearch, summarytails notalwaysawitness. Exact LIS counts replace onlonger/add ontie, indexedduplicates distinct. Stocks: day/budget/holding axes, terminalopenhold impossible; single minimum, unlimited positivechanges, K oldholding+descendingbudgets, largeK shortcut onlywithoutfee/cooldown. Fee changesreward; cooldown changesreadiness transitions. Longprofit andguardedMIN sentinel; genericplan statecap explicit.

Remaining DP: interval final split(matrix chain), final removal(balloon), final prefix block(partition), digit tight/started, exact outcome counts/sample space, zero-sum role subtraction and normal-play losing child, transition windows, tree reroot n−2size, graph state layers and mask/last+closing edge. Newly generated material is untested by explicit user instruction.
