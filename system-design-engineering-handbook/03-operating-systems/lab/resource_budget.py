"""A simple resource-bound calculator, not an OS scheduler model."""


def worker_limit(*, cpu_slots: int, memory_budget_mb: int, memory_per_worker_mb: int, external_limit: int) -> int:
    if min(cpu_slots, memory_budget_mb, memory_per_worker_mb, external_limit) < 0:
        raise ValueError("resource limits cannot be negative")
    if memory_per_worker_mb == 0:
        raise ValueError("memory_per_worker_mb must be positive")
    return min(cpu_slots, memory_budget_mb // memory_per_worker_mb, external_limit)
