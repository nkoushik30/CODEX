# Python engineering scenario solution notes

## 1. Notebook to package

Move pure transformation into a tested module, add a CLI parser and explicit entry point, declare dependencies, and run from a clean checkout. Use fixtures to verify Unicode, empty and malformed input. Preserve a notebook only as an exploratory interface; it should call the same package code.

## 2. Scheduled job mismatch

Compare executable path, `sys.version`, package target, working directory, environment variables, file permissions, locale and input mount. Capture non-secret diagnostics from the scheduled runtime. Fix the declared environment or path; do not install dependencies ad hoc from inside production execution.

## 3. Timeout and cost spike

Group logs by request ID and attempt number, then correlate provider response category and spend. Set finite timeouts, bounded exponential backoff with jitter and an overall deadline. Retry only transient and semantically safe operations. Add concurrency and budget limits and a regression test using a fake provider.

## 4. Prompt/token exposure

Revoke/rotate the token; identify log retention, access, exported artifacts and downstream copies. Remove raw prompt/token logging, redact exception context, use a secret manager/identity flow, restrict log access and add a test that asserts secret values never appear. Handle incident reporting per policy.

## 5. Multi-provider production

Define a provider-neutral typed interface with explicit capability differences. Use tenant authorization before data access, per-tenant budgets and concurrency caps, provider-specific adapters with bounded timeouts, schema validation and sanitized telemetry. Canary by a defined cohort, compare fixed evaluation and operational metrics, then promote or route back. Document where provider data handling differs; fail closed for authorization errors.
