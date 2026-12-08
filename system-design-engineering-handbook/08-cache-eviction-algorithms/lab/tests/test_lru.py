import unittest
from lru import LruCache


class LruTests(unittest.TestCase):
    def test_recently_used_entry_survives(self):
        c=LruCache(2); c.put("a",1); c.put("b",2); self.assertEqual(c.get("a"),1); c.put("c",3)
        self.assertEqual(c.get("a"),1); self.assertIsNone(c.get("b")); self.assertEqual(c.evictions,1)
    def test_update_does_not_evict(self):
        c=LruCache(1); c.put("a",1); c.put("a",2); self.assertEqual(c.get("a"),2); self.assertEqual(c.evictions,0)
    def test_invalid_capacity(self):
        with self.assertRaises(ValueError): LruCache(0)


if __name__ == "__main__": unittest.main()
