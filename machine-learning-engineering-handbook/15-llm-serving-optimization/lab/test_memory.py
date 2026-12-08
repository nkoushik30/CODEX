import unittest
from memory import kv_cache_bytes
class MemoryTests(unittest.TestCase):
 def test_estimate(self): self.assertEqual(kv_cache_bytes(2,4,8,10,3,2),7680)
 def test_invalid(self):
  with self.assertRaises(ValueError): kv_cache_bytes(1,1,1,0,1,2)
 def test_linear_sequences(self): self.assertEqual(kv_cache_bytes(1,1,2,4,2,1),2*kv_cache_bytes(1,1,2,4,1,1))
if __name__=='__main__': unittest.main()
