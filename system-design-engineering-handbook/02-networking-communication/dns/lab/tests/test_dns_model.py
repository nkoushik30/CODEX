import unittest
from dns_model import Answer, cache_answer, is_fresh
class DnsTests(unittest.TestCase):
    def test_ttl_expiry(self):
        answer, deadline = cache_answer(Answer("a.test", "A", "192.0.2.1", 60), 100)
        self.assertEqual(deadline, 160)
        self.assertTrue(is_fresh(deadline, 159))
        self.assertFalse(is_fresh(deadline, 160))
    def test_upstream_expiry_caps_ttl(self):
        _, deadline = cache_answer(Answer("a.test", "A", "192.0.2.1", 60), 100, 140)
        self.assertEqual(deadline, 140)
    def test_invalid_time(self):
        with self.assertRaises(ValueError): cache_answer(Answer("a", "A", "x", -1), 0)
if __name__ == "__main__": unittest.main()
