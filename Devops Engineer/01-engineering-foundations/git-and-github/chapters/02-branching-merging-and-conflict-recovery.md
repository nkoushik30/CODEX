# Branching, merging and conflict recovery

**Priority:** P0 · **Prerequisites:** Git object model and staging. **Goal:** integrate parallel changes while preserving intent and shared history.

## Branches and integration

A branch name is a reference to a commit, not a separate copy of all files. Creating a branch is cheap; switching updates the working tree/index to the selected commit subject to local changes. Keep branches focused and short-lived to reduce integration drift. Before switching, inspect uncommitted work and avoid losing track of untracked files.

A merge finds a common ancestor and combines changes. If both histories changed independently, Git may create a merge commit with two parents. A fast-forward simply moves the branch pointer when no divergence exists. A rebase replays commits onto a new base, producing new commit IDs; it can create a linear history but rewrites history and may alter context. Do not rewrite shared commits without coordination.

## Resolve conflicts by intent

Conflict markers show regions Git cannot merge automatically. They are not a complete description of semantic conflict: code can merge cleanly and still violate an API contract. For each conflict, understand both changes, inspect surrounding code and tests, choose or combine behavior, then remove markers. Search the full tree for `<<<<<<<`, `=======`, `>>>>>>>`, run checks and inspect the final diff.

```bash
git status
git diff --merge
git add path/to/resolved-file
git diff --cached
git commit
```

The exact `git diff --merge` support/options depend on Git version; `git status` and ordinary diff review are broadly useful. Staging a resolved file marks its conflict resolved; it does not verify correctness.

## Recovery choices

Use `git restore --staged FILE` to unstage and preserve edits. Use `git restore FILE` to discard unstaged edits only after confirming they are unwanted. `git revert COMMIT` creates a new inverse commit and is safer on shared branches. `git reset` moves the current branch and may alter index/worktree depending on mode; do not run it without understanding what will be lost. `git reflog` can recover local reference positions; it is not a remote backup. `git stash` is temporary local storage and can conflict when reapplied.

If a push is rejected, fetch and inspect remote changes before integrating. A force push can remove visible branch history; if rewriting a private branch is explicitly agreed, prefer lease protection and communicate the new tip. Repository protection rules may prevent rewriting.

## Pull request review

A pull request should explain problem, change, test evidence, risk, rollout and rollback. Reviewers inspect correctness, security, data migration, observability, cost and maintainability. Required CI should test the integrated tree, not only an isolated feature branch. Protect secrets and use least-privilege workflow permissions. Branch protection does not guarantee safe code, so review the resulting diff and deployment behavior.

## Practical tasks

1. Make a conflict on two local branches; combine valid changes and verify behavior with a test.
2. Revert a bad commit in shared-style history and confirm later valid commits remain.
3. Simulate a non-fast-forward push in a local bare remote; fetch, inspect and integrate safely.
4. Use reflog in a disposable repository to recover a moved branch pointer onto a new recovery branch.

## Troubleshooting

- **Conflict markers remain:** search the entire repository and inspect generated files too.
- **Rebase changes already-shared commits:** stop and coordinate; restore original remote tip if needed, don't force-push reflexively.
- **Uncommitted work blocks checkout:** inspect/stash/commit intentionally; do not discard unknown edits.
- **Push rejected:** fetch and inspect divergent commits; integrate according to team policy.
- **Revert conflicts:** understand later dependent changes and manually construct a safe inverse, then test.

## References

[Git merge](https://git-scm.com/docs/git-merge), [rebase](https://git-scm.com/docs/git-rebase), [restore](https://git-scm.com/docs/git-restore), [revert](https://git-scm.com/docs/git-revert), [reflog](https://git-scm.com/docs/git-reflog), and [GitHub PR reviews](https://docs.github.com/pull-requests/collaborating-with-pull-requests). External pages were blocked with HTTP tunnel 403; verify current Git options locally.
