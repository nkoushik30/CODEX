# Python types, conversions, operators and control flow

**Prerequisite:** [CPython runtime, names and execution](01-runtime-names-and-execution.md). **Outcome:** design a feature input contract, predict the evaluation of a guarded expression, and classify a mixed stream of rows without erasing valid zero values. The example runs on CPython 3.12 with the standard library.

## Values, names and literal forms

Python names refer to objects, and objects have types. A name is not a permanent type slot. Assigning `x = 5` and later `x = "5"` changes its binding. Operators still have type-driven behavior, so trying `5 + "5"` fails. For mistakes at ingestion, prefer a precise contract and explicit validation over opportunistic coercion. An annotation is evidence for readers and static tooling. Ordinary annotations do not enforce that a received JSON field is a number.

| Type | Example and ML role | Boundary concerns |
|---|---|---|
| `int` | `423`, a count or sequence position | Integers can grow proportionally to their bit length. An enormous count may exceed downstream size or float conversion limits. |
| `float` | `12.5`, a measured or derived score | Binary approximation, nonfinite values and bounded precision. |
| `bool` | `False`, a declared categorical indicator | `bool` subclasses `int`, so generic integer tests may silently accept booleans. |
| `NoneType` | `None`, an absent optional value | Convert only under an explicit missing-value policy. Compare with `is None`. |
| `str` | `"12.50"`, input text before numeric parsing | Unicode characters, whitespace and grammar can differ across systems. |
| `complex` | `1+2j`, a complex number in signal processing | There is no ordinary total ordering with `<` like for real values. Define a separate representation before JSON serialization. |
| `bytes` | `b"measurement"`, encoded bytes | Distinct from text. Explicit encoding or decoding may fail. |

`0b1010`, `0o12` and `0xA` are all int 10. `1_000_000` uses separators in source code. `1.0` and `1e0` are floats. These are source literal rules. External numeric text may deliberately support a smaller grammar. Python identifiers are case-sensitive, and a leading digit cannot start a normal identifier. Reserved keywords such as `break`, `if` and `for` participate in grammar. Some words such as `match` and `case` act as keywords in particular syntactic positions. Do not shadow built-ins you still need. `sum = 0` at module scope changes what a later `sum(values)` resolves to. Unlike `is`, `==` invokes type-defined equality. `True == 1` is true, and `True` and `1` map to the same equality key in a Python dict. If a categorical field needs distinct representations, validate and tag its type before key construction.

## Numeric boundaries and explicit conversions

`int("42")` parses an integer string. `int(3.9)` truncates toward zero, so it is not appropriate when non-integral data must fail. `float("nan")` and `float("inf")` are allowed, and by default Python's JSON decoder can also accept extensions representing nonfinite numbers. A finite numeric contract needs explicit validation. `bool("false")` is true because a nonempty string is truthy. Convert text that names a boolean under an explicit domain vocabulary. `float(10**500)` can raise `OverflowError`; range-check a Python integer while it remains an integer before converting. Once values become fixed-width NumPy dtypes or database columns, arithmetic and shape behavior can change.

The [numeric feature example](../examples/numeric_feature_batch.py) accepts exact built-in `int`, `float`, or ASCII decimal string. Strict checking is intentional. `isinstance(False,int)` would accidentally accept a boolean. `None` is distinct from zero and missing fields are distinct from explicit null. Text is bounded before parsing, then the `Decimal` value is checked against magnitude before converting to float. That preserves the distinction between `1000000.0000` and `1000000.0001` at this boundary. The final floats are approximate and suitable for the declared model fixture. Pricing, legal or fixed-rate calculations may need precise decimal types kept throughout. The example rejects exponents, Unicode digits, whitespace, and inferred default values according to its declared grammar. Alter it only when producer compatibility requires it, then add boundary fixtures.

## Evaluation, comparisons and bitwise operations

Operator precedence groups arithmetic before comparisons and comparisons before boolean `not`, `and`, `or`. `-2**2` means `-(2**2)`. Parenthesize when human reading would be uncertain. `/` returns true division, and `//` computes a floor quotient. With small integers `-7 // 3 == -3` and `-7 % 3 == 2`, satisfying `-7 == 3 * (-3) + 2`. Floats have rounding considerations. `and` and `or` short-circuit and return an operand. `0 or 10` yields 10, which silently overwrites a valid zero if used for imputation. A comparison chain such as `0 <= x <= 1` evaluates the middle expression once and may skip the second comparison after an initial failure. Chaining does not validate types or preserve missing values. Guard before comparison.

`is not None` tests identity with the absence marker. `math.isfinite(x)` tests finiteness for numbers that can be converted to float. Guard type and range first when huge ints are possible. In floating point, NaN is not equal to itself and comparisons against measured thresholds can fail in surprising ways. Avoid filtering merely with `if not x < lower` because nonfinite or invalid conditions may pass through a negated comparison. Use explicit finite and range predicates. Bitwise `&`, `|`, `^`, `~`, `<<` and `>>` operate on integers and do not have `and` or `or` short-circuit behavior. On array libraries, boolean elementwise operators work differently from Python truth testing of an entire array. In pandas and NumPy, write parenthesized expressions such as `(x >= low) & (x < high)` and aggregate with `.any()` or `.all()` where that is the actual intent. Do not infer a filtering mask from truthiness of an entire array.

