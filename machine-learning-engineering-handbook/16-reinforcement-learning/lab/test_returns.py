import unittest
from returns import discounted_return,q_learning_target
class RLTests(unittest.TestCase):
 def test_return(self): self.assertAlmostEqual(discounted_return([1,2],.5),2)
 def test_terminal_target(self): self.assertEqual(q_learning_target(3,.9,100,True),3)
 def test_invalid(self):
  with self.assertRaises(ValueError): discounted_return([],1)
if __name__=='__main__': unittest.main()
