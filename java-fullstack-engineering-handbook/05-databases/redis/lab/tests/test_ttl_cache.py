import unittest

from ttl_cache import TtlCache


class Clock:
    now = 10.0
    def __call__(self):
        return self.now


class TtlCacheTests(unittest.TestCase):
    def setUp(self):
        self.clock = Clock()
        self.cache = TtlCache(self.clock)

    def test_value_exists_before_expiry_and_expires_at_boundary(self):
        self.cache.put("k", "v", 2)
        self.clock.now = 11.99
        self.assertEqual(self.cache.get("k"), "v")
        self.clock.now = 12.0
        self.assertIsNone(self.cache.get("k"))

    def test_delete_and_missing(self):
        self.assertIsNone(self.cache.get("missing"))
        self.cache.put("k", "v", 1)
        self.assertTrue(self.cache.delete("k"))
        self.assertFalse(self.cache.delete("k"))

    def test_invalid_ttl_rejected(self):
        with self.assertRaises(ValueError):
            self.cache.put("k", "v", 0)


if __name__ == "__main__":
    unittest.main()
