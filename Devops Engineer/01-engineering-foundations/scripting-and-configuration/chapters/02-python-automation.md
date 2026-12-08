# Python automation for DevOps

**Priority:** P0 · **Prerequisites:** Python packaging, filesystem and HTTP basics. **Goal:** automate operational tasks with bounded inputs, clear errors, safe subprocesses and idempotent behavior.

## When to use Python

Python is useful when a task needs structured data, complex branching, API clients, reusable modules or testable business rules. Shell is often clearer for short command composition. Choose the smallest maintainable tool and avoid a second orchestration layer without a reason.

Use `pathlib` for paths, `argparse` for CLI arguments, `logging` for structured event output and exceptions for error propagation. Validate inputs and distinguish user/config errors from transient external failures. Return documented exit codes. Make default behavior safe; provide a plan/dry-run mode before destructive actions.

## Subprocess safety

Pass commands as argument arrays with `subprocess.run([...], check=True, timeout=..., text=True, capture_output=True)`. Avoid `shell=True` when input may be untrusted; shell metacharacters can execute unintended commands. If a shell is required, construct a fixed command and pass untrusted data safely, but argument arrays are preferred. Redact credentials from arguments/output. Check the executable path and expected return code.

## API automation

Set connect/read/overall timeouts, use TLS verification, authenticate via a secret manager/workload identity, and retry only bounded transient/idempotent operations. Respect rate limits and `Retry-After` where applicable. Parse response schemas and treat remote data as untrusted. Log request ID/status/duration, not secret headers or full bodies. Use pagination and rate budgets for collection jobs.

## AWS automation with Boto3

Use Boto3's credential provider chain (environment, shared config, role/identity mechanisms as configured) rather than hardcoding keys. Prefer short-lived role credentials and least-privilege actions. Confirm account and Region before mutating resources. Make scripts dry-run or plan-first where supported, apply ownership/expiry tags, and provide cleanup and deletion verification. AWS API behavior, IAM permissions and pricing must be checked against current service documentation before running. This chapter does not authorize provisioning resources.

## Idempotency and observability

An idempotent script converges repeated runs to the same intended state. Read current state before creating/updating, compare desired values, and report what would change. Use stable IDs or idempotency tokens for APIs where supported. Bound retries and prevent concurrent duplicate runs with a lock or service scheduler. Emit structured logs with operation, target identifier, result and duration; avoid secrets and unnecessary personal data.

## Practical tasks

1. Write a local inventory CLI that validates paths and emits JSON without exposing environment variables.
2. Wrap an external command with argument arrays, timeout and controlled stderr; test missing command and timeout behavior.
3. Write a dry-run AWS inventory script using Boto3's standard credentials, printing caller/account/Region before read-only listing. Do not create or delete resources.
4. Make a file synchronization script idempotent and verify two consecutive runs produce no extra changes.

## Troubleshooting

- **Wrong interpreter/dependency:** print interpreter and module path; compare venv/CI environment.
- **Subprocess injection:** inspect `shell=True`, string concatenation and untrusted inputs; switch to argument arrays.
- **API duplicate creation:** timeout-after-commit, retry semantics and idempotency key handling.
- **AWS AccessDenied:** verify caller identity, account, Region, action/resource, conditions and SCP/boundary; do not attach admin policy as a shortcut.
- **Works locally only:** inspect PATH, cwd, proxy/DNS, credentials source and scheduled environment without dumping secrets.

## References and research status

[Python argparse](https://docs.python.org/3/library/argparse.html), [subprocess](https://docs.python.org/3/library/subprocess.html), [logging](https://docs.python.org/3/library/logging.html), [Boto3 credentials](https://boto3.amazonaws.com/v1/documentation/api/latest/guide/credentials.html). Pages could not be fetched due HTTP tunnel 403; current APIs/permissions were not verified.
