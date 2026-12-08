# Worked solutions for independent exercises

Run these snippets from the topic directory or place the files named in the instructions in `.work/`. Each solution explains the semantic behavior the checks should demonstrate.

## PY-02 · safe imports

Save this as `scratch_scale.py`. `argparse` handles the required integer and rejects extra tokens. Importing binds functions without calling the CLI.

```python
import argparse

def scale(value, factor=2):
    return value * factor

def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("value", type=int)
    print(scale(parser.parse_args().value))

if __name__ == "__main__":
    main()
```

Use `python -c 'import scratch_scale'`, `python -m scratch_scale 4`, and `python -m scratch_scale four`. The first has no stdout, the second prints `8`, and the third fails with status 2. `python -c 'import sys; print(sys.executable)'` records the interpreter. If using a nested package, a module invocation with its full package path also tests the supported import context.

## PY-04 · function objects with distinct defaults

```python
def make_scale(default):
    def scale(value, factor=default):
        return value * factor
    return scale

first, second = make_scale(2), make_scale(3)
assert (first(4), second(4), first(4, 5)) == (8, 12, 20)
assert first.__defaults__ == (2,) and second.__defaults__ == (3,)
print(first.__code__ is second.__code__)
```

CPython 3.12 reports `True` for this particular compiler output. The code object describes the body, whereas each evaluation of `def` constructs a function with its own default value tuple. Use semantic assertions for maintainable tests. An alternative closure with no `factor` parameter would capture the builder's variable but would not allow callers to override it at call time.

## PY-06 · independent closure state

```python
def make_counter(start=0):
    current = start
    def increment():
        nonlocal current
        current += 1
        return current
    return increment

job_a, job_b = make_counter(), make_counter(10)
assert (job_a(), job_a(), job_b()) == (1, 2, 11)
assert make_counter()() == 1
```

`nonlocal` assigns to an existing enclosing binding. Calls to `make_counter` create separate closure state. A small class with a clear per job instance attribute is an alternative when reset, thread safety or serialization needs explicit methods. Memory scales with live counters, and each increment is constant work for bounded counts.

## PY-08 · no shared feature list

```python
def add_feature(name, features=None):
    result = [] if features is None else list(features)
    result.append(name)
    return result

assert add_feature("latency_ms") == ["latency_ms"]
assert add_feature("bytes") == ["bytes"]
source = ["latency_ms"]
assert add_feature("bytes", source) == ["latency_ms", "bytes"]
assert source == ["latency_ms"]
```

The accepted collection contains strings and is treated as input only, so a shallow copy is enough. This solution assumes the caller passes an iterable of names, rather than a single unwrapped string. Copying takes `O(n)` time and space in the input length. A tuple return can express caller side immutability if consumers accept it. A deep copy is unnecessary for immutable string elements.

## PY-10 · check a byte cap precisely

```python
from pathlib import Path
from tempfile import TemporaryDirectory
from examples.profile_batch import BatchFormatError, MAX_LINE_BYTES, read_latencies

with TemporaryDirectory() as directory:
    path = Path(directory) / "batch.jsonl"
    payload = b'{"latency_ms":7}'
    valid = payload + b' ' * (MAX_LINE_BYTES - len(payload) - 1) + b'\n'
    path.write_bytes(valid)
    assert list(read_latencies(path)) == [7]
    for invalid, category in (
        (valid[:-1] + b' \n', "record exceeds byte limit"),
        (b'\xff', "invalid UTF-8 or JSON"),
        (b'{"latency_ms":7,"latency_ms":8}', "invalid UTF-8 or JSON"),
    ):
        path.write_bytes(invalid)
        try:
            list(read_latencies(path))
        except BatchFormatError as exc:
            assert str(exc) == f"line 1: {category}"
        else:
            raise AssertionError("expected rejected fixture")
```

The reader limits `readline()` before decoding. That controls the allocated input buffer even when bytes are malformed. A test after a text mode full line read would check validation while allowing the oversized allocation before the check. An ordinary test suite can express these cases with `unittest.subTest()`.

## PY-12 · mergeable mean

```python
def partial(values):
    count = total = 0
    for value in values:
        count += 1
        total += value
    return count, total

def merge(left, right):
    return left[0] + right[0], left[1] + right[1]

def mean(summary):
    count, total = summary
    return total / count if count else None

first, second, third = partial([2, 4]), partial([8]), partial([10])
assert merge(first, second) == partial([2, 4, 8])
assert mean(merge(first, second)) == 14 / 3
assert merge(first, partial([])) == first
assert mean(merge(partial([]), partial([]))) is None
assert merge(merge(first, second), third) == merge(first, merge(second, third))
```

Integer addition is associative for these counts and totals, so partition order does not change the pair. The final division can round. The run consumes each row once and retains a fixed set of values, whose integer bit sizes can grow. This approach does not preserve medians or arbitrary quantiles. For larger processing tools, use their explicit sum and count operations and check dtype overflow behavior.
