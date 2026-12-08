# Build artifacts, dependency locks and semantic versioning

**Priority:** P0 · **Prerequisites:** Git, application lifecycle and dependency management. **Goal:** create a tested, traceable artifact and promote it unchanged through release environments.

## Build and artifact

A build transforms source plus dependencies/configuration into an artifact such as a package, container image or executable. Build inputs include source revision, compiler/runtime, plugins, environment and dependencies. Reproducible builds aim for the same output from the same declared inputs; timestamps, network-resolved dependencies and nondeterministic tooling can vary output. Record provenance and artifact digest to identify what was tested and deployed.

Build once in CI from a reviewed commit. Run tests and scans against the artifact, publish to a controlled registry, then promote its immutable digest. Rebuilding separately in staging/production risks producing different bytes. Keep build and runtime dependencies distinct where possible. Pin toolchains/dependencies and use lockfiles; review updates rather than assuming pinning ensures safety.

## Dependency and supply-chain controls

Direct dependencies are declared by the application; transitive dependencies arrive through them. Lock files capture resolved versions but do not prove package integrity or license suitability. Protect private package registries and prevent dependency confusion. Generate an SBOM/provenance where supported and scan for vulnerabilities. Assess severity/exploitability/context and define a time-bound exception process.

Artifacts should have ownership, retention, access policy, provenance, version and promotion state. Avoid mutable tags as sole deployment identity. Container tags such as `latest` can move; digests are immutable content identifiers. Retain prior known-good artifacts for rollback according to policy.

## Semantic versioning

SemVer MAJOR.MINOR.PATCH communicates compatibility expectations for a declared public API: incompatible changes increment major, backward-compatible functionality increments minor, and backward-compatible fixes increment patch. The project must define what counts as public API and how prerelease/build metadata works. SemVer is communication, not proof that a change is compatible; tests and migration notes still matter.

## Practical tasks

1. Build a small application artifact from a clean checkout, run tests, record commit/digest and verify deployment consumes that exact digest.
2. Update one dependency lock entry and review transitive changes, tests, vulnerability/license signals and rollback.
3. Assign versions to a sequence of API changes and explain compatibility/migration assumptions.
4. Create SBOM/provenance metadata for a local sample artifact if tools are available; otherwise document the pipeline contract without claiming execution.

## Troubleshooting

- **Artifact differs across environments:** compare source commit, lock, build image, toolchain and environment variables.
- **Deployment pulls wrong image:** verify immutable digest and registry identity, not just mutable tag.
- **Build works on laptop only:** use clean CI image and check undeclared dependencies/system libraries.
- **Dependency resolution changes unexpectedly:** enforce lock/frozen install and review lockfile diff.
- **Rollback unavailable:** retain approved prior artifact and verify registry retention/access.

## References

[Semantic Versioning 2.0.0](https://semver.org/), [SLSA](https://slsa.dev/), [SPDX](https://spdx.dev/), [npm lockfiles](https://docs.npmjs.com/cli/v10/configuring-npm/package-lock-json), [Maven](https://maven.apache.org/guides/), [Gradle](https://docs.gradle.org/current/userguide/userguide.html). Sources were blocked by HTTP tunnel 403; current tool-specific commands were not verified.
