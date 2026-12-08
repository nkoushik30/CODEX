# Engineering scenario solutions

Use the Python fundamentals directory as the command working directory. Each Python block below is self contained or imports the chapter implementation.

## MLS-01 · one conversion contract

```python
def seconds_from_latency(value):
    if type(value) is not int or not 0 <= value <= 1_000_000:
        raise ValueError("latency_ms must be an integer in range")
    return value / 1000

assert seconds_from_latency(25) == 0.025
assert seconds_from_latency(0) == 0.0
for value in (True, 25.0, -1, 1_000_001):
    try:
        seconds_from_latency(value)
    except ValueError:
        pass
    else:
        raise AssertionError("invalid latency accepted")
```

Put only the function in a shared module and use the same import from training and serving entry points. The tests can live in a separate file. Version the units and bounds with the data contract. Floating output uses binary approximation, so tests involving several operations should compare with tolerances where appropriate.

## MLS-02 · a bounded group map

```python
def by_lane(records, allowed):
    stats = {}
    for lane, latency in records:
        if lane not in allowed:
            raise ValueError("unknown lane")
        count, total = stats.get(lane, (0, 0))
        stats[lane] = count + 1, total + latency
    return {lane: total / count for lane, (count, total) in stats.items()}

allowed = {"a", "b"}
records = ((lane, value) for lane, value in [("a", 2), ("b", 10), ("a", 4)])
assert by_lane(records, allowed) == {"a": 3.0, "b": 10.0}
assert by_lane(iter(()), allowed) == {}
try:
    by_lane(iter([("other", 1)]), allowed)
except ValueError:
    pass
else:
    raise AssertionError("unknown lane accepted")
```

This consumes the iterator once. With a bounded allowlist it limits the number of groups, each with two integer accumulators. A dict storing each full row grows by record count. The final means assume validated integer inputs and process only groups with at least one row.

## MLS-03 · preserve order without mutation

```python
def feature_config(names):
    return {"features": list(dict.fromkeys(names))}

source = ["latency_ms", "bytes", "latency_ms"]
assert feature_config(source) == {"features": ["latency_ms", "bytes"]}
first = feature_config(source)
first["features"].append("scratch")
assert feature_config(source) == {"features": ["latency_ms", "bytes"]}
assert feature_config(["bytes"]) == {"features": ["bytes"]}
assert source == ["latency_ms", "bytes", "latency_ms"]
```

Insertion ordered dict keys preserve first occurrence for hashable feature names. A `set` alone loses the required sequence. Keep the function in a versioned module, derive configuration from explicit inputs in the notebook, then restart and run all cells to check the supported order. This shape is linear in expected dictionary operations and uses space proportional to distinct names.

## MLS-04 · assert CLI behavior from another process

```python
import json
import subprocess
import sys
from pathlib import Path
from tempfile import TemporaryDirectory

with TemporaryDirectory() as directory:
    batch = Path(directory) / "fixture.jsonl"
    command = [sys.executable, "-m", "examples.profile_batch", str(batch)]
    batch.write_bytes(b'{"latency_ms":12}\n')
    success = subprocess.run(command, text=True, capture_output=True, check=True)
    assert json.loads(success.stdout)["mean_ms"] == 12.0
    for bad in (b'{"latency_ms":false}', b'\xff', b'{"latency_ms":1,"latency_ms":2}'):
        batch.write_bytes(b'{"latency_ms":12}\n' + bad)
        rejected = subprocess.run(command, text=True, capture_output=True, check=False)
        assert rejected.returncode == 1 and rejected.stdout == ""
        assert "line 2" in rejected.stderr and "false" not in rejected.stderr
        assert set(Path(directory).iterdir()) == {batch}
```

Start subprocesses using `sys.executable` so the test uses the same Python environment. Capture stdout independently of stderr, and check status before parsing a summary. In a scheduler, publish artifacts only after the command succeeds and perform atomic promotion if another job can see them.

## MLS-05 · a versioned merge contract

```python
from dataclasses import dataclass

@dataclass(frozen=True)
class Partial:
    count: int
    total: int
    unit: str = "ms"
    version: int = 1

    def merge(self, other):
        if (self.unit, self.version) != (other.unit, other.version):
            raise ValueError("incompatible summary contract")
        return Partial(self.count + other.count, self.total + other.total, self.unit, self.version)

    @property
    def mean(self):
        return self.total / self.count if self.count else None

left, right, empty = Partial(2, 6), Partial(3, 29), Partial(0, 0)
assert left.merge(right).mean == 7.0
assert empty.merge(right).merge(left) == left.merge(right).merge(empty)
try:
    left.merge(Partial(1, 5, unit="s"))
except ValueError:
    pass
else:
    raise AssertionError("mixed measurement unit accepted")
```

Combining summaries is associative when each partition appears once and shares the contract. It is not idempotent. Assign a stable identity to every partition and have the pipeline commit each identity once before combining; a replay of the same partition must use idempotent storage. Historical means may be rounded. Recompute exact totals from source partitions or preserve their approximate precision explicitly and keep those old results out of exact comparisons.
