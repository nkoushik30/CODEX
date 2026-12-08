import unittest
from cohorts import outcome_rate,monitoring_status
class CohortTests(unittest.TestCase):
 def test_rate(self): self.assertEqual(outcome_rate(8,10),.8)
 def test_incomplete(self): self.assertEqual(monitoring_status(5,10),'incomplete')
 def test_invalid(self):
  with self.assertRaises(ValueError): outcome_rate(11,10)
if __name__=='__main__': unittest.main()
