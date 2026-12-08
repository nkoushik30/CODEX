# Safe Bash scripting for operations

**Priority:** P0 · **Prerequisites:** shell navigation, quoting and redirection. **Goal:** write scripts that validate inputs, handle failures, avoid unsafe expansion and make side effects reviewable.

## Shell execution model

Bash reads commands, performs expansions (parameter, command substitution, arithmetic, word splitting, pathname expansion), then executes commands. Quoting controls these stages. Double quotes preserve a variable as one argument while allowing expansion; single quotes preserve literal text. Unquoted variables can split on whitespace and expand glob characters. Prefer arrays for argument lists and `"${array[@]}"` to preserve argument boundaries.

```bash
#!/usr/bin/env bash
set -Eeuo pipefail

usage() {
  printf 'Usage: %s DIRECTORY\n' "$0" >&2
  exit 2
}
[[ $# -eq 1 ]] || usage
root=$1
[[ -d "$root" ]] || { printf 'Not a directory: %s\n' "$root" >&2; exit 1; }
find "$root" -maxdepth 1 -type f -print0
```

`set -e` has exceptions in conditionals, pipelines and compound commands; it is not a complete error model. `-u` treats unset variables as errors; `pipefail` returns failure if a pipeline component fails. Handle expected errors explicitly. `-E` helps propagate ERR traps in some contexts; trap behavior should be tested. Use ShellCheck to catch common issues.

## Arguments, exit status and functions

Check argument count and values before side effects. Use `getopts` for simple options; document defaults. Return status 0 for success, nonzero for failure and reserve 2 for usage errors if useful. Capture `$?` immediately only when needed; prefer `if command; then ... else ... fi` for expected failure. Functions should communicate through return status/output, not hidden global state where possible.

## Temporary files and cleanup

Create temporary paths with `mktemp`, not predictable names. Use `trap` for cleanup on EXIT and, when appropriate, termination signals. Cleanup should remove only paths created by the script. Avoid broad `rm -rf "$variable"` unless the variable is validated/canonicalized, nonempty and constrained beneath an approved root. Provide dry-run and explicit scope for destructive operations.

## Idempotency and external commands

For automation, prefer reconcile-to-state behavior over repeated append/create actions. Check current state, make a bounded change, verify the result, and return a meaningful status. Use `command -v` for optional tools. Pass subprocess arguments separately; avoid `eval` and interpolating untrusted strings into shell commands. Use absolute paths for cron/CI and set working directory explicitly.

## Practical tasks

1. Extend the example inventory script to accept `--output` and a directory while safely handling spaces and errors.
2. Write a cleanup script with dry-run, canonical-root validation, trap cleanup and tests against a temporary fixture.
3. Build an idempotent local user/group or config-state script in a disposable VM; show repeated execution has no extra change.

## Troubleshooting

- Script works interactively but fails in cron: compare PATH, cwd, shell, locale, permissions and environment.
- Unexpected multiple arguments: inspect quoting and word splitting.
- Pipeline hides error: enable/check `pipefail` and capture stderr/status.
- Trap deletes wrong file: track only exact `mktemp` path and quote expansions.
- `set -e` exits unexpectedly: inspect shell context rules and handle expected failures explicitly.

## References and research status

[GNU Bash Reference Manual](https://www.gnu.org/software/bash/manual/), [ShellCheck](https://www.shellcheck.net/wiki/), and [Google Shell Style Guide](https://google.github.io/styleguide/shellguide.html). Sources could not be fetched due to HTTP tunnel 403; behavior should be checked against the installed Bash version.
