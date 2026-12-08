import unittest
from lake_layout import partition_prefix


class LakeLayoutTests(unittest.TestCase):
    def test_stable_prefix(self):
        self.assertEqual(partition_prefix("events", "v2", 2026, 4), "dataset=events/version=v2/year=2026/month=04/")

    def test_rejects_unsafe_path_tokens(self):
        with self.assertRaises(ValueError): partition_prefix("../secret", "v1", 2026, 4)

    def test_rejects_bad_month(self):
        with self.assertRaises(ValueError): partition_prefix("events", "v1", 2026, 13)


if __name__ == "__main__": unittest.main()
