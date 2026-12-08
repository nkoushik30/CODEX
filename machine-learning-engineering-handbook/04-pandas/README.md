# Pandas topic package

Read [theory](theory.md), then run `PYTHONDONTWRITEBYTECODE=1 PYTHONPATH=lab python -m unittest discover -s lab/tests -q` with pandas installed. Complete [tasks](practical-tasks.md), [scenarios](scenarios.md), [interviews](interview-questions.md) and [assessment](assessment.md), then review separate [solutions](solutions/).

Unit tests use small in-memory DataFrames. The shared one-pass 200,000-row grouped profile provides a bounded memory/consistency exercise and is not a benchmark or model fit.
# Large workload profile

The shared [NumPy/Pandas/Polars profile](../04-numpy/numpy-fundamentals/lab/large_workload_profile.py) processes a seeded 200,000-row dataset, compares grouped sums, and reports resident table estimates. Run it from `04-numpy/numpy-fundamentals/`. Results depend on runtime and should not be generalized from one pass.
