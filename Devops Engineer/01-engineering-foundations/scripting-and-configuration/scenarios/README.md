# Practical scenarios

Each case requires a written hypothesis, evidence collection, smallest safe change, independent verification, and cleanup or rollback. Solutions are separate so the exercise can be attempted first.

## 1. Cleanup script deletes the wrong path

A maintenance script constructed an empty or unexpected target path.

**Learner deliverable:** a diagnostic sequence, expected observations, safe fix, verification evidence, and rollback.

## 2. Job behaves differently in CI

A script succeeds locally but fails in a runner.

**Learner deliverable:** a diagnostic sequence, expected observations, safe fix, verification evidence, and rollback.

## 3. API request creates duplicates after retry

A timed-out request is retried and duplicate resources appear.

**Learner deliverable:** a diagnostic sequence, expected observations, safe fix, verification evidence, and rollback.

## 4. YAML value parsed as wrong type

A deployment setting intended as a string is interpreted as boolean/number.

**Learner deliverable:** a diagnostic sequence, expected observations, safe fix, verification evidence, and rollback.

## 5. Script exposes an access token in logs

A debug statement prints request headers into CI output.

**Learner deliverable:** a diagnostic sequence, expected observations, safe fix, verification evidence, and rollback.
