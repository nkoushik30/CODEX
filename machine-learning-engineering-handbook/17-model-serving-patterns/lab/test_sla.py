import unittest
from sla import choose_async,useful_throughput
class ServingTests(unittest.TestCase):
 def test_async(self): self.assertTrue(choose_async(2000,500))
 def test_useful(self): self.assertEqual(useful_throughput(10,8,2),4)
 def test_invalid(self):
  with self.assertRaises(ValueError): useful_throughput(1,2,0)
if __name__=='__main__': unittest.main()
