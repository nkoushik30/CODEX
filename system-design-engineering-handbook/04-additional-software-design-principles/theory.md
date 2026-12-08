# Additional software design principles

Design principles are tools for reducing avoidable change and failure. DRY, KISS, YAGNI, least astonishment, fail-fast and separation of concerns are useful when applied to real duplication, complexity and ownership—not used as slogans. This chapter explains their context, tradeoffs and misuse. The lab uses an immutable validated retry configuration to demonstrate fail-fast construction and explicit units; it does not establish a universal design style.

## Simplicity, duplication and change

KISS favors the simplest design that meets requirements and operational needs. YAGNI delays speculative capability until evidence supports it. DRY avoids duplicated knowledge that must stay consistent; two similar code blocks are not necessarily the same rule. Prematurely sharing them can couple unrelated change axes. Prefer a clear single source of business policy, but allow independent implementations when semantics may diverge.

## Separation, least astonishment and fail-fast

Separation of concerns isolates responsibilities with different owners/change rates. Least astonishment means interfaces behave as callers reasonably expect, with explicit surprises documented. Fail-fast validates invalid configuration or input near the boundary so failures are diagnosable; it does not mean crashing the whole service for recoverable request errors. Validate before costly side effects and return domain-appropriate errors.

## Other tradeoffs

Law of Demeter limits knowledge of object internals but does not ban all method chaining. Prefer composition and explicit dependencies where they reduce change coupling. Make illegal states unrepresentable when it improves safety without making integration cumbersome. Keep public API behavior stable and migration paths reversible. Every principle can be over-applied: abstraction, indirection and “no duplication” can all increase maintenance cost.

The fixture validates immutable retry parameters at construction and computes a capped attempt limit. It does not compare maintainability outcomes across teams. [Martin Fowler on DRY](https://martinfowler.com/bliki/DontRepeatYourself.html), [YAGNI](https://martinfowler.com/bliki/Yagni.html), [KISS](https://en.wikipedia.org/wiki/KISS_principle).
