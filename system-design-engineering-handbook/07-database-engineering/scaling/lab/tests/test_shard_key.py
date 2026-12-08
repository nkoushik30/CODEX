import unittest
from shard_key import shard_for


class ShardKeyTests(unittest.TestCase):
    def test_deterministic_and_bounded(self):
        self.assertEqual(shard_for("customer-9", 8), shard_for("customer-9", 8))
        self.assertTrue(0 <= shard_for("customer-9", 8) < 8)

    def test_rejects_bad_inputs(self):
        with self.assertRaises(ValueError): shard_for("", 4)
        with self.assertRaises(ValueError): shard_for("x", 0)

    def test_spreads_small_fixture_keys(self):
        buckets={shard_for(f"key-{i}", 8) for i in range(100)}
        self.assertGreaterEqual(len(buckets), 7)


if __name__ == "__main__": unittest.main()
