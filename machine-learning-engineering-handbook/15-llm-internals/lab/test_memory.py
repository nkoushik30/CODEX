import unittest
from memory import weight_bytes,kv_cache_bytes
class MemoryTests(unittest.TestCase):
    def test_weights(self): self.assertEqual(weight_bytes(100,2),200)
    def test_kv(self): self.assertEqual(kv_cache_bytes(2,10,1,4,2),320)
    def test_invalid(self):
        with self.assertRaises(ValueError): kv_cache_bytes(0,1,1,1,2)
if __name__=='__main__': unittest.main()
