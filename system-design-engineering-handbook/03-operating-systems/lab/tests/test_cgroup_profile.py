import tempfile
import unittest
from pathlib import Path
from cgroup_profile import parse_cpu_max, read_cgroup_v2, run_profile


class CgroupProfileTests(unittest.TestCase):
    def test_cpu_quota_fraction(self):
        self.assertEqual(parse_cpu_max("150000 100000\n"), 1.5)

    def test_unlimited_cpu(self):
        self.assertIsNone(parse_cpu_max("max 100000"))

    def test_reads_v2_limits(self):
        with tempfile.TemporaryDirectory() as directory:
            root = Path(directory)
            (root / "cpu.max").write_text("200000 100000")
            (root / "memory.max").write_text("8589934592")
            (root / "pids.max").write_text("1024")
            self.assertEqual(read_cgroup_v2(root)["cpu_quota_cores"], 2.0)
            self.assertEqual(read_cgroup_v2(root)["memory_limit_bytes"], 8589934592)

    def test_runs_bounded_workload_against_fixture_cgroup(self):
        with tempfile.TemporaryDirectory() as directory:
            root = Path(directory)
            (root / "cpu.max").write_text("max 100000")
            (root / "memory.max").write_text("max")
            (root / "pids.max").write_text("max")
            result = run_profile(iterations=1000, allocation_bytes=4096, cgroup_root=root)
            self.assertEqual(result["checksum"], 499500)
            self.assertGreaterEqual(result["elapsed_wall_seconds"], 0)

    def test_rejects_invalid_quota(self):
        with self.assertRaises(ValueError): parse_cpu_max("100 0")
        with self.assertRaises(ValueError): run_profile(iterations=0)


if __name__ == "__main__": unittest.main()
