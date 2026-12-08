import unittest
from utility import rank
class UtilityTests(unittest.TestCase):
 def test_rank_and_normalize(self):
  got=rank([{'name':'A','latency':5,'cost':1},{'name':'B','latency':2,'cost':4}],{'latency':2,'cost':1})
  self.assertEqual(got[0][0],'A')
  self.assertAlmostEqual(got[0][1],11/3)
 def test_invalid_weight(self):
  with self.assertRaises(ValueError): rank([{'name':'A','x':1}],{'x':0})
 def test_missing_criterion(self):
  with self.assertRaises(ValueError): rank([{'name':'A'}],{'x':1})
if __name__=='__main__': unittest.main()
