import unittest
from dag import validate_dag
class DAGTests(unittest.TestCase):
 def test_acyclic(self): self.assertTrue(validate_dag(['a','b','c'],[('a','b'),('b','c')]))
 def test_cycle(self):
  with self.assertRaises(ValueError): validate_dag(['a','b'],[('a','b'),('b','a')])
 def test_unknown(self):
  with self.assertRaises(ValueError): validate_dag(['a'],[('a','x')])
if __name__=='__main__': unittest.main()
