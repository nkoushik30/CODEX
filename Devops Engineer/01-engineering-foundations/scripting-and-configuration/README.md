# Scripting and configuration

**Priority:** P0 · **Prerequisites:** basic programming · **Target:** automate repeatable tasks with clear input, output and failure behavior.

## Shell automation

Bash is useful for composing existing command-line tools. Scripts should state their interpreter, quote expansions, validate arguments, use predictable working directories, and return meaningful exit codes. `set -euo pipefail` can catch common failures but has context-sensitive behavior; do not treat it as a substitute for explicit error handling.

```bash
#!/usr/bin/env bash
set -euo pipefail
usage() { echo "Usage: $0 DIRECTORY" >&2; exit 2; }
[[ $# == 1 ]] || usage
dir=$1
[[ -d "$dir" ]] || { echo "Not a directory: $dir" >&2; exit 1; }
find "$dir" -maxdepth 1 -type f -print
```

Avoid `eval`, unquoted globs, parsing `ls`, and commands that interpolate untrusted input. Use temporary files safely and clean them with traps. Check ShellCheck guidance before sharing larger scripts.

## Python for operations

Use a virtual environment and explicit dependencies. Prefer `pathlib`, `subprocess.run([...], check=True, text=True, capture_output=True)`, structured logging and typed/validated inputs. Avoid `shell=True` with untrusted strings. Handle expected errors close to the operation and let unexpected errors remain visible.

```python
from pathlib import Path
import argparse

parser = argparse.ArgumentParser(description="Count regular files")
parser.add_argument("directory", type=Path)
args = parser.parse_args()
if not args.directory.is_dir():
    parser.error(f"not a directory: {args.directory}")
print(sum(1 for path in args.directory.iterdir() if path.is_file()))
```

For APIs, set timeouts, authenticate with short-lived credentials where supported, retry only transient/idempotent operations with bounded backoff, redact tokens, and respect rate limits. Boto3 should use the standard credential chain; do not embed access keys in source.

## Configuration formats

YAML is indentation-sensitive and supports richer structures; JSON is strict and widely interoperable; TOML and INI are common for application settings. Data format does not define a secret store. Keep credentials in an appropriate secrets system and provide references or environment variable names instead. Validate schemas and quote values whose type could be ambiguous.

## Idempotency and safety

An operation is idempotent when repeating it produces the same intended state. Prefer “ensure desired state” over blind append/create actions. Before automation changes systems, support dry-run or plan output, narrow scope, log decisions without secrets, and fail safely on ambiguous input.

## Practical tasks

1. Write a Bash inventory script that validates a directory, handles spaces, and returns a documented status code.
2. Write a Python script that reads JSON, validates required fields, and writes output atomically to a temporary file before replacement.
3. Call a public test API using Python with timeout and status handling; redact authorization data and test network failure behavior.
4. Convert a simple YAML service configuration to JSON and verify values and data types remain equivalent.

## Troubleshooting

- “Works manually, fails in cron/CI”: inspect environment, `PATH`, working directory, permissions, locale and inherited credentials.
- YAML parse error: inspect whitespace, tabs, quoting and scalar types; use a parser, not visual guessing.
- Python module missing: confirm interpreter and active virtual environment.
- Repeated API creates: make the operation idempotent or check current state before create; use provider-supported idempotency tokens.

## References

Bash manual: <https://www.gnu.org/software/bash/manual/> · Python tutorial: <https://docs.python.org/3/tutorial/> · Python subprocess: <https://docs.python.org/3/library/subprocess.html> · Boto3 guide: <https://boto3.amazonaws.com/v1/documentation/api/latest/guide/quickstart.html> · YAML 1.2.2: <https://yaml.org/spec/1.2.2/>


## Scenario practice

Complete the five cases in [scenario practice](scenarios/README.md); compare your evidence and repair plan with the independent [solutions](scenarios/SOLUTIONS.md).

See [safe Bash scripting](chapters/01-bash-safe-scripting.md) and the [inventory example](examples/safe_inventory.sh).

For Python operations automation and safe subprocess/API patterns, read [Python automation](chapters/02-python-automation.md).

See [YAML, JSON and configuration engineering](chapters/03-yaml-json-and-configuration.md) for parsing and secret-handling guidance.
