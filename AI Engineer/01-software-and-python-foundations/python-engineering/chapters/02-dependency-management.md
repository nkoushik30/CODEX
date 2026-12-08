# Python dependency management for AI systems

**Priority:** P0 · **Prerequisites:** Python environment and package basics. **Goal:** make a runtime install repeatable and auditable across a laptop, CI runner and deployment image.

## Dependency terms

A direct dependency is declared by your project; a transitive dependency is required by another package. A package distribution is an installable artifact, while an import name can differ from the distribution name. A version constraint defines allowed versions; a lockfile records a selected dependency graph. A virtual environment isolates Python packages but does not isolate native libraries, the operating system, GPU driver or network access.

For AI workloads, compiled extensions and accelerator libraries add compatibility dimensions: Python ABI, operating system, CPU architecture, framework build, CUDA/runtime/driver and device. Matching a package version number alone may not create a compatible environment. Follow the current official framework installation matrix; this environment could not fetch external documentation to verify current versions.

## Declare, resolve, lock and install

Use a project metadata file (`pyproject.toml` is the modern standard for Python project configuration) to declare package metadata and direct dependencies. Choose a resolver/lock tool supported by the project; commit its lockfile when the project expects reproducible installs. Install from the lock using the tool's frozen/locked mode in CI so a build fails if declarations and lock drift apart. Avoid ad hoc `pip install` in production entry points.

```bash
python -m pip install -r requirements.txt
python -m pip freeze
python -m pip check
```

`pip freeze` reports currently installed distributions; it does not distinguish direct from transitive dependencies and is not by itself a reviewed dependency policy. `pip check` reports incompatible installed requirements. Use an explicit lock workflow for your chosen packaging tool and verify its semantics/version before adopting commands.

## Safe update process

1. Update direct constraints intentionally and regenerate the lock.
2. Review transitive changes and package source/maintainer signals.
3. Run unit, integration, model-quality and performance regression checks.
4. Scan for known vulnerabilities and license-policy issues.
5. Build in a clean environment and compare artifact metadata.
6. Roll out gradually and keep a known-good lock/artifact for rollback.

Automated update bots reduce manual work but do not approve changes automatically. A vulnerability score is evidence for triage, not a complete risk decision. A new dependency expands supply-chain exposure and should have an owner and reason.

## Private indexes and credentials

Package indexes can contain internal packages; protect them with scoped short-lived credentials, TLS and repository access controls. Do not put tokens in source URLs, lockfiles, Docker layers or build logs. Pinning to an internal index does not prove package integrity. Prefer hashes/signatures and trusted artifact provenance where supported. Prevent dependency-confusion risks by managing package namespace and index priority intentionally.

## Reproducibility boundaries

A lockfile improves consistency of Python package resolution. Reproducing an ML result may additionally require data snapshots, preprocessing code, random seeds, model checkpoints, prompt/template versions, hardware, drivers, native system libraries and evaluation protocol. Even then, nondeterministic kernels or external hosted models may prevent bit-for-bit reproduction. Record the boundary precisely rather than claiming a lockfile makes an experiment fully reproducible.

## Troubleshooting

- **Wrong package appears imported:** print `sys.executable`, `module.__file__`, and `python -m pip --version`; check local files shadowing common module names.
- **Resolver conflict:** inspect declared constraints and dependency tree; update a compatible set deliberately rather than forcing an install that leaves inconsistent metadata.
- **Works on CPU, fails with GPU:** compare framework build, driver/runtime, GPU architecture and OS support against vendor matrices.
- **CI differs from laptop:** install from a clean lock in the same base image; compare Python, platform, native libraries and environment variables.
- **Unexpected transitive update:** enforce locked/frozen install in CI and review generated lock changes.

## Practical work

1. Convert an informal requirements list into declared direct dependencies and a lock; demonstrate clean installation and `pip check`.
2. Propose a framework update, inspect transitive/native changes, run tests, and write rollback instructions.
3. In a disposable local container, compare Python-only lock reproducibility with full OS/accelerator constraints and document what remains unpinned.

## References

[Python Packaging User Guide](https://packaging.python.org/en/latest/), [pip user guide](https://pip.pypa.io/en/stable/user_guide/), [Python `venv`](https://docs.python.org/3/library/venv.html), and your selected AI framework's official installation matrix. The source pages could not be fetched because network access returned HTTP tunnel 403, so exact current version commands are not independently verified.
