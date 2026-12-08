# Communication architectures topic package

Study [theory](theory.md), then complete [practical tasks](practical-tasks.md), [scenarios](scenarios.md), [interview questions](interview-questions.md) and [assessment](assessment.md). Run the original consumer fixture with `PYTHONDONTWRITEBYTECODE=1 PYTHONPATH=lab python -m unittest discover -s lab/tests -q` and the [SQLite outbox fixture](lab/README.md) with `python -m unittest test_outbox_demo -v` from `lab/`. Consult separate [worked solutions](solutions/).

The in-memory fixture covers a simple consumer; the SQLite exercise covers one-database durability and idempotent replay. Neither is a broker or an end-to-end exactly-once guarantee.
