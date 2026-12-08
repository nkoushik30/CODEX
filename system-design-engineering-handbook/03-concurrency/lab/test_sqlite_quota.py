from concurrent.futures import ProcessPoolExecutor
import tempfile
import unittest
from pathlib import Path
from sqlite_quota import admit, configure_tenant, initialize, usage


def _admit(args):
    path, request_id = args
    return admit(path, "tenant-a", request_id)


class SqliteQuotaTests(unittest.TestCase):
    def setUp(self):
        self.temp = tempfile.TemporaryDirectory()
        self.path = str(Path(self.temp.name) / "quota.db")
        initialize(self.path)
        configure_tenant(self.path, "tenant-a", 5)

    def tearDown(self): self.temp.cleanup()

    def test_competing_processes_never_exceed_capacity(self):
        args = [(self.path, f"req-{i}") for i in range(24)]
        with ProcessPoolExecutor(max_workers=8) as pool:
            results = list(pool.map(_admit, args))
        self.assertEqual(sum(accepted for accepted, _remaining, _replayed in results), 5)
        self.assertEqual(usage(self.path, "tenant-a"), (5, 5))

    def test_replay_returns_original_decision_without_spending_quota(self):
        first = admit(self.path, "tenant-a", "stable-id")
        replay = admit(self.path, "tenant-a", "stable-id")
        self.assertEqual(first, (True, 4, False))
        self.assertEqual(replay, (True, 4, True))
        self.assertEqual(usage(self.path, "tenant-a"), (1, 5))

    def test_rejected_request_is_also_idempotent(self):
        configure_tenant(self.path, "tenant-a", 0)
        self.assertEqual(admit(self.path, "tenant-a", "rejected"), (False, 0, False))
        self.assertEqual(admit(self.path, "tenant-a", "rejected"), (False, 0, True))

    def test_invalid_or_unknown_request(self):
        with self.assertRaises(ValueError): admit(self.path, "", "x")
        with self.assertRaises(ValueError): admit(self.path, "missing", "x")

    def test_capacity_cannot_drop_below_consumed_quota(self):
        admit(self.path, "tenant-a", "use-one")
        with self.assertRaises(ValueError): configure_tenant(self.path, "tenant-a", 0)
        self.assertEqual(usage(self.path, "tenant-a"), (1, 5))


if __name__ == "__main__": unittest.main()
