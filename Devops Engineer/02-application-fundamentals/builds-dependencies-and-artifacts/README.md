# Builds, dependencies and artifacts

**Priority:** P0 · **Goal:** create repeatable builds and traceable artifacts.

Build tools resolve dependencies, compile/package code, run tests and produce artifacts. Maven and Gradle are common in Java; npm is common in JavaScript/TypeScript. Lockfiles and explicit tool/runtime versions improve repeatability, but do not by themselves guarantee bit-for-bit reproducibility. Pin dependencies thoughtfully and update them through reviewed automation.

Semantic versioning communicates compatibility intent as MAJOR.MINOR.PATCH, but consumers must still review actual API behavior. Artifacts belong in a controlled registry such as ECR or a language-specific repository; use immutable identifiers/digests where supported. Promote the same artifact between environments rather than rebuilding from a mutable branch.

A software bill of materials (SBOM) records included components. Provenance records where/how an artifact was built. Both help incident response and vulnerability remediation, but neither guarantees safety without trustworthy generation and verification.

## Practical work

1. Clean-build a small app twice and compare dependencies and output behavior.
2. Add a lockfile, document update policy, and scan for known vulnerable dependencies.
3. Produce an artifact with commit/version metadata and verify that the deployment consumes the exact artifact digest.

## References

Maven: <https://maven.apache.org/guides/> · Gradle: <https://docs.gradle.org/current/userguide/userguide.html> · npm: <https://docs.npmjs.com/> · SPDX: <https://spdx.dev/>

For immutable builds and versioning, see [artifact builds and SemVer](chapters/01-artifact-builds-and-semver.md).
