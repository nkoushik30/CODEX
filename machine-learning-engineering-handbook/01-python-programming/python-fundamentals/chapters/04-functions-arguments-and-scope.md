# Python functions, arguments and scope for ML pipelines

**Prerequisite:** [numeric types and control flow](03-types-conversions-operators-and-control-flow.md). **Outcome:** design a stable callable boundary, explain Python argument binding and name lookup, and create a fitted normalization transform without refitting on held-out inputs. All examples run on Python 3.12 with the standard library.

## Function, call and return value

Executing `def` evaluates its defaults and creates a function object bound to a name. Its body is not executed until a call. The function object includes code and can also carry defaults, annotations and closure references. A call evaluates argument expressions in the caller and binds the resulting objects to the callee's parameter names. This assignment shares a reference to the object. If a callee appends to a caller-supplied list, the caller can observe that change. Rebinding the callee's parameter does not change the caller's binding. A function that falls off the end or executes bare `return` produces `None`. Align that with the type contract: `return None` means different things in an optional-result transformer and in code that forgot to produce a value. Returning several comma-separated values produces a tuple, which a caller can unpack by structure.

Choose names and annotations that express types and units. A parameter like `minimum_scale` tells the caller more than `m`. Include policy in the docstring: how empty data, invalid values and nearly constant features behave. Add boundary tests that would fail if the implementation forgets to return. For transformations, separate parsing and computational code when input sources differ. The project first validates bounded built-in numbers, then computes statistics. It does not mutate the caller's training list. The callable consumes one-shot iterators once by intentionally materializing them, then performs multiple numeric passes on that local tuple. This uses memory proportional to training size, so a large stream should use an online or shard-merge algorithm with separate numeric and storage trade-offs.

## Argument kinds and binding failures

A slash marks preceding parameters as positional-only. A bare `*` starts keyword-only parameters. `*args` (choose descriptive names in real code) captures extra positional values in a tuple, and `**kwargs` captures extra keyword values in a dict. Parameters between slash and star can generally be supplied by position or name. Function body sees names after binding. A duplicate argument, missing required argument, unexpected keyword or positional-only misuse can raise `TypeError` before a line of body executes. When forwarding in a call, `*items` unpacks positional values from an iterable and `**mapping` uses string keys. Explicit argument names plus forwarded names must not conflict. Check binding separately from domain validation.

| Signature shape | Valid use | Reason |
|---|---|---|
| `transform(value, /)` | `transform(7)` | Positional-only avoids promising the local name as an API keyword. |
| `clip(value, /, *, limit=1.0)` | `clip(7, limit=2.0)` | The optional policy is explicit. `clip(7,2)` is invalid. |
| `fit_standardizer(samples, /, *, minimum_scale=1e-12)` | `fit_standardizer(data, minimum_scale=0.01)` | Keeps the dataset argument separate from named fitting policy. |
| `apply_samples(transform, /, *values, **options)` | `apply_samples(clip, 6, -7, limit=2)` | Captures data and passes approved options to a trusted callable. |

The last function is a teaching example. When accepting user-provided options, validate the allowed fields before forwarding. The helper is for trusted local functions and does not import, evaluate or execute external code. Extra keys in `options` can be rejected by the downstream signature, while a semantically bad value such as `limit=-1` enters the function and is rejected by its domain validation. Distinct evidence helps locate issues in wiring versus data.

Defaults are computed at the point of function definition, not at each call. `def collect(value, history=[]): history.append(value); return history` shares the list across calls that omit `history`. In stateful ML experimentation this can mix data from unrelated batches. Prefer an immutable default or an explicit sentinel, typically `None` when it is not a valid independently meaningful input. Allocate the list inside the call. A default that depends on the current time or mutable configuration also needs attention, because definition-time binding can freeze a value. If freezing is intended, make that contract explicit.

## Scope, closures and state

LEGB is a useful shorthand for typical function code: local, enclosing function, global module, then built-ins. Assigning to a name inside a function usually makes it local throughout that block unless declared `global` or `nonlocal`. Reading that name before the local assignment executes can raise `UnboundLocalError` even when a global of the same name exists. Use a parameter when possible instead of reaching into mutable module state. `global` makes a binding refer to the module namespace and isn't a cross-process store. `nonlocal` directs rebinding to a name in an enclosing function. A nested function can read a captured value without rebinding it, and Python closures capture bindings, not a promise of a deep copy of those objects.

