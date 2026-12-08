import unittest
from adapter import lora_parameters
class AdapterTests(unittest.TestCase):
 def test_count(self): self.assertEqual(lora_parameters(1024,2048,8),24576)
 def test_invalid(self):
  with self.assertRaises(ValueError): lora_parameters(0,2,1)
 def test_rank_limit(self):
  with self.assertRaises(ValueError): lora_parameters(4,8,5)
if __name__=='__main__': unittest.main()
