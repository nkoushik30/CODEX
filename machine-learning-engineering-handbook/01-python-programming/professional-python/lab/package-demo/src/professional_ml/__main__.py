"""Run with `python -m professional_ml`."""
import json
from .config import ExperimentConfig
from .experiment import run_experiment

print(json.dumps(run_experiment(ExperimentConfig.from_environment()), sort_keys=True))
