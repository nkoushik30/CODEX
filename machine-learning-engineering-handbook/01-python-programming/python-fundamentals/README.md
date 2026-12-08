# Python fundamentals · runtime and data boundaries

**Priority:** P0. **Level:** Beginner to intermediate. **Environment:** CPython 3.12. **Time:** 6–9 hours. **Prerequisites:** shell navigation and basic programming. **Last checked:** 2026-12-08.

Reproducible ML begins with executing the same code on the same inputs. This package uses a tiny synthetic latency batch to show how a runtime chooses code, how Python binds and shares objects, and how input validation protects downstream summaries. Work from interpreter observation to a repeatable CLI and finish by diagnosing real engineering failure modes on small fixtures.

## Learn and run

- [CPython execution, names and object identity](chapters/01-runtime-names-and-execution.md) explains code objects, frames, defaults, mutability and lookup rules.
- [A streaming Python boundary for ML data](chapters/02-batch-boundaries-and-streaming.md) develops a validated JSON Lines profiler and a worked numerical example.
- [Types, conversions, operators and control flow](chapters/03-types-conversions-operators-and-control-flow.md) includes a verified numeric feature classifier, [practice](practical-tasks/numeric-types.md), [scenarios](numeric-scenarios.md), [interview review](numeric-interview-questions.md) and [assessment](numeric-assessment.md).
- [Functions, arguments and scope](chapters/04-functions-arguments-and-scope.md) includes a training-only fitted transform, [practice](practical-tasks/functions-and-scope.md), [scenarios](function-scenarios.md), [interviews](function-interview-questions.md) and [assessment](function-assessment.md).
- [Collections, slicing and copying](chapters/05-collections-slicing-and-copying.md) demonstrates detached feature snapshots and stable label maps with [practice](practical-tasks/collections-and-copying.md), [scenarios](collection-scenarios.md), [interviews](collection-interview-questions.md) and [assessment](collection-assessment.md).
- [Exceptions, files, modules and packages](chapters/06-exceptions-files-modules-and-packages.md) builds a streaming feature import with [practice](practical-tasks/exceptions-and-packages.md), [scenarios](import-scenarios.md), [interviews](import-interview-questions.md) and [assessment](import-assessment.md).
- [Latency profile notebook](notebooks/01-latency-profile.ipynb) verifies a hand calculated mean, the standard library result, and the CLI result.
- [Practical tasks](practical-tasks/README.md), [separate exercise solutions](solutions/practical-tasks.md), [interview questions](interview-questions.md) and [assessment](assessment.md) support independent practice.
- [References](references.md) record accessible primary material and research limits.

From this directory run `python -m examples.profile_batch datasets/latency.jsonl`, then run `python -m unittest discover -s tests -v`. Approved inputs and errors have distinct exit behavior. Verify your changes with a fresh shell or notebook kernel.

## KEY NOTES FOR REVISION

### Must remember

- CPython compiles source to code objects and interprets executable instructions.
- A function object associates code with defaults, globals and any closure values.
- Python name assignment binds a reference. It does not copy the original object.
- `is None` uses identity and `==` uses comparison rules.

### Must understand

- Import can execute module top level code. A main guard separates a CLI from importable functions.
- Defaults are computed when the definition runs and can persist across calls.
- Class namespaces and function lookup have different rules. Methods use explicit attribute access.
- A shallow copy shares child references. Copy only what the boundary needs to own.

### Must practice

- Rebuild notebook evidence from a fresh kernel.
- Reproduce a missing local and explain why an outer name is not used.
- Keep error status and diagnostic output distinct from program data.
- Verify aggregate means from exact sums and counts on uneven partitions.

### Frequently asked interview concepts

- Bytecode and specialization are implementation details.
- `bool` is an `int` subclass. Choose validation based on the data contract.
- A generator can suspend while preserving execution state.

### Common production mistakes

- Sharing mutable default lists across runs.
- Reading an entire line before checking its byte size cap.
- Treating an empty valid dataset as an unreadable input or assigning zero as its mean.
- Claiming model quality from an input summary.

## Additional scenarios

Complete [five practical engineering scenarios](scenarios/README.md) on shared transforms, streaming, notebook state, reliable failure and replay aggregation. Compare with [worked solutions](solutions/scenarios.md) after verifying your own implementation.
