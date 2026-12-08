import unittest
from retry import retry_delays,may_retry
class RetryTests(unittest.TestCase):
 def test_cap(self): self.assertEqual(retry_delays(10,25,4),[10,20,25,25])
 def test_policy(self): self.assertTrue(may_retry(True,True,100,10)); self.assertFalse(may_retry(True,False,100,10))
 def test_invalid(self):
  with self.assertRaises(ValueError): retry_delays(0,1,1)
if __name__=='__main__': unittest.main()
