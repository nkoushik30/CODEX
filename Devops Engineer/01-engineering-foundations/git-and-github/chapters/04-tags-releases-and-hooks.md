# Git tags, releases and hooks

**Priority:** P0 · **Prerequisites:** commits, branches and PRs. **Goal:** mark deployable versions and automate local checks without mistaking hooks for a security boundary.

## Tags and releases

A lightweight tag is a named reference to a commit. An annotated tag is a separate Git object containing tagger, date, message and optionally signature. Release tags should identify an immutable source point; moving a release tag can break reproducibility and trust. Sign/verify tags according to team policy and preserve build provenance. A GitHub Release can attach notes/artifacts to a tag but does not itself prove artifacts were built from that tag.

Semantic versioning uses MAJOR.MINOR.PATCH to communicate compatibility expectations, but teams must define compatibility precisely and test actual behavior. Changelogs should explain user impact, migrations, security fixes and deprecations. Build artifacts from a known commit and promote immutable artifact digests rather than rebuilding from mutable branches.

## Hooks

Git hooks are scripts invoked at lifecycle points such as pre-commit, commit-msg or pre-push. They can format, lint or prevent common local mistakes, but client-side hooks can be skipped and are not distributed automatically by ordinary clone. Use hooks for fast feedback, then enforce critical checks in protected CI/server-side policy. Keep hook scripts fast and portable; document installation and versioning. A failing hook should explain repair steps.

## Release workflow

1. Merge reviewed changes and required checks into the protected branch.
2. Create a version tag on the intended commit and verify its object/commit.
3. Build artifact with source revision and provenance metadata.
4. Scan/test and publish immutably.
5. Draft release notes and migration/rollback plan.
6. Deploy progressively, verify health and record artifact digest.

## Practical tasks

1. Create annotated and lightweight tags in a temporary repository; inspect commit/object differences and verify the release points to intended commit.
2. Add a local pre-commit hook that runs a quick format check; demonstrate that CI repeats the check independently.
3. Produce a release note for a sample breaking change with migration and rollback guidance.

## Security and mistakes

Never commit secrets in tag messages or release notes. Protect signing keys. Avoid silently retagging a published release. Do not rely on local hooks for required compliance controls. Do not attach an unverified artifact to a release. Treat release assets and checksums as supply-chain claims requiring trustworthy generation and verification.

## References

[Git tag](https://git-scm.com/docs/git-tag), [Git hooks](https://git-scm.com/docs/githooks), [GitHub Releases](https://docs.github.com/repositories/releasing-projects-on-github/about-releases), and [Semantic Versioning](https://semver.org/). External pages were blocked by HTTP tunnel 403; command semantics and current platform features were not fetched.
