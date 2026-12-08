# Worked practice for the feature import

Use the [tasks](../practical-tasks/exceptions-and-packages.md) with Python 3.12.

1. An incomplete Python parser construct raises `SyntaxError`. Bool-valued JSON reaches the schema and raises `RecordError`. Opening a missing path raises `FileNotFoundError`, which is an `OSError`.
2. Use `{"id":"A","value":0}` and `{"id":"B","value":-1.25}` on distinct lines. Run `python -m feature_import source.jsonl out.jsonl` with scratch paths. Expect return code 0 and two output objects with the same identifiers and numeric values. Compare decoded values rather than arbitrary whitespace.
3. Seed the output with known bytes. Use a valid first row and `{"id":"B","value":true}` as row two. Watch exit 2, assert identical output bytes, and list the scratch directory before and after to detect leftover staging.
4. Wrap `publish(source, destination)` with `except RecordError as error`; inspect `error.row` (2) and `type(error.__cause__).__name__` (`JSONDecodeError`).
5. Default `json.loads` keeps the final repeated value. The `object_pairs_hook` can inspect the full key sequence before constructing a dictionary and causes a typed row-level rejection for a duplicate.
6. Write an invalid byte such as `0xff`. Strict UTF-8 decoding raises a `UnicodeDecodeError`, which the CLI maps to status 1. Compare the previous destination bytes and directory entries.
7. `python -c 'import feature_import'` exits 0 and produces no diagnostics or output. `python -m feature_import` without required operands exits 2 with usage on standard error.
8. Use a line longer than 4,096 decoded characters and, separately, 10,001 ordinary valid JSON objects. Each raises `RecordError`. The failing file never becomes the destination because writing occurs in a temporary file until successful validation.
9. Resolve a scratch alias such as `scratch/./source.jsonl` against the original. Existing hard links also compare as the same file through filesystem identity. Both cases raise `ValueError` and retain the source. Skip the hard-link fixture where unsupported.
10. Use `patch("feature_import.pipeline.os.replace", side_effect=OSError("simulated"))`, seed a destination and supply a fully valid source. Assert one replace call, an `OSError` to the library caller, unchanged destination and absence of temporary files.
11. Translate parser or schema failures into typed input errors near the row. Catch expected domain, decoding and OS failure at CLI mapping. Avoid swallowing an unexpected programmer error with a success status or converting it to a rejected feature record.
12. Define UTF-8 JSON Lines, exact object keys `id` and `value`, no duplicate keys, ASCII bounded IDs, finite bounded real values and the file and row limits. Test with an approved zero value, then a boolean. Document atomic successful name replacement within the local filesystem and separate requirements for durability and concurrent publishing.
