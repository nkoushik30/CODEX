# Concurrency in system design topic package

Read [theory](theory.md), run `PYTHONDONTWRITEBYTECODE=1 PYTHONPATH=lab python -m unittest discover -s lab/tests -q`, then complete [tasks](practical-tasks.md), [scenarios](scenarios.md), [interviews](interview-questions.md) and [assessment](assessment.md). Answers are separate in [solutions](solutions/).

The fixture uses one process-local mutex. It does not provide distributed locking or durable idempotency.
