# Worked practice: Python functions and scope

## PY-FIT-02

Consume validated values once, counting and accumulating. For a small fixture, materialize a tuple and call `math.fsum` against it with the known nonzero length; for large bounded streams use a documented stable running or mergeable estimator. Raise a clear error for empty and nonfinite data if an absent mean is unsupported. Creation of the callable and default expressions happens at `def` time, and the calculations happen only when invoked. A consumed generator yields its next available item or none; recreating the callable does not reset that source.

## PY-FIT-04

Check `type(minority) is bool`, validate a bounded finite `value`, and bound supported strength before returning `strength if minority else 1.0`. Define exact accepted built-in numeric types so `True` cannot sneak into either numeric argument. `sample_weight(value=0)` and `sample_weight(0,True)` raise at binding. `sample_weight(0, minority=True, strength=3)` returns 3.0. Nonfinite strength should fail even for a nonminority row if the caller supplies policy that invalidates the schema.

## PY-FIT-06

Inside the call, allocate `records = [] if history is None else list(history)`. Compute the new result without mutating the input iterable's items and append an integer count to `records`. Return `(result,records)`. If the list entries were mutable their objects could still be shared. Here the entries are immutable counts. Check that two omitted histories have distinct identities, explicit `[]` is unchanged, and the result retains prior counts in order.

## PY-FIT-08

Compare `options.keys()` against `{"limit"}`, returning a stable unsupported-option result before invoking anything if there is an extra field. Forward accepted options to the explicit `clip` callable, which validates magnitude and limit. Preserve original mapping and positional inputs. The dispatcher's caller should supply or select the trusted function; do not treat a name in input as executable code. Tests can spy on call count for unsupported option and capture the returned list for valid cases.

## PY-FIT-10

```python
def add_offset(offset):
    def apply(value):
        return value + offset
    return apply

transforms = [add_offset(offset) for offset in [1, 2, 3]]
assert [convert(10) for convert in transforms] == [11, 12, 13]
```

Each factory call creates a different enclosing binding. Integers are immutable, so there is no aliased mutable body state to change. If `offset` were a list reference, the factories could still refer to shared element objects. Freeze validated fields or copy them according to contract.

## PY-FIT-12

Use a data record such as `{"version":1,"count":2,"mean":2.0,"scale":1.0}` with explicit keys, supported positive integer count and finite mean and scale. Validate version and numerical policy, reject a zero or negative scale, and close over an immutable structure. The fit phase chooses a scale of one for constant data and writes this chosen value; restore never fits or guesses from serving inputs. Keep a digest or provenance where consuming an artifact across trust boundaries, and use a data-only representation.
