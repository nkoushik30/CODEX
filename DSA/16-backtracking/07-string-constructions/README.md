# Palindrome partitions and balanced parentheses

## A — Purpose and contract

Palindrome partitioning returns every sequence of nonempty substrings whose concatenation is the input and each of which is a palindrome. Equality is by raw UTF-16 units. Parentheses generation returns all balanced strings with n pairs. Empty text has one empty partition; zero pairs has one empty string. Results are immutable and searches throw rather than truncate at configured limits.

## B — Invariant and correctness

Partition state is the next uncovered index. A precomputed table has pal[i][j] true exactly when equal endpoints enclose either a length≤2 interval or a smaller palindrome. Trying every palindromic prefix and recursing at end+1 covers every cut sequence once.

Parentheses state is `(opens,closes,path)` with0≤closes≤opens≤n. Add '(' only below n and ')' only below opens. Every balanced string satisfies those prefix inequalities, so pruning removes no valid result. Terminal closes==n forces opens==n and length2n.

## C — State model

```text
aab partitions: a | a | b ; aa | b
n2 parentheses: (( )) → (()) ; () () → ()()
```
A partition cuts between units; a parentheses decision chooses the next unit.

## D — Algorithm steps

Fill the palindrome table from decreasing i so the interior interval is already known. Enumerate valid ends from start upward, append a substring, recurse and remove it. For parentheses append a permitted bracket, recurse and restore StringBuilder length in finally. Precheck required depth n or2n against the explicit limit.

## E — Executable Java

[BacktrackingGenerators.java](../examples/BacktrackingGenerators.java) methods `palindromePartitions` and `parentheses`; tests compare all cut masks and all binary bracket strings on small lengths. The DP table and search are both in the complete source; no external code is required.

## F — Two matched dry runs

Partition normal aab: start0 end0 accepts a; start1 accepts a; start2 accepts b, emit[a,a,b]. Backtrack to start0 end1 accepts aa, then b, emit[aa,b]. Boundary empty text directly emits[] as one partition; ab emits[a,b] only.

Parentheses normal n3 follows '(' first and emits `((()))`, `(()())`, `(())()`, `()(())`, `()()()` in that order. Boundary n0 emits `""` once; n1 chooses '(' then ')' and emits `()`. A ')' at an empty prefix is never entered.

## G — Baseline and improvements

A baseline partitions by all2^(n-1) cut masks and validates every piece. DP reduces repeated palindrome checking, though output remains exponential. For brackets, enumerate all2^(2n) binary strings then validate; prefix pruning visits only prefixes that can still be balanced. Counting Catalan numbers is a different task with much smaller output.

## H — Complexity

Palindrome DP uses O(n²) time/space. Search has at most2^(n-1) partitions for nonempty text; a safe O(n²·2^n+n²) bound includes scans and substring copying. Stored output can contain Θ(n2^n) characters plus list/object overhead; frames/path O(n). Parentheses has Cn balanced outputs; time O(n·Cn) including copying, path/frames O(n), output Θ(n·Cn); n0 is constant. Cn=binomial(2n,n)/(n+1).

## I — Recognition

Use preprocessing when many search decisions repeat the same interval predicate. Balanced delimiters suggest a prefix feasibility condition. A validator checks a complete candidate; a generator uses the condition to avoid constructing invalid candidates.

## J — Failures and edge cases

Do not omit singleton palindromes, allow empty pieces (which prevent progress), or test only equal endpoints without checking the interior. Do not confuse full-string palindrome with partition feasibility: every string can be partitioned into units. Raw surrogate units may be split; grapheme/code-point palindrome behavior is outside this API.

## K — Practice

LC131 Palindrome Partitioning and22 Generate Parentheses, reported Medium. Budget40 minutes each; Not Started and official metadata unverified. Adapters reproduce the tested helper logic with judge-oriented limits.

## L — Worked reasoning

For aaaa, every possible cut works, giving2^3=8 partitions; this witnesses exponential output despite the quadratic table. For n3, C3=20/4=5, matching the five emitted strings. Counts alone do not validate ordering or contents; independent oracles compare sets as well.

## M — Exercises

1. List all partitions of aba.
2. Trace n2 parentheses including a rejected ')' branch condition.
3. Explain why a palindrome table does not make enumeration quadratic. [Answers](../SOLUTIONS.md#7-string-generation).

## N — Interview questions

Can the empty string be a partition piece? No; only the whole empty input has an empty partition. Why closes<opens rather than closes<n? Every prefix must have a matching earlier open. What measures Unicode here? Java char units.

## O — Revision and references

Original explanations, proofs and local implementations. [Reference receipts](../../research/source-checks.json) record actual retrievals; the Java collection contracts used by the code are shared references. No online acceptance or official LeetCode metadata verification is claimed. Output snapshots survive rollback because strings are immutable and nested lists are copied.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [22. Generate Parentheses](https://leetcode.com/problems/generate-parentheses/) | Medium | String, Dynamic Programming, Backtracking, Parentheses | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#22) | Not Started |
| [131. Palindrome Partitioning](https://leetcode.com/problems/palindrome-partitioning/) | Medium | String, Dynamic Programming, Backtracking | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#131) | Not Started |
| [46. Permutations](https://leetcode.com/problems/permutations/) | Medium | Array, Backtracking | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#46) | Not Started |

[Previous lesson](../06-maze-word-search/README.md) · [Next lesson](../08-graph-constraints-bound/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
