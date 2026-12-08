# Practice: Python functions, arguments and scope

Use the [example](../examples/fitted_functions.py) from the Python fundamentals directory and synthetic numeric inputs. Use separate scratch files for mutations. Complete independent tasks before reading [worked solutions](../solutions/functions-and-scope.md).

## Definition, evaluation and return

**PY-FIT-01 · Guided.** Put a print in a default argument factory and another in the function body. Import the scratch example and call twice. Explain when each line prints. Compare a deliberately missing return with one returning a tuple.

**PY-FIT-02 · Independent.** Write a pure function returning count and arithmetic mean of a validated finite one-shot iterable. Choose whether empty data raises or returns absence. Test exhausted generators and unpack the result. Explain which `def` work happens immediately.

## Positional and keyword binding

**PY-FIT-03 · Guided.** Call `clip(3, limit=2)` and compare `clip(3, 2)` and `clip(value=3)`. Explain why policy validation never starts for the latter calls. Move one argument marker in a copy and verify accepted call shapes.

**PY-FIT-04 · Independent.** Design `sample_weight(value, /, *, minority=False, strength=2.0)`. Use a resolved weight of 1 for nonminority and `strength` for minority, but require a finite numeric `value` for observed rows, explicit bool minority and bounded positive strength. Test binding errors, valid zero and nonfinite strength.

## Defaults and shared mutable objects

**PY-FIT-05 · Guided.** Demonstrate a shared default list of label metrics on two calls with `history=[]`. Replace it with a `None` sentinel. Compare aliasing for calls given an explicit nonempty history and test the contract you choose.

**PY-FIT-06 · Independent.** Implement `clip_batch(values, *, history=None)` returning result and independent history. When caller passes a history list, your new history may append records but must not change the original. Test consecutive omitted histories, empty supplied list and a list of immutable count entries.

## Variadic and forwarded arguments

**PY-FIT-07 · Guided.** Run `apply_samples(clip, -3, 9, limit=1)` and inspect tuple and mapping values in a scratch copy. Explicitly forward a duplicate option and an unsupported option in separate calls. Predict which boundary rejects each.

**PY-FIT-08 · Independent.** Implement a dispatcher receiving trusted `transform`, positional values, and an explicitly allowed option mapping. Allow only `limit` for the clipping callable. Provide a status result for disallowed option names, unchanged caller data and correct forwarding of valid options.

## Names, closures and nonlocal state

**PY-FIT-09 · Guided.** Create two counters and interleave updates. Show what changes if one process imports a global counter versus instantiates per-run closures. In scratch code reproduce `UnboundLocalError` by reading a global name before assigning to the same name locally.

**PY-FIT-10 · Independent.** Build transformations for separate offsets `[1,2,3]` then apply all to 10. First reproduce the late-binding bug `[13,13,13]`. Fix with a factory, test the resulting `[11,12,13]`, and explain why the fix doesn't deep-copy arbitrary captured mutable state.

## ML fitting and serving

**PY-FIT-11 · Guided.** Train on `[1,3]`, transform `[1,3,9]` and compute held-out leakage if 9 were included. Verify that mutating the original source list after fit does not update the closure. Use the same test to compare two fitted instances.

**PY-FIT-12 · Independent.** Define a versioned fitted-state record with count, mean and scale. Design a restore routine returning a validated callable using the same policy. Demonstrate malformed state, nonpositive scale, constant training and version mismatch without deserializing code or using held-out data.