## Selection and iteration in a feature pipeline

Use an `if` and `elif` chain when ordering matters, and an explicit `else` for unknown cases when the contract needs failure handling. `match` applies structural patterns from top to bottom and supports guards. A bare name in a pattern binds a value rather than comparing it to an arbitrary variable. Prefer quoted string literals for events in this example. Guards can inspect fields safely after structural checks. When several shapes could match, test overlaps and keep a default `case _` for unexpected values. Comparison depends on the input types, so the batch guard avoids ambiguous matches from arbitrary objects.

A `for` loop asks an iterable for values until exhaustion. A `while` loop repeats while its condition holds, so the body must make progress or use a deliberate exit. `continue` skips the remainder of an iteration. `break` exits the innermost loop. A loop `else` executes if the loop completes without a `break`, including a zero-iteration loop. It can make search code express absence but must be tested where the condition is never entered. Nested loops need edge tests for inner versus outer exit. Use `enumerate(start=1)` for human-facing row numbers, and remember that filtered rows still count in those source indices. Consuming a generator advances its state; running the classifier twice with the same iterator gives an exhausted result on the second pass.

## Beginner, intermediate and advanced checks

1. Predict `0 or 5`, `bool("False")`, `int(-3.9)`, `3 < 4 < 5` and `-7 % 3`. Run them in a clean interpreter. Results are `5`, `True`, `-3`, `True` and `2`.
2. Convert raw measurement values through `numeric_feature`. For example `"12.50"` produces `12.5`, `False` raises `invalid_type`, and `float("nan")` raises `not_finite`. Compare `"1000000.0001"` against the exact bound before a float conversion can hide distinctions at other ranges. Test a huge int using the built-in power operator without printing the value.
3. Run `python -m examples.numeric_feature_batch` from `python-fundamentals`. Trace one parsed input through the arms of this diagram and verify the conservation equation `accepted + rejected + skipped = presented`.

```mermaid
flowchart LR
    Source[One pass source of objects] --> Shape[Check dict and event kind]
    Shape -->|Heartbeat| Skip[Increment skipped count]
    Shape -->|Measurement| Convert[Check type, grammar, finiteness and range]
    Shape -->|Invalid| Fail[Record row index and reason]
    Convert -->|Valid| Accept[Append accepted numeric value]
    Convert -->|Invalid| Fail
```

Observed fixture result: samples `[12.5, 0.0]`, one skipped heartbeat, and two rejected rows (`invalid_type` and `not_finite`). The demonstration serializes only normalized finite values and reason codes. It avoids exposing the raw payload in a diagnostic message. It performs one pass, O(n) rows after bounded per-feature validation, and materializes accepted and rejected results in O(n) space. For large or continuous batches, bound input and output and define retry and partial publication semantics. See the [streaming boundary chapter](02-batch-boundaries-and-streaming.md) for one approach to fixed-size aggregate state.

## Practical debugging

If a source has fewer measurements than expected, compare eligible, heartbeat, accepted and rejected counts, along with timestamp and collector scope. A drop in rows can be caused by conversion errors rather than true data drift. If a value of zero vanishes, search for truthiness-based defaults or `if value:` guards. If serialization breaks, check for a nonfinite float during preprocessing, not only when writing JSON. When a benchmark uses one-shot generators, create a fresh source for each run. Avoid silently changing parsing policy in training and serving, and record the parser format along with the model feature version.

## KEY NOTES FOR REVISION

- Dynamic binding and type checking are separate ideas. Annotations do not enforce input runtime types.
- `None`, boolean `False`, numeric zero and empty text can have different meanings.
- Use explicit decimal grammar and a documented conversion domain.
- `and` and `or` short-circuit and can return their operands.
- `//` floors, including for negative values. Check units and ranges before conversion.
- Preserve source indices through branching. `break` exits only the innermost loop.
- A batch aggregate can consume an iterator once. Compare row counts across processing states.

Continue through the [numeric feature practice](../practical-tasks/numeric-types.md), [scenarios](../numeric-scenarios.md), and [assessment](../numeric-assessment.md).

## Sources

Verified on 2026-12-08 using tagged upstream source and executable local examples. [CPython built-in types](https://github.com/python/cpython/blob/v3.12.14/Doc/library/stdtypes.rst) · [Expression semantics and precedence](https://github.com/python/cpython/blob/v3.12.14/Doc/reference/expressions.rst) · [Control flow](https://github.com/python/cpython/blob/v3.12.14/Doc/tutorial/controlflow.rst) · [JSON library behavior](https://github.com/python/cpython/blob/v3.12.14/Doc/library/json.rst) · [PEP 285 Boolean type](https://github.com/python/peps/blob/main/peps/pep-0285.rst)
