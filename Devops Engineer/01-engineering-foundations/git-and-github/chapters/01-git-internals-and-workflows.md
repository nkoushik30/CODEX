# Git internals and production workflows

**Priority:** P0 · **Prerequisites:** terminal and file concepts. **Goal:** understand how Git records changes and select safe collaboration/recovery operations.

## Objects and references

Git stores content as objects: blobs hold file contents, trees map names/modes to blobs or subtrees, commits reference a tree, parent commit(s), author/committer metadata and message. Objects are addressed by content hash. A branch is a movable reference to a commit; `HEAD` usually identifies the current branch/commit. The index (staging area) records the snapshot for the next commit. Git is distributed: local commits exist independently of a remote until pushed.

This model explains why a commit is a snapshot, why modifying a file after `git add` changes only the working tree, and why a merge commit can have two parents. Tags name specific history points; annotated tags store metadata and are useful for releases.

## Daily review workflow

```bash
git status --short
git diff
git diff --cached
git add path/to/file
git diff --cached
git commit -m "Explain the change"
git log --oneline --decorate --graph -10
```

`status` separates staged/unstaged/untracked changes. `diff` shows unstaged content; `diff --cached` shows what the next commit contains. Stage explicit paths for focused commits and inspect staged content before committing. `.gitignore` affects untracked files but does not automatically untrack a file already committed.

## Branching, merge and rebase

Branches support parallel work. Merge combines histories and may create a merge commit; it preserves branch topology. Rebase replays commits on a new base, producing new commit IDs. Rebase is useful for cleaning private/local history, but rewriting commits already shared with collaborators can disrupt them. Use team policy and coordinate before force-pushing.

Conflict markers indicate regions Git could not reconcile. Resolve based on intended semantics, not by blindly choosing “ours” or “theirs.” Search for remaining markers, inspect the entire final file and run relevant checks. A clean merge exit does not prove behavior is correct.

## Recovery operations

- `git restore FILE` discards unstaged edits in that path; inspect diff first.
- `git restore --staged FILE` unstages while preserving working-tree edits.
- `git revert COMMIT` creates a new inverse commit; preferred for shared history.
- `git reset` moves the current branch/reference; modes differ in index/worktree effects and can discard data.
- `git reflog` records recent local ref movements and can help recover a prior pointer; it is local and expires.
- `git stash` saves working changes temporarily; inspect what is included and apply carefully.

A remote branch is not automatically updated by local history changes. `git fetch` updates remote-tracking refs; `git pull` fetches and integrates according to configuration. Review incoming changes before integration on sensitive branches.

## Production collaboration and GitHub

Use small changes, descriptive commit/PR context, reviewer ownership and required CI checks. Protect the default branch and limit who can bypass protections. Use signed/verified identities and least-privilege workflow tokens according to policy. Never store secrets in Git: deleting a secret in a new commit leaves it in prior history. Revoke/rotate exposed credentials first, then follow repository incident/history remediation.

Trunk-based development favors small frequent merges; GitFlow adds long-lived branches and release coordination. Neither is universally best. Match workflow to release cadence, support branches and team risk. Branch protection, review and CI reduce risk but do not replace design review or incident rollback plans.

## Practical tasks

1. Create a local repo and compare working-tree, staged and committed snapshots.
2. Create a merge conflict on two branches; resolve by intent, inspect markers/diff and run a check.
3. Revert a deliberately bad shared-style commit without rewriting history.
4. Add a dummy secret fixture, ensure it is ignored before staging, and explain why ignore does not remove an already tracked secret.

## Troubleshooting

- **Unexpected staged files:** inspect `git diff --cached`; unstage explicit paths and refine ignore rules.
- **Conflict remains after merge:** search markers and inspect both branches' intended behavior.
- **Push rejected as non-fast-forward:** fetch and inspect remote commits; integrate safely rather than force-pushing blindly.
- **Credential committed:** revoke/rotate, inspect logs/artifacts/forks and follow incident response.
- **Cannot find lost commit:** inspect `git reflog`; restore to a new branch and verify before changing shared refs.

## References

[Git Book](https://git-scm.com/book/en/v2), [Git reference](https://git-scm.com/docs), [GitHub pull requests](https://docs.github.com/pull-requests), [GitHub Actions security](https://docs.github.com/actions/security-for-github-actions/security-guides/security-hardening-for-github-actions). Sources could not be fetched because of HTTP tunnel 403; exact commands should be checked against installed Git version.
