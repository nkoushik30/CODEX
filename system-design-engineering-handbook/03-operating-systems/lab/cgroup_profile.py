"""Read Linux cgroup v2 limits and run a small bounded local workload."""
from pathlib import Path
import os
import resource
import time


def _read_limit(value):
    value = value.strip()
    return None if value == "max" else int(value)


def parse_cpu_max(contents):
    quota_text, period_text = contents.split()
    quota, period = _read_limit(quota_text), int(period_text)
    if period <= 0 or (quota is not None and quota < 0):
        raise ValueError("invalid cgroup CPU quota")
    return None if quota is None else quota / period


def read_cgroup_v2(root="/sys/fs/cgroup"):
    root = Path(root)
    cpu_capacity = parse_cpu_max((root / "cpu.max").read_text())
    memory_limit = _read_limit((root / "memory.max").read_text())
    pids_limit = _read_limit((root / "pids.max").read_text())
    memory_current_path, pids_current_path = root / "memory.current", root / "pids.current"
    cpu_stat_path = root / "cpu.stat"
    cpu_stats = {}
    if cpu_stat_path.exists():
        cpu_stats = {key: int(value) for key, value in (line.split() for line in cpu_stat_path.read_text().splitlines())}
    return {"cpu_quota_cores": cpu_capacity, "memory_limit_bytes": memory_limit,
            "memory_current_bytes": int(memory_current_path.read_text()) if memory_current_path.exists() else None,
            "pids_limit": pids_limit, "pids_current": int(pids_current_path.read_text()) if pids_current_path.exists() else None,
            "cpu_throttled_periods": cpu_stats.get("nr_throttled"),
            "cpu_throttled_usec": cpu_stats.get("throttled_usec"), "host_logical_cpus": os.cpu_count()}


def current_rss_bytes(status_path="/proc/self/status"):
    for line in Path(status_path).read_text().splitlines():
        if line.startswith("VmRSS:"):
            return int(line.split()[1]) * 1024
    return None


def run_profile(*, iterations=1_000_000, allocation_bytes=16 * 1024 * 1024, cgroup_root="/sys/fs/cgroup"):
    if not isinstance(iterations, int) or iterations < 1 or not isinstance(allocation_bytes, int) or allocation_bytes < 4096:
        raise ValueError("iterations and allocation must be positive and bounded")
    limits = read_cgroup_v2(cgroup_root)
    rss_before = current_rss_bytes()
    start_wall, start_cpu = time.perf_counter(), time.process_time()
    buffer = bytearray(allocation_bytes)
    page = os.sysconf("SC_PAGE_SIZE")
    for offset in range(0, allocation_bytes, page):
        buffer[offset] = offset & 0xFF
    checksum = 0
    for index in range(iterations):
        checksum = (checksum + index) & 0xFFFFFFFF
    elapsed_wall, elapsed_cpu = time.perf_counter() - start_wall, time.process_time() - start_cpu
    result = {**limits, "workload_iterations": iterations, "allocation_bytes": allocation_bytes,
              "checksum": checksum, "elapsed_wall_seconds": elapsed_wall,
              "elapsed_cpu_seconds": elapsed_cpu, "rss_before_bytes": rss_before,
              "rss_during_bytes": current_rss_bytes()}
    del buffer
    return result


if __name__ == "__main__":
    import json
    print(json.dumps(run_profile(), indent=2, sort_keys=True))
