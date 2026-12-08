import unittest
from cardinality import series_count
class CardinalityTests(unittest.TestCase):
 def test_unique(self): self.assertEqual(series_count([('get','2xx'),('get','5xx')],3)['count'],2)
 def test_limit(self): self.assertFalse(series_count([('a',),('b',)],1)['within_limit'])
 def test_invalid(self):
  with self.assertRaises(ValueError): series_count([],0)
if __name__=='__main__': unittest.main()
