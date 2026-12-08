# Python engineering for AI

**Priority:** P0 · **Goal:** build AI components as maintainable software rather than notebook-only experiments.

## Environment and dependencies

Use a supported Python version, isolated virtual environment, a dependency lock, and repeatable commands. Separate reusable code from notebooks. Pin direct dependencies and capture the resolved environment for model runs. Avoid installing packages into a system interpreter or silently depending on notebook state.

```bash
python -m venv .venv
. .venv/bin/activate
python -m pip install -r requirements.txt
python -m pytest
```

For production, use a maintained packaging/build workflow and scan dependencies. Keep secrets outside source and notebooks. A fixed random seed improves repeatability for some operations but does not guarantee determinism across hardware, kernels or library versions.

## Design patterns

Use small typed functions for transformation and validation. Define interfaces around model inference so callers can substitute a fake model in tests. Separate I/O, model logic and orchestration. Use dataclasses or validated schemas for structured inputs/outputs. Handle expected timeouts and API errors explicitly; preserve trace IDs while redacting credentials and sensitive payloads.

Use `pathlib` for filesystem paths, context managers for resource lifetime, structured logging, and `subprocess.run` with argument lists instead of shell-string construction. For network calls, set explicit timeouts and bounded retries only when operation semantics permit retries.

## Testing AI components

Unit-test deterministic preprocessing, schema validation and business rules. Use contract tests for model/provider interfaces. For nondeterministic generation, avoid brittle exact-string assertions: check schema, safety constraints, task metrics and curated semantic cases. Maintain regression examples for previously observed failures and clearly label model-dependent tests.

## Practical tasks

1. Package a text-cleaning pipeline with typed inputs, tests and a CLI.
2. Wrap an inference provider behind an interface and test timeouts with a fake provider.
3. Add structured logs with request IDs and prove secrets and raw sensitive content are excluded.

## References

Python docs: <https://docs.python.org/3/> · pytest: <https://docs.pytest.org/> · Python packaging: <https://packaging.python.org/en/latest/>


## Complete topic chapter

Read [Python runtime, projects and testing](chapters/01-runtime-projects-and-testing.md), then attempt its [five engineering scenarios](scenarios/README.md) before reading the separate [solution notes](scenarios/SOLUTIONS.md).


## Assessment and task files

Use the [assessment](assessment.md) and its [separate solutions](assessment-solutions.md). The provider challenge lives in [practical tasks](practical-tasks/task-02-provider-adapter.md); do not configure a paid provider for it. The executable JSONL example and unit tests are in [examples](examples/).


Dependency management is covered in [chapter 02](chapters/02-dependency-management.md).
