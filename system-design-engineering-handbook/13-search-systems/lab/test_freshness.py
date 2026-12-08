import unittest
from freshness import ingestion_lag,is_fresh
class SearchTests(unittest.TestCase):
    def test_lag(self): self.assertEqual(ingestion_lag(10,15),5); self.assertTrue(is_fresh(5,5))
    def test_stale(self): self.assertFalse(is_fresh(8,5))
    def test_bad_order(self):
        with self.assertRaises(ValueError): ingestion_lag(2,1)
if __name__=='__main__': unittest.main()
