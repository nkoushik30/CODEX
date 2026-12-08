"""Small, deterministic Advanced Python examples without third-party packages."""
from __future__ import annotations

import asyncio
import re
from collections.abc import Callable, Generator, Iterable, Iterator
from concurrent.futures import ThreadPoolExecutor
from contextlib import contextmanager
from functools import reduce, wraps
from typing import TypeVar

T = TypeVar("T")

def positives(values: Iterable[int]) -> Iterator[int]:
    return filter(lambda value: value > 0, map(int, values))

def running_sum(values: Iterable[int]) -> Generator[int, None, int]:
    total = 0
    for value in values:
        total += value
        yield total
    return total

def multiplier(factor: int) -> Callable[[int], int]:
    def apply(value: int) -> int:
        return value * factor
    return apply

def counted(function: Callable[[T], T]) -> Callable[[T], T]:
    @wraps(function)
    def wrapped(value: T) -> T:
        return function(value)
    return wrapped

@contextmanager
def staged(values: list[T]) -> Iterator[list[T]]:
    original = values.copy()
    try:
        yield values
    except BaseException:
        values[:] = original
        raise

def parse_feature(line: str) -> tuple[str, float] | None:
    found = re.fullmatch(r"([A-Z][A-Z0-9_-]{0,23})=([-+]?(?:[0-9]+(?:\.[0-9]*)?|\.[0-9]+))", line)
    return (found.group(1), float(found.group(2))) if found else None

async def async_label(value: int) -> str:
    await asyncio.sleep(0)
    return f"feature-{value}"

async def async_labels(values: Iterable[int]) -> list[str]:
    return await asyncio.gather(*(async_label(value) for value in values))

def blocking_double(value: int) -> int:
    return value * 2

def main() -> None:
    values = list(positives((-2, 0, 3, 4)))
    stream = running_sum(values)
    prefixes = list(stream)
    with ThreadPoolExecutor(max_workers=2) as pool:
        concurrent = list(pool.map(blocking_double, values))
    print({"values": values, "prefixes": prefixes, "closure": multiplier(3)(5),
           "reduced": reduce(lambda left, right: left + right, values, 0),
           "regex": parse_feature("TEMP=18.5"), "threads": concurrent,
           "async": asyncio.run(async_labels(values))})

if __name__ == "__main__":
    main()
