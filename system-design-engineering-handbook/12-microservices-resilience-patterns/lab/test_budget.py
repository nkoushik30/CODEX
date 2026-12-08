import unittest
from budget import retry_delays,remaining_budget
class BudgetTests(unittest.TestCase):
    def test_backoff_cap(self): self.assertEqual(retry_delays(5,10,25),[10,20,25,25])
    def test_remaining(self): self.assertEqual(remaining_budget(100,30,10),60)
    def test_invalid(self):
        with self.assertRaises(ValueError): retry_delays(0,1,2)
if __name__=='__main__': unittest.main()