[make_batch_counter](../examples/fitted_functions.py) returns a callable whose two captured count bindings update with `nonlocal`. Two factory calls have separate enclosing state. That makes the closure a convenient local helper for a diagnostic session. It doesn't make concurrent increments atomic and provides no durability or process-wide metric aggregation. Prefer threading or storage-aware instrumentation for those properties. Late binding also matters when constructing closures inside loops: `[lambda: i for i in range(3)]` returns functions that each resolve the final binding of `i` when called, yielding `[2,2,2]`. A factory that receives each value, or a default parameter `lambda i=i: i` where appropriate, preserves a separate value at construction. Mutating a captured mutable object through a method is different from rebinding the name with `nonlocal`.

## Case study: fit once, transform consistently

For training samples `x_1…x_n`, define population mean `μ = Σx/n` and scale `σ = sqrt(Σ(x−μ)²/n)`. The transform returns `(value−μ)/σ`. This is feature standardization for a fitted pipeline, not the sample variance estimate using denominator `n−1`. Fit on training data only. For `[1,3]`, `μ=2`, `σ=1` and the held-out value `9` transforms to 7. Refitting using 9 would change both parameters using information from held-out input. Avoid that leakage by returning a bound callable that closes over immutable `Fit` values. A `frozen` dataclass prevents ordinary field assignment and here its scalar fields do not contain mutable children. It is not a generic deep freeze guarantee.

The input validation accepts bounded built-in numbers between −1,000,000 and 1,000,000, excluding bool and nonfinite values. The variance uses a two-pass centered formula with `math.fsum`. Centering reduces cancellation relative to subtracting a mean square from the raw squared mean; binary floating-point still has limits. When the scale is below the configured threshold, the stated policy uses 1.0 and effectively centers rather than amplifying tiny differences. This is a deliberate model choice and should be recorded with the feature contract. Very large inputs or high dynamic ranges may need stronger algorithms. Per-value serving remains O(1) under the fixture's numeric size bound and captures only three scalar stats. Fit takes O(n) time and O(n) memory including the bounded-value tuple, a memory cost that matters for large input counts.

```mermaid
flowchart LR
    Train[Training iterable only] --> Fit[Immutable count, mean and scale]
    Fit --> Function[Closure bound to fit result]
    Serve[Held-out or serving value] --> Function
    Function --> Score[Standardized value]
    Demo[Separate local diagnostic input] --> Counter[Nonlocal batch and row counters]
```

**Beginner:** compare `clip(8, limit=2)` with `clip(8, 2)` and explain why the latter fails before policy. **Intermediate:** use a generator for `[1.,3.]`, compute the fit, and mutate the original list after fitting to prove the returned transform isn't refitting. **Advanced:** build two independent fitted closures and run a held-out comparison in a test. Associate each closure with its training split and source revision. For actual persistence, serialize and validate fitted scalar state and reconstruct it through a versioned artifact contract. Do not assume a Python closure should be loaded from an arbitrary pickle.

From the topic directory run `python -m examples.fitted_functions`. Verified output includes `fit count=2 mean=2.0 scale=1.0`, `transformed=[-1.0, 1.0, 7.0]`, and counter states `(1, 3), (2, 5)`. Run `python -m unittest discover -s tests -v` to check call shape, stats, safety boundaries and factory scoping. Topic exercises are in the [practice section](../practical-tasks/functions-and-scope.md).

## KEY NOTES FOR REVISION

- A function definition and a function call are different execution events. Default expressions are evaluated on definition.
- `/` and `*` let APIs express positional and named intent. Binding errors and data validation errors belong to different boundaries.
- Calls assign objects to fresh parameter bindings; rebinding is different from shared mutation.
- Closures read enclosing bindings. `nonlocal` is required to rebind one.
- Keep fitted training state separate from validation and serving and define the nearly constant feature policy.
- A deterministic diagnostic counter is not automatically thread-safe, durable or fleet-wide.

## Sources

Verified on 2026-12-08 using tagged CPython source and executable Python 3.12 fixtures. [Python function arguments tutorial](https://github.com/python/cpython/blob/v3.12.14/Doc/tutorial/controlflow.rst) · [Function definition statements](https://github.com/python/cpython/blob/v3.12.14/Doc/reference/compound_stmts.rst) · [Python execution scopes](https://github.com/python/cpython/blob/v3.12.14/Doc/reference/executionmodel.rst) · [Population statistics and variance](https://github.com/python/cpython/blob/v3.12.14/Doc/library/statistics.rst)
