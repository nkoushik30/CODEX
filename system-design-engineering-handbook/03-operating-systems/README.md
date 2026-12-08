# Operating systems topic package

Read [theory](theory.md), run `PYTHONDONTWRITEBYTECODE=1 PYTHONPATH=lab python -m unittest discover -s lab/tests -q`, and complete the [tasks](practical-tasks.md), [scenarios](scenarios.md), [interview bank](interview-questions.md) and [assessment](assessment.md). Separate answers are in [solutions](solutions/).

The helper computes a minimum of explicit resource caps. The [cgroup v2 profile](lab/cgroup_profile.py) reads current CPU, memory and PID limits and measures a bounded one-million-iteration/16 MiB workload in this container; the observation is environment-specific, not a capacity benchmark.
