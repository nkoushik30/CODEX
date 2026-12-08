import unittest
from targets import assess_recovery
class RecoveryTests(unittest.TestCase):
 def test_met(self): self.assertEqual(assess_recovery(30,2,60,5),{'rto_met':True,'rpo_met':True})
 def test_missed(self): self.assertFalse(assess_recovery(90,2,60,5)['rto_met'])
 def test_invalid(self):
  with self.assertRaises(ValueError): assess_recovery(1,1,0,2)
if __name__=='__main__': unittest.main()
