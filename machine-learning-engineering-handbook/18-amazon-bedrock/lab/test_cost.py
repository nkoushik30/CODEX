import unittest
from cost import token_cost
class CostTests(unittest.TestCase):
 def test_cost(self): self.assertEqual(token_cost(100,20,.01,.02),1.4)
 def test_invalid(self):
  with self.assertRaises(ValueError): token_cost(-1,0,1,1)
 def test_zero(self): self.assertEqual(token_cost(0,0,1,1),0)
if __name__=='__main__': unittest.main()
