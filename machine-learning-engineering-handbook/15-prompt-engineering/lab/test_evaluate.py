import unittest
from evaluate import compare
class EvaluationTests(unittest.TestCase):
 def test_cohort_aggregate(self):
  rows=[dict(version='v1',cohort='en',quality=.8,grounding=.9,format=1,safety=1,latency_ms=100,cost=.01),dict(version='v1',cohort='en',quality=.6,grounding=.7,format=1,safety=1,latency_ms=200,cost=.03)]
  self.assertEqual(compare(rows)[('v1','en')]['quality'],.7)
 def test_reject_invalid(self):
  with self.assertRaises(ValueError): compare([{'version':'x'}])
 def test_safety_range(self):
  with self.assertRaises(ValueError): compare([dict(version='x',cohort='en',quality=1,grounding=1,format=1,safety=2,latency_ms=1,cost=1)])
if __name__=='__main__': unittest.main()
