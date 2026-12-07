# Practical scenarios

Each case requires a written hypothesis, evidence collection, smallest safe change, independent verification, and cleanup or rollback. Solutions are separate so the exercise can be attempted first.

## 1. Secret committed in a feature branch

A developer notices a credential in a commit that has not yet merged.

**Learner deliverable:** a diagnostic sequence, expected observations, safe fix, verification evidence, and rollback.

## 2. Shared branch needs rollback

A faulty change is already merged and other work depends on subsequent commits.

**Learner deliverable:** a diagnostic sequence, expected observations, safe fix, verification evidence, and rollback.

## 3. CI passes on branch but merge fails

A PR passes checks but the default branch moved and the integrated change breaks.

**Learner deliverable:** a diagnostic sequence, expected observations, safe fix, verification evidence, and rollback.

## 4. Unexpected generated files staged

A broad `git add` stages build output and local settings.

**Learner deliverable:** a diagnostic sequence, expected observations, safe fix, verification evidence, and rollback.

## 5. A force push appears necessary

A teammate asks to overwrite a shared branch to remove a bad commit.

**Learner deliverable:** a diagnostic sequence, expected observations, safe fix, verification evidence, and rollback.
