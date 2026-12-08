import unittest
from budget import check_context,request_cost
class BudgetTests(unittest.TestCase):
    def test_context(self): self.assertTrue(check_context(50,20,100,10)); self.assertFalse(check_context(80,20,100,1))
    def test_cost(self): self.assertAlmostEqual(request_cost(1000,500,2,4),.004)
    def test_invalid(self):
        with self.assertRaises(ValueError): check_context(-1,2,100)
if __name__=='__main__': unittest.main()
