import unittest

from resource_budget import worker_limit


class ResourceBudgetTests(unittest.TestCase):
    def test_memory_is_binding_limit(self):
        self.assertEqual(worker_limit(cpu_slots=8, memory_budget_mb=900, memory_per_worker_mb=200, external_limit=8), 4)

    def test_external_and_cpu_caps(self):
        self.assertEqual(worker_limit(cpu_slots=2, memory_budget_mb=1000, memory_per_worker_mb=100, external_limit=5), 2)
        self.assertEqual(worker_limit(cpu_slots=8, memory_budget_mb=1000, memory_per_worker_mb=100, external_limit=3), 3)

    def test_invalid_limits_rejected(self):
        with self.assertRaises(ValueError):
            worker_limit(cpu_slots=1, memory_budget_mb=100, memory_per_worker_mb=0, external_limit=1)


if __name__ == "__main__":
    unittest.main()
