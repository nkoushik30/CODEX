"""Deterministic toy experiment with an injectable data boundary."""
import random
from collections.abc import Callable
from statistics import mean
from .config import ExperimentConfig


def run_experiment(config: ExperimentConfig, load_values: Callable[[int], list[float]] | None = None):
    if load_values is None:
        rng = random.Random(config.seed)
        values = [rng.gauss(0.0, 1.0) for _ in range(config.sample_count)]
    else:
        values = load_values(config.sample_count)
    if len(values) != config.sample_count or any(not isinstance(value, (int, float)) for value in values):
        raise ValueError("data source returned invalid rows")
    return {"seed": config.seed, "dataset_version": config.dataset_version,
            "sample_count": len(values), "sample_mean": mean(values)}
