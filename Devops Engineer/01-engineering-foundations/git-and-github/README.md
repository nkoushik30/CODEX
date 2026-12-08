# Git and GitHub workflows

**Priority:** P0 · **Prerequisites:** terminal basics · **Target:** produce small, reviewable and recoverable changes.

## Git's model

Git stores snapshots of tracked content. The working tree is the checked-out files; the index (staging area) is the proposed next snapshot; a commit points to a tree and parent commit(s). A branch is a movable name for a commit. Remotes are named references to other repositories and are not the repository itself.

```bash
git status --short
git diff
git diff --cached
git add path/to/change
git commit -m "Describe the change"
git log --oneline --decorate --graph -10
```

Review staged content before committing. Do not commit secrets, generated artifacts, environment files, private keys or cloud state. Add focused ignore rules and rotate credentials immediately if exposed.

## Branching and integration

Use short-lived branches with a clear purpose. Merge preserves branch history; rebase replays commits on a new base and rewrites commit IDs. Do not rebase commits others already depend on unless the team agrees. Resolve conflicts by understanding both changes, then run relevant checks and inspect the final diff.

- `git restore FILE` discards unstaged changes to that file; inspect first.
- `git restore --staged FILE` removes it from the index but keeps edits.
- `git revert COMMIT` creates a new inverse commit and is usually safer for shared history.
- `git reset` moves a branch and may discard changes depending on mode; understand it before use.
- `git reflog` can locate recent local ref movements, but is not a backup strategy.

## Collaboration

A pull request (PR) describes intent, evidence, risk and rollback. Review for correctness, security, operability, cost and maintainability. Protect the default branch, require appropriate review/status checks, and limit privileged workflow permissions. Use signed commits or verified identities according to project policy.

Trunk-based development favors small frequent merges to a shared mainline with feature flags as needed. GitFlow uses longer-lived release/development branches and can suit some release models but adds merge coordination. Choose based on release and support needs, not convention alone.

## Safe recovery exercise

Create a local repository, commit a file, make an intentional bad change and commit it, then use `git revert` and inspect history. Separately create an uncommitted edit and practice `git restore --staged` without losing the working copy. Keep this exercise local.

## Practical tasks

1. Create a branch, make two focused commits, open a PR and describe test evidence and rollback.
2. Resolve a merge conflict by preserving both valid changes; run a diff review before commit.
3. Add a fake `.env` file, ensure it is ignored, and verify `git status` does not expose it. Do not use real credentials.
4. Use `git revert` to undo a shared-history change without rewriting the branch.

## Common mistakes

- `git add .` stages unrelated files; inspect `git diff --cached` before commit.
- A merge conflict marker left in source may still compile in unusual formats; search for `<<<<<<<` and inspect the full result.
- Force-push can discard collaborators' work; use only with explicit coordination and lease protection.
- A GitHub secret stored in repository content remains in history after deletion; revoke/rotate it, then follow incident procedures.

## References

Git Book: <https://git-scm.com/book/en/v2> · Git reference: <https://git-scm.com/docs> · GitHub pull requests: <https://docs.github.com/pull-requests> · GitHub Actions security: <https://docs.github.com/actions/security-for-github-actions/security-guides/security-hardening-for-github-actions>


## Scenario practice

Complete the five cases in [scenario practice](scenarios/README.md); compare your evidence and repair plan with the independent [solutions](scenarios/SOLUTIONS.md).


For Git object storage and branch/recovery workflows, read [Git internals and workflows](chapters/01-git-internals-and-workflows.md).

See [branching, merging and conflict recovery](chapters/02-branching-merging-and-conflict-recovery.md) for safe integration and undo operations.

Use [pull requests and repository security](chapters/03-pull-requests-and-repository-security.md) for hosted review controls.

For version tags, release workflow and hook limits, see [tags, releases and hooks](chapters/04-tags-releases-and-hooks.md).
