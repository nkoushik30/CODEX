import unittest
from triage import confusion,expected_cost
class TriageTests(unittest.TestCase):
    def test_cost(self):
        m=confusion([1,0],[.4,.8],.5); self.assertEqual(m,{'tp':0,'fp':1,'tn':0,'fn':1}); self.assertEqual(expected_cost(m,2,10),12)
    def test_invalid(self):
        with self.assertRaises(ValueError): confusion([1],[2],.5)
if __name__=='__main__': unittest.main()
