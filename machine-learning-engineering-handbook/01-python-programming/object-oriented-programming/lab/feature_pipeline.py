"""Small feature transformations with explicit ownership and contracts."""
from __future__ import annotations

import json
from abc import ABC, abstractmethod
from dataclasses import dataclass
from typing import ClassVar, Self


@dataclass(frozen=True, slots=True)
class FeatureRow:
    values: tuple[float, ...]

    def __post_init__(self) -> None:
        if type(self.values) is not tuple or not self.values:
            raise ValueError("values must be a nonempty tuple")
        if not all(type(value) in (int, float) and -1_000_000 <= value <= 1_000_000
                   for value in self.values):
            raise ValueError("values must be bounded real numbers")
        object.__setattr__(self, "values", tuple(float(value) for value in self.values))

    def __len__(self) -> int:
        return len(self.values)


class Transform(ABC):
    api_version: ClassVar[int] = 1

    @abstractmethod
    def apply(self, row: FeatureRow) -> FeatureRow:
        """Transform a compatible row, preserving its width and the input."""

    @staticmethod
    def require_width(row: FeatureRow, width: int) -> None:
        if len(row) != width:
            raise ValueError("unexpected feature width")


@dataclass(frozen=True, slots=True)
class Scale(Transform):
    width: int
    factor: float

    def __post_init__(self) -> None:
        if type(self.width) is not int or self.width <= 0:
            raise ValueError("width must be a positive integer")
        if type(self.factor) not in (int, float) or not -1 <= self.factor <= 1:
            raise ValueError("factor must be between minus one and one")

    @classmethod
    def halve(cls, width: int) -> Self:
        return cls(width, 0.5)

    def apply(self, row: FeatureRow) -> FeatureRow:
        self.require_width(row, self.width)
        return FeatureRow(tuple(value * self.factor for value in row.values))


@dataclass(frozen=True, slots=True)
class ClampUnit(Transform):
    def apply(self, row: FeatureRow) -> FeatureRow:
        return FeatureRow(tuple(max(-1.0, min(1.0, value)) for value in row.values))


class Pipeline:
    def __init__(self, stages: tuple[Transform, ...]):
        if type(stages) is not tuple or not all(isinstance(stage, Transform) for stage in stages):
            raise ValueError("stages must be a tuple of transforms")
        self._stages = stages

    def apply(self, row: FeatureRow) -> FeatureRow:
        for stage in self._stages:
            result = stage.apply(row)
            if not isinstance(result, FeatureRow) or len(result) != len(row):
                raise ValueError("stage broke the feature row contract")
            row = result
        return row


class Trace:
    def steps(self) -> tuple[str, ...]:
        return ()


class Auditable(Trace):
    def steps(self) -> tuple[str, ...]:
        return ("audit",) + super().steps()


class SchemaChecked(Trace):
    def steps(self) -> tuple[str, ...]:
        return ("schema",) + super().steps()


class AuditedSchema(Auditable, SchemaChecked):
    pass


if __name__ == "__main__":
    source = FeatureRow((4, -1))
    transformed = Pipeline((Scale.halve(2), ClampUnit())).apply(source)
    print(json.dumps({"original": source.values, "transformed": transformed.values,
                      "configured_trace": AuditedSchema().steps()}))
