# Concurrency in system design topic package

Read [theory](theory.md), run `PYTHONDONTWRITEBYTECODE=1 PYTHONPATH=lab python -m unittest discover -s lab/tests -q`, then complete [tasks](practical-tasks.md), [scenarios](scenarios.md), [interviews](interview-questions.md) and [assessment](assessment.md). Answers are separate in [solutions](solutions/). Also run the [SQLite process-contention fixture](lab/README.md) with `python -m unittest test_sqlite_quota -v` from `lab/`.

The original fixture uses one process-local mutex. The additional SQLite fixture persists request IDs and quota usage and tests independent worker processes on one local database file; it is not a distributed lock or networked service.
