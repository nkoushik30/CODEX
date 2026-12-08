"""Validated runtime configuration with explicit environment overrides."""
from dataclasses import dataclass
import os


@dataclass(frozen=True)
class ExperimentConfig:
    seed: int = 42
    sample_count: int = 100
    dataset_version: str = "synthetic-v1"

    @classmethod
    def from_environment(cls, environ=None):
        env = os.environ if environ is None else environ
        try:
            seed = int(env.get("ML_DEMO_SEED", "42"))
            sample_count = int(env.get("ML_DEMO_SAMPLE_COUNT", "100"))
        except ValueError as exc:
            raise ValueError("seed and sample count must be integers") from exc
        dataset_version = env.get("ML_DEMO_DATASET_VERSION", "synthetic-v1").strip()
        if sample_count < 1 or not dataset_version:
            raise ValueError("sample count and dataset version must be valid")
        return cls(seed, sample_count, dataset_version)
