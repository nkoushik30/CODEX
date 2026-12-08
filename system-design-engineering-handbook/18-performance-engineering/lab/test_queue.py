import math,unittest
from queue import utilization,estimated_wait
class QueueTests(unittest.TestCase):
 def test_utilization(self): self.assertEqual(utilization(5,10),.5)
 def test_unstable(self): self.assertTrue(math.isinf(estimated_wait(10,10)))
 def test_invalid(self):
  with self.assertRaises(ValueError): utilization(1,0)
if __name__=='__main__': unittest.main()
