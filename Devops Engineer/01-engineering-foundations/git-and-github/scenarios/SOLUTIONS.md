# Scenario solutions

## 1. Secret committed in a feature branch

Revoke/rotate the credential immediately and notify the owner. Remove it from the current tree and follow organizational history-cleaning guidance; inspect CI logs and forks/caches. Deleting the line alone does not make the secret safe.

## 2. Shared branch needs rollback

Use a new revert commit, inspect its diff and test the resulting tree. Coordinate release timing and preserve later valid changes; avoid resetting or force-pushing shared history.

## 3. CI passes on branch but merge fails

Update the branch per repository policy, rerun checks against the merge result, inspect conflicts and required status checks. Consider merge queue/required up-to-date policy. A green branch check does not prove the combined tree is green.

## 4. Unexpected generated files staged

Inspect `git diff --cached`, unstage only unintended paths while preserving edits, refine `.gitignore`, and stage explicit files. Check that ignored secrets are not already tracked.

## 5. A force push appears necessary

First establish branch ownership and collaborators’ state. Prefer revert for published history. If history rewrite is explicitly agreed and permitted, coordinate, use lease protection, communicate the new base and recover any displaced work.
