# DP foundation judge adapters

Eight standalone Solution interfaces509/70/403/62/63/64/120/931 embed only their tested helpers and each have local JudgeChecks. Exact BigInteger counts/costs use checked int conversion at judge boundaries; no numeric truncation.70 explicitly tests45fits/46overflow.403 uses(index,lastJump) reachability and returns existence; singleton0 succeeds.63 validates binary obstacles and all adapters preserve source inputs.64/120/931 reject empty value queries rather than inventing a numeric minimum; their cores return Optional.empty. Prior recursion509 examples remain preserved, while this chapter is the canonical DP link.

Local passes are not online acceptance. Metadata is secondary/unverified, access/premium unknown, learner status Not Started. [Lessons](../README.md) · [Validation](../../VALIDATION_REPORT.md)

Five subset/coin interfaces416/494/322/518/377 add local checks.416 preserves occurrence identity;494 counts indexed zero signs exactly before checked int conversion.322 maps impossible exact amount to−1;518 counts unordered combinations and377 ordered sequences. Coin inputs are positive denominations and duplicates are deduplicated. Explicit numeric tables cap at1,000,000; larger needed state domains throw, never return false/zero as a resource shortcut. All source arrays preserved.
