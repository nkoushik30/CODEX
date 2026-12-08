# Python exceptions, files, modules and packages

**Prerequisite:** [collections and copying](05-collections-slicing-and-copying.md). **Outcome:** read and validate a strict UTF-8 file, preserve existing output on bad input, keep exceptions meaningful, and package the importer so it works as both a library and a `python -m` command. No dataset or external package is needed. Use scratch paths and synthetic data in every exercise.

## Model failure separately from ordinary data

An exception transfers control to a handler or up the call stack. It isn't a numeric sentinel or another result field. Raise an exception for a failure the caller must decide how to report or recover from, and use a clear data contract for ordinary outcomes such as zero rows or an optional label. Python lets most application errors inherit from `Exception`. `BaseException` also includes termination and interruption signals such as `SystemExit` and `KeyboardInterrupt`; broad catches may trap intended shutdown. Catch only the errors you can interpret at that boundary. A badly formed row merits a precise `RecordError` with row and category. A missing destination directory is an I/O failure. Treating both as a missing feature would corrupt later ML data.

A `try` block specifies the work whose errors you intend to handle. `except` picks the first matching clause, so more specific classes belong before base classes. `else` runs when the `try` succeeds without an exception and without an early return/break/continue. It is useful for work whose failures should not go through the same handler. `finally` runs as the block leaves normally or with an exception, so it suits cleanup. An explicit return or new error in cleanup can obscure the original error. Avoid using `finally` to report success. For file ownership, prefer a context manager such as `with path.open(...) as source:`. Normal context-manager exit and stack unwinding both release resources. A generator that yields from inside a resource-owning context still needs a lifetime policy if the consumer stops early.

Use `raise RecordError(row, "invalid_json") from failure` to maintain explicit exception chaining and keep the stable outer classification. A developer can inspect `__cause__` to distinguish a parser error or parse-time limit. The CLI reports sanitized errors and statuses, not a raw stack trace or input line. Some memory and signal errors remain outside normal domain handling, by design. Raising a custom exception makes the library reusable with different caller policies, while process exits belong in the `__main__` boundary. Use a bare `raise` to re-raise the active exception when you have handled only side work and no change in error contract is needed.

| Event | Library behavior | CLI result |
|---|---|---|
| Valid dataset, including empty file | Return count after publishing | 0 and one `published=N` line. |
| Invalid JSON, repeated field, shape or numeric value | Raise typed `RecordError(row, code)` | 2 and stable stderr. |
| Malformed UTF-8 | Propagate `UnicodeDecodeError` | 1 and safe decoder failure message. |
| Read, write or replace failure | Propagate `OSError` subclass | 1 and safe I/O failure message. |
| Invalid CLI argument count or same input/output | Validate binding and path contract | 2 and stderr. |

## File mode, encoding and logical lines

Opening a path in text mode gives strings decoded according to an explicit encoding; binary mode provides bytes without line/newline conversion. Choose `encoding="utf-8"` and `errors="strict"` for this text dataset. Otherwise replacement can mask invalid input. `newline=None` allows universal input newlines, normalizing CRLF and CR to `\n`. The output uses LF. Leave a valid final input record intact at EOF even without a final newline. In text mode EOF is `""` from `readline`, and a blank logical line is `"\n"`. The policy here rejects blank lines rather than skip them, so a blank row cannot quietly alter dataset counts. File errors such as permission failure or partial corrupt input do not mean EOF.

Read to a bounded length. `readline(MAX_LINE + 2)` consumes enough decoded code points to distinguish a maximum-sized text row plus LF from an oversized prefix. Test `len(line.removesuffix("\n"))` against the cap. This bound counts decoded Python characters, not UTF-8 byte length. The input window and output row bounds limit the local exercise. A public service would also bound total bytes and duration and use authenticated paths or object handles. Text buffering may try to decode beyond one logical line in a call, so a decoding error need not contain a reliable row number. Avoid printing raw malformed encoded bytes. Row numbering is for successfully received logical text records and their validation failures.

The input JSON Lines object must have exactly `id` and `value`. `json.loads` alone can accept duplicate object names under its default handling and permits nonfinite numeric constants by default. The `object_pairs_hook` checks duplicates and raises a dedicated helper exception. Then validate known fields, ID grammar and a bounded `int` or `float` value. `True` is a bool subclass of int and must fail this exact type policy. The range check rejects infinities and NaN and avoids converting enormous integers to float too early. `allow_nan=False` on serialization adds a final guard but is not a replacement for input validation. Restrict accepted record shape so keys/labels cannot collide or be miscopied later.

