# Polars topic package

Read [theory](theory.md), then run `PYTHONDONTWRITEBYTECODE=1 PYTHONPATH=lab python -m unittest discover -s lab/tests -q` with the pinned dependency from the course requirements. Complete [tasks](practical-tasks.md), [scenarios](scenarios.md), [interviews](interview-questions.md) and [assessment](assessment.md), with separate [solutions](solutions/).

Both tests passed with Polars 2.2.0 installed into a temporary target directory. No performance result is claimed.
# Large workload profile

The shared [NumPy/Pandas/Polars profile](../04-numpy/numpy-fundamentals/lab/large_workload_profile.py) processes a seeded 200,000-row dataset, compares grouped sums, and reports resident table estimates. Run it from `04-numpy/numpy-fundamentals/`. Polars is optional in that script; a missing package is reported as unavailable rather than silently skipped.
