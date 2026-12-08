# Installable professional Python mini-project

Create a virtual environment with `python -m venv .venv`, activate it, then install the local project with `python -m pip install -e .`. Run the package with `python -m professional_ml`. Override settings with `ML_DEMO_SEED`, `ML_DEMO_SAMPLE_COUNT` and `ML_DEMO_DATASET_VERSION`. Run tests with `PYTHONPATH=src python -m unittest discover -s tests -v` or install the optional dev tools in `requirements-dev.txt` for pytest/Ruff workflows.

The example records a seed, row count and synthetic dataset version in its output. It demonstrates project packaging, validated configuration, dependency injection and repeatable local behavior. It is not a trained ML model or a cross-hardware reproducibility guarantee.
