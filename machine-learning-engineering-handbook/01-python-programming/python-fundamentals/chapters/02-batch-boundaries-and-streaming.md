# A streaming Python boundary for ML data

## Goal and setting

A feature job receives a local synthetic file of sensor latency measurements. A rejected feature batch should never appear to be a successful summary. The [batch profiler](../examples/profile_batch.py) teaches primitive integer and boolean distinctions, local paths, validation, exceptions, one pass accumulation and testing. It performs no feature fitting or model evaluation. Later lessons will address data splits and fitted transform state.

```mermaid
flowchart LR
    J[UTF-8 JSON Lines fixture] --> R[Bounded binary read per line]
    R --> V[Decode and validate exactly one integer measurement]
    V --> P[Accumulate count, sum, min and max]
    P --> O[Emit one JSON summary after success]
    V --> E[Typed error and nonzero CLI status]
```

## Input contract and examples

Each nonblank line is at most 16,384 bytes including its optional newline. JSON objects must contain exactly one `latency_ms` key with an actual integer from zero to 1,000,000. Duplicate keys fail instead of silently selecting one value. A UTF-8 error, JSON parse error, invalid record or unreadable file returns status 1 to the shell. Errors include the line number when relevant and avoid dumping record content. The summary for a valid empty batch has `count=0` and all statistics represented as JSON `null`. An unreadable batch fails. This distinction lets a scheduler tell “no inputs” from a broken input path.

From the topic directory:

```sh
python -m examples.binding_demo
python -m examples.bytecode_demo
python -m examples.profile_batch datasets/latency.jsonl
python -m unittest discover -s tests -v
```

The final CLI printed the following for the included fixture on CPython 3.12.14:

```json
{"count": 4, "maximum_ms": 32, "mean_ms": 25.0, "minimum_ms": 12}
```

Beginner practice is the binding demo, where each name and mutation can be inspected. The bytecode demo combines compilation, function objects and default arguments. The batch profiler combines validation with streaming and a contract that tests can observe. Each level has an executable entry point and dependency free fixture.

## Worked calculation and complexity

For measurements 12, 25, 31 and 32, the running counts are 1, 2, 3, 4 and the corresponding sums are 12, 37, 68 and 100. The minimum remains 12 after the first element and the maximum increases to 32. The arithmetic mean is `100 / 4 = 25.0 ms`. The integer total is exact for the Python integers accepted by this program. Division yields a float, so the average can be rounded for inputs where the exact rational result lacks a binary representation. It is undefined at count zero. Returning `None` records absence without confusing it with a valid latency of zero.

```text
set count and total to 0, min and max to absent
for each validated latency:
    increment count
    add latency to total
    update min and max
if count is positive, divide total by count for the mean
emit statistics only after consuming the entire input
```

Storage is one bounded record plus a fixed number of accumulator objects. Python integers can grow as count and total grow, so their bit allocation grows logarithmically with row count under the fixed input range. Parsing time generally scales with input bytes and result accumulation with rows, subject to integer size and parser details. This design deliberately does not sort or load all measurements. A batch implementation using `statistics.mean` on an already loaded sequence is convenient for small exploration. A median or exact arbitrary quantile cannot generally be obtained with this fixed group of accumulators. Choose a selection or sketch algorithm with a documented memory and accuracy contract for that task.

To combine profiles from two batches, combine counts and exact totals, then divide once. Averaging two unweighted batch means gives the wrong global result when counts differ. For example `[2,4]` has mean 3 and `[8]` has mean 8. The combined mean is `14/3 ≈ 4.67`, while averaging those batch means gives 5.5. This example does not serialize the exact total, so a production mergeable schema would include it. Use schema versioning when new consumers need additional fields.

## Implementation details and failure isolation

- `Path.open("rb")` creates a byte stream and supports size limited `readline`. The `with` block closes it on normal iteration completion or unwinding. Consume the generator inside the owning scope. A caller that abandons a generator early should arrange explicit closure if it owns a file backed iterator.
- `json.loads` parses a value. The `object_pairs_hook` sees the ordered key-value pairs before a dict silently drops repeated keys. The explicit `type(latency) is int` matters because `bool` is an `int` subclass in Python and accepting `True` as `1 ms` hides upstream schema errors.
- `Profile` is a frozen dataclass. Results contain only scalar values and are easy to compare in a unit test. `profile_values` expects already validated integers. The file boundary enforces that precondition.
- `argparse` owns command syntax and returns usage status 2 for invalid arguments. Data status 1 is kept distinct. `print(json.dumps(...))` occurs only after the iterator finishes successfully, so a late failure cannot leave a misleading partial success on stdout.

This code is appropriate for a trusted local directory with reasonably sized overall files. The per line cap bounds retained record size, but it does not limit total input length or execution time. An ingestion service needs a whole request budget, source authorization, an observed failure policy and separately enforced limits. For output artifacts, write to a temporary file then rename after validation, or use an upstream storage transaction where supported. Keep raw measurements and field values out of logs unless the use case and access model explicitly justify them.

## Engineer's troubleshooting workflow

Start with a minimal fixture that reproduces the first failure. Test missing file, wrong encoding, duplicate fields, a valid zero, a rejected boolean and an invalid final row. Distinguish contract changes from parser issues to avoid quietly accepting bad features. Compare a batch profile to a known baseline using the same schema, units and selection policy. A shift could reflect a real distribution change or a change in measurement. A mean can hide a tail shift, and validation success alone does not certify model quality.
