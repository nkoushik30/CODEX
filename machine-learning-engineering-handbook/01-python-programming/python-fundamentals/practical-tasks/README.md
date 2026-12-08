# Hands-on runtime and data contract exercises

Run the examples from the `python-fundamentals` directory with CPython 3.12. Save experimental files in a fresh `.work` directory. Remove fixtures and generated output when finished. [Independent solutions](../solutions/practical-tasks.md) are separate.

## Interpreter startup and module execution

### PY-01 Guided · compare import with a program run

Run `python -c 'import examples.binding_demo; print("import complete")'` and `python -m examples.binding_demo`. Check that importing emits only `import complete`, while running emits three lines. Make a scratch copy of the module and print `__name__` inside its entry block. Predict why importing and running choose different paths. Acceptance requires both transcripts and a brief explanation of where the runtime name comes from. Do not change the original example.

### PY-02 Independent · create an import safe entry

A teammate's module starts a batch job on import. Write a scratch module that exposes `scale(value, factor=2)` and implements a CLI with one integer input. `import scratch_scale` should emit no stdout. `python -m scratch_scale 4` should print `8`. Missing, extra or nonnumeric arguments must fail. Include at least one check importing from a process other than the CLI and record `sys.executable`. The calculation uses constant time for bounded inputs.

## Compiler, code objects and frames

### PY-03 Guided · inspect and compare an executed definition

Run [the bytecode demo](../examples/bytecode_demo.py) and identify the default, `co_argcount`, two local loads and the return. Call `make_scale()` once in a REPL and run `scale(4, factor=3)`. Then use `dis.dis(scale, adaptive=True)` before and after many calls in the same process. Record semantic output and explain any opcode differences you actually saw. A stable result of `12` is required for the chosen call. A particular specialization name is optional.

### PY-04 Independent · understand creation of function defaults

Write a function builder `make_scale(default)` that returns a function with an explicit argument `factor` whose default comes from the builder argument. Build two functions with default factors 2 and 3. Print results with both defaults and one override, and record whether the two functions share `__code__` and whether their `__defaults__` differ under CPython 3.12. Use ordinary function definitions. Report what values code metadata alone cannot determine. Accept default outputs `8` and `12`, and override output `20` for input `4`.

## Names, scope and rebinding

### PY-05 Guided · reproduce and repair a missing local

Write `count = 3` at module scope and a function with the body `count += 1; return count`. Observe `UnboundLocalError` when called. Add an explicit parameter and run with `3`. The function should return `4` while the module value remains `3`. Use `dis.dis` to compare name loads with a function that reads a global without assigning it. Explain why the exception was a local binding error.

### PY-06 Independent · create separate job counters

A test runs jobs A and B in one process. Implement `make_counter(start=0)` returning a function that increments private state and returns its new value. Verify A called twice yields `1,2`, while B created with `10` yields `11` on its first call. Protect the separately resettable behavior and keep the module free of mutable global counters. Provide a test. This single thread fixture does not require concurrent updates.

## Mutability and shared defaults

### PY-07 Guided · reproduce a nested alias

Use `base = {"features": ["latency_ms"]}` and `copy = dict(base)`. Append `"bytes"` to `copy["features"]`. Observe that the base list changes, then reconstruct each run's input with a new feature list and reproduce the append without changing the base. Verify via equality and identity checks. Explain why copying the outer dict did not copy its child.

### PY-08 Independent · fix a feature configuration leak

A function `add_feature(name, features=[])` appends a name and returns the collection. Replace it with a function that creates fresh defaults and does not mutate a provided collection. Verify repeated calls omit prior default values, and a supplied input `["latency_ms"]` stays unchanged after adding `"bytes"`. State whether the copy handles nested mutable elements and what your accepted input contract is. Expect linear work in the number of provided names.

## Files, exceptions and validation

### PY-09 Guided · show a late bad record fails visibly

Copy [the synthetic fixture](../datasets/latency.jsonl) to `.work/input.jsonl` and append `{"latency_ms":false}`. Run `python -m examples.profile_batch .work/input.jsonl > .work/out.json 2> .work/error.log` and record the status. Expect status 1, empty stdout and a diagnostic naming line 5. Replace the last record with `{"latency_ms":0}`. Expect count 5, mean 20 and minimum 0. Compare the two outputs and explain why `isinstance(False, int)` is unsuitable for this contract.

### PY-10 Independent · verify parse errors at a boundary

A producer changed encoding and sometimes sends duplicate keys. Add independent unit tests for invalid UTF-8, a duplicate field and a valid line at the byte limit. Use a temporary directory. The valid line can be a minimal object plus spaces, padded so the newline fits within the limit. Verify one more byte is rejected with a size message. Avoid seeing actual fields in the failure text. Explain why the limit applies to bytes rather than Unicode characters.

## One pass accumulation and reproducibility

### PY-11 Guided · reconcile an uneven batch split

Split `[12,25,31,32]` into `[12]` and `[25,31,32]`. Calculate the two local means and show that averaging those means does not produce 25. Recompute using `total/count`, then call `profile_values` against an iterator and verify its output matches `statistics.mean` on the list. Include the empty input case, whose profile mean is `None`. Do not call `statistics.mean` on empty input without handling its exception strategy.

### PY-12 Independent · merge two partial summaries

Build a summary of `(count, total)` from an iterable of validated integers and a merge operation. Demonstrate a whole batch result equal to combining two uneven partitions, an empty merge identity and a correct final `None` when merged count is zero. Use `[2,4]` and `[8]` to distinguish weighted and unweighted combination. Retain integer totals, avoid rebuilding a list and describe the cost in input rows and accumulator size. Add a test for three partitions that verifies the associativity of your merge operation.
