import unittest
from budget import validate_run
class BudgetTests(unittest.TestCase):
 def test_within(self): self.assertTrue(all(validate_run(1,2,3,4,dict(steps=2,tool_calls=3,tokens=4,elapsed_ms=5)).values()))
 def test_exceeded(self): self.assertFalse(validate_run(3,0,0,0,dict(steps=2,tool_calls=1,tokens=1,elapsed_ms=1))['steps'])
 def test_invalid(self):
  with self.assertRaises(ValueError): validate_run(-1,0,0,0,dict(steps=1,tool_calls=1,tokens=1,elapsed_ms=1))
if __name__=='__main__': unittest.main()
