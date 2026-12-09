# Heap judge adapters

Six standalone interfaces215/347/295MedianFinder/703KthLargest/253/1167include isolated JudgeChecks. Conventional MedianFinder/KthLargest primary names are discovered by validator/index scripts. No online submission/acceptance is claimed.

215embeds the tested primitive heap with all self-references renamed;prior quickselect variants remain preserved.347adds deterministic frequency/value ties and converts immutable output to int[].295supports addition-only medians and assumes nonempty queries.703requires positive k,retains observations and throws a rank-query exception before kvalues exist.253validates nonempty half-open intervals;1167checks core long cost to int. Shared23remains canonical in Chapter10 and uses original disjoint list nodes. Official metadata/access/premium status remain unverified.

[Lessons](../README.md) · [Answers](../SOLUTIONS.md) · [Validation](../../scripts/README.md)