## Publish only after validation succeeds

```mermaid
flowchart LR
    Source[UTF-8 JSON Lines source] --> Read[Read one bounded logical line]
    Read --> Validate[Parse and validate rows]
    Validate --> Stage[Owned temporary sibling file]
    Stage --> Close[Close and flush Python buffers]
    Close --> Publish[Replace destination on same filesystem]
    Validate -.-> Err[Close and remove staged file on failure]
    Close -.-> Err
```

The [pipeline](../feature_import/pipeline.py) streams valid rows to a temporary sibling. It doesn't load all samples. It stages in the destination directory so replacement stays on the same filesystem subject to local platform rules. Flush and close both handles before `os.replace`. On the supported local same-filesystem path, name replacement is atomic if successful, so ordinary readers opening the destination see either old or new contents rather than a half-written accepted data set. An already open reader may keep its old handle. This basic exercise does not fsync the file or parent directory and does not claim power-loss durability, version history or a locking protocol for multiple writers. The resulting file has its temporary-file metadata rather than a promise to preserve old permissions. Plan synchronization, no-replace checks when needed, versioned manifests and authorization for a deployed service.

Rejected rows, decode errors and simulated replacement errors are covered by tests that preserve prior contents and verify the staging file is removed under ordinary local permissions. Cleanup itself can fail or be interrupted; retention sweeps and telemetry are separate operational requirements. The same-file guard checks resolved paths and existing hard links for trusted directory use. It is not a defense against an attacker concurrently swapping directory entries. This is a file-based ML preprocessing illustration, not an arbitrary remote file service. Time is proportional to streamed data and validation. Retained memory is principally the bounded working line, parsed object and language I/O buffers. Staged disk space is proportional to output. Materializing a giant list of features is unnecessary for this pipeline.

## Module and package organization

A module is an importable unit with its own global namespace. Top-level statements in a module usually execute during its first load in a given interpreter and are cached in `sys.modules` for later standard imports. Importing the same source under different names or executing it as an entry point can create distinct module objects. Avoid running data loads or publishing output in ordinary import-time code. Avoid using names like `json.py` in the script path because they may shadow the intended Python standard-library module. This package has `feature_import/__init__.py`, which exports `RecordError` and `publish`, `.errors` for the domain exception, `.pipeline` for streaming validation, and `__main__.py` for the CLI. An explicit `__all__` describes the intended exported names for wildcard import; it is not a privacy or authorization boundary. Packages without `__init__.py` can be namespace packages, but this exercise uses a regular package.

Run from the Python fundamentals directory with `python -m feature_import input.jsonl result.jsonl`. This resolves the package by name and executes its `__main__` module. Directly invoking `python feature_import/__main__.py` may fail relative imports because the package execution context differs. `if __name__ == "__main__"` separates executable behavior from imported definitions. Keep relative imports clear within the package and stable qualified calls across packages. When dependencies grow, specify packaging metadata and environments rather than relying on working-directory coincidence. The automated test verifies silent import and execution through `-m` without an installation dependency because the module root is intentionally the working directory.

**Beginner:** write `{"id":"ROW","value":0}` to a scratch source file, run the module, and inspect return 0, stdout and numeric output. **Intermediate:** add a late `{"id":"ROW","value":true}`; assert the earlier destination remains as it was and inspect the typed exception in library use. **Advanced:** use a simulated `os.replace` error or bad UTF-8 and prove cleanup and failure categories. Run `python -m unittest discover -s tests -v` from the topic directory. Work through the [practice](../practical-tasks/exceptions-and-packages.md), [scenarios](../import-scenarios.md) and [assessment](../import-assessment.md).

## Sources

Verified on 2026-12-08 against Python 3.12.14 documentation source and executed fixtures. [Errors and exceptions](https://github.com/python/cpython/blob/v3.12.14/Doc/tutorial/errors.rst) · [The import system](https://github.com/python/cpython/blob/v3.12.14/Doc/reference/import.rst) · [Modules and packages](https://github.com/python/cpython/blob/v3.12.14/Doc/tutorial/modules.rst) · [Text I/O](https://github.com/python/cpython/blob/v3.12.14/Doc/library/io.rst) · [Temporary files](https://github.com/python/cpython/blob/v3.12.14/Doc/library/tempfile.rst) · [Operating system interfaces and replacement](https://github.com/python/cpython/blob/v3.12.14/Doc/library/os.rst)
