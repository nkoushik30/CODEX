# Practical tasks: Python types and feature classification

Use a clean Python 3.12 interpreter and synthetic values. Do not print raw malformed production data while testing input boundaries. Run the existing [numeric example](../examples/numeric_feature_batch.py) from the topic directory. Attempt the independent exercises before using the [worked solutions](../solutions/numeric-types.md).

## Types and bindings

**PYT-01 Guided.** Print `type(0)`, `type(False)` and `isinstance(False, int)`. Build `{1: "number", True: "flag"}` and watch how keys collide. Explain why changing a variable name's binding does not change the type of its previous object.

**PYT-02 Independent.** Implement a categorical encoder for fixture values `1`, `True`, `"1"` and `None`. All four must remain distinct as keys in a dict. Reject a list instead of converting it silently. Write a test with repeated values in a different order.

## Explicit text conversion

**PYT-03 Guided.** Run the numeric validator on `"+00012.5000"`, `"1e2"`, `" 5"` and `"٣"`. Compare with permissive `float()` or `int()` behavior. Label whether a given rejection is syntax, type or magnitude.

**PYT-04 Independent.** Implement a parser for whole-percent input `"0"` through `"100"` using only 1–3 ASCII digits and no sign. Return a numeric fraction. Test `0`, `001`, `100`, `101`, `1.0`, Unicode digits and blank. Do not turn a malformed token into a zero feature.

## Numeric and precedence operators

**PYT-05 Guided.** Compute `-7 // 3`, `-7 % 3`, `int(-7 / 3)` and `-2**2`. Explain floor versus truncation. Add parentheses to change the exponent case and verify your explanation.

**PYT-06 Independent.** A finite time offset in milliseconds can be negative. Place signed integer offsets into 1,000 ms half-open buckets. For `-1001`, `-1000`, `-1`, `0`, `999` and `1000`, return bucket start and nonnegative within-bucket offset. Verify reconstruction of the input.

## Truth, guards and missingness

**PYT-07 Guided.** Compare `0 or 5` and `0 if 0 is not None else 5`. Show the same comparison using an explicit missing input. Run `0 <= value <= 1` only after validating type and range. Explore why `float("nan") == float("nan")` is false.

**PYT-08 Independent.** Implement optional numeric metadata where `None` maps to an explicit unknown indicator and a default of 0.5, while valid zero stays zero. Only finite float inputs within `[0,1]` are valid in this particular policy. Reject empty text and boolean. Test each condition and confirm that the output preserves missingness separately.

## Branching, pattern matching and iteration

**PYT-09 Guided.** Add a heartbeat with extra fields to a job's scratch fixture. Explain which arm of `match` records rejection. Add a dictionary without `kind` and a non-dictionary record. Confirm output indices reflect source row order.

**PYT-10 Independent.** Scan a nested sequence of agent-free batch metadata labels to locate the first invalid negative measurement. Return the outer and inner indices of the first negative, or `None`. Handle empty inner lists. Compare return from a function to `break` within the inner loop, and test an inner-first and later outer negative.

## Batch publication and evidence

**PYT-11 Guided.** Run the synthetic batch command and calculate the conservation equation. Then pass a generator twice and compare. Explain which elements the classifier retains and which could be streamed in a large deployment.

**PYT-12 Independent.** Place a strict acceptance gate around the classifier. If the rejection share is above 1 in 20 eligible measurement rows, omit the array publication but return only aggregate counts and a failure status. Define whether unsupported rows are eligible. Test all heartbeats, exact threshold, above threshold and a valid zero.
