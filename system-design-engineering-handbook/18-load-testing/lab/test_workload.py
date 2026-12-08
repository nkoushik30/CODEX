import unittest
from workload import offered_requests,success_rate
class WorkloadTests(unittest.TestCase):
 def test_offered(self): self.assertEqual(offered_requests(20,60),1200)
 def test_success(self): self.assertEqual(success_rate(90,100),.9)
 def test_invalid(self):
  with self.assertRaises(ValueError): success_rate(101,100)
if __name__=='__main__': unittest.main()
