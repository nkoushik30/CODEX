# Scenario solutions

## 1. Cleanup script deletes the wrong path

Stop execution, preserve logs and inspect variable expansion and current directory. Require a nonempty canonical path within an approved root, quote it, add dry-run output and explicit confirmation for destructive work; test with disposable fixtures.

## 2. Job behaves differently in CI

Compare shell/interpreter versions, PATH, working directory, locale, permissions, line endings, environment and installed tools. Print nonsecret diagnostic context; do not dump the full environment because tokens may be present.

## 3. API request creates duplicates after retry

Determine whether the operation is idempotent and whether the API accepts an idempotency key. Use bounded exponential backoff for transient failures, reconcile state before create, and distinguish timeout-after-commit from rejection.

## 4. YAML value parsed as wrong type

Inspect parser/schema and quote ambiguous scalars. Validate with the actual application schema/version; YAML syntax validity does not guarantee semantic correctness.

## 5. Script exposes an access token in logs

Revoke/rotate the token, limit log access, remove the print, and check retention/artifact exposure. Use a secret store and explicit redaction; avoid logging full command arguments that may contain credentials.
