# Python types practice solutions

## PYT-02 · type-tagged values

Use `(type(value).__name__, value)` after explicitly accepting exact `int`, `bool`, `str` or `NoneType`. Equal text, int and Boolean then have different first elements. Python dict equality alone would merge `1` with `True`. Test that `None` remains `("NoneType", None)` and lists are rejected before hashing. For a persistent schema prefer stable literal tags such as `integer`, `boolean`, `text`, and `missing` rather than implementation class names.

## PYT-04 · strict percentage

```python
import re

def fraction(text):
    if type(text) is not str or re.fullmatch(r"[0-9]{1,3}", text) is None:
        raise ValueError("invalid percentage syntax")
    number = int(text)
    if number > 100:
        raise ValueError("percentage out of range")
    return number / 100
```

Expected `0 → 0.0`, `001 → 0.01`, `100 → 1.0`. The rest fail. Reject signs, decimals and Unicode before conversion under this contract. Use decimal/fixed units or fractions where approximate floats do not fit the use case.

## PYT-06 · signed buckets

`q, offset = divmod(milliseconds, 1000)` gives start `1000 * q`. Starts for the requested offsets are `[-2000,-1000,-1000,0,0,1000]` and offsets `[999,0,999,0,999,0]`. Assert `start + offset == milliseconds` and `0 <= offset < 1000`. Truncating division would put -1 into the wrong bucket and produce an invalid remainder under this policy.

## PYT-08 · preserve missingness

Return `(0.5, True)` if `value is None`. Otherwise require `type(value) is float`, `math.isfinite(value)` and `0 <= value <= 1`, and return `(value, False)`. Test `0.0`, `1.0`, NaN, `None`, `False`, and `""`. The separate marker can travel as a second feature or be reported through a schema field.

## PYT-10 · leave both loops

```python
def first_negative(groups):
    for group_index, group in enumerate(groups):
        for item_index, number in enumerate(group):
            if number < 0:
                return group_index, item_index
    return None
```

This assumes validated numeric groups. A `break` exits one loop, so the outer loop could overwrite the first match. Typical complexity is O(n) values and O(1) extra storage. For arbitrary streaming numbers, no full materialization is needed. Decide whether you need zero- or one-based indices and document it.

## PYT-12 · rejection gate

In this proposed contract all rejected rows count in the eligible numerator and denominator, while recognized heartbeats are excluded. Compute `eligible = len(samples)+len(rejected)` and reject publication when `20*len(rejected)>eligible`. Exactly one rejection in 20 is accepted, 2 in 20 fails, and no eligible rows returns a separately defined no-observation state. A single zero is a sample and contributes 1 to denominator. For real stream publication use an atomic manifest or transaction and record a hash and parser version. Count malformed envelopes separately if eligibility policy excludes them, and alert on the excluded rate.
