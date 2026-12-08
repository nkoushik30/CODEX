# Python foundations engineering scenarios

Use local synthetic fixtures and a temporary directory. Each submission includes runnable evidence, assertions and a brief decision record. The [separate solutions](../solutions/scenarios.md) show reference approaches.

## MLS-01 · one transform for training and serving

Atlas Sensors runs a training notebook and a service worker that both convert integer `latency_ms` to seconds. They diverge after the service silently accepts floats and negative values. Build one importable function with a shared unit contract. Check `25 → 0.025`, zero, boolean, negative and an out of range input. Demonstrate identical output when imported from two different callers. Require deterministic behavior, no I/O on import and no dependency on ambient notebook state. Deliver the source and test. A stable baseline matters more than speed for this conversion. Remove scratch scripts after verification.

## MLS-02 · replace a list with a one pass aggregate

Keel Logistics stores a complete stream of decoded records before reporting means by lane. The worker needlessly retains raw observations and cannot consume a single use iterator twice. Implement a dictionary of exact sum and count per lane. Use `[('a',2),('b',10),('a',4)]`, empty input and a generator with one traversal. Verify lane `a` mean 3.0 and lane `b` mean 10.0. Discuss memory when every record has a unique lane and require an allowlist for the exercise. Capture intermediate counts and prove that a new lane is rejected. Clean up scratch data and test output.

## MLS-03 · repair an order dependent feature notebook

Cobalt Analytics reuses a global `features` list in a notebook that was built interactively. An out of order run can omit fields, and rerunning a cell appends duplicate features. Extract a pure function taking explicit input feature names and producing a new configuration. Give the function a deterministic order and remove duplicates without changing the supplied list. Test a fresh kernel, a replayed cell and two separate inputs. Preserve first appearance order, use only the standard library and explain what changed without exposing real dataset content. Reset the scratch kernel and delete generated files at the end.

## MLS-04 · reject a malformed batch without publishing output

River Metrics schedules a daily load. Corrupt fixtures can include malformed UTF-8, a repeated key or a boolean substituted for integer latency. A subscriber treats any stdout JSON as acceptance. Use the supplied profiler to write a subprocess regression test exercising one valid and two invalid batches, including a valid first row followed by an invalid row. Assert exit status and strict empty stdout on failure. Include only synthetic values and check the error identifies the line without echoing data. A failed run must not leave a report artifact in the test directory. Delete temporary fixtures automatically.

## MLS-05 · reconcile offline and replayed batch mean

Juniper Commerce compares a training dataset health check on a full extract with a replay service that emits summaries from unequal partitions. Create a merge protocol carrying exact counts and totals plus schema version and units. Reject version or unit mismatches. Merge `[2,4]` with `[8,10,11]`, and include an empty partition. Verify the whole mean and a three partition replay in a different order. Document how duplicate partitions are avoided at the orchestration level. This exercise is CPU only and uses small deterministic fixtures. Include a repair strategy for legacy summaries that omitted totals.
