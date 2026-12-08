import unittest
from scale import average_rps,concurrency,storage_bytes
class ScaleTests(unittest.TestCase):
    def test_traffic(self): self.assertEqual(average_rps(86400),1); self.assertEqual(concurrency(10,.2),2)
    def test_storage(self): self.assertEqual(storage_bytes(100,10,2,3),6000)
    def test_invalid(self):
        with self.assertRaises(ValueError): average_rps(-1)
if __name__=='__main__': unittest.main()
