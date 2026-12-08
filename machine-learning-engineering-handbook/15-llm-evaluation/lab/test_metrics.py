import unittest
from metrics import binary_metrics,gate
class MetricsTests(unittest.TestCase):
 def test_precision_recall(self): self.assertEqual(binary_metrics(8,2,2),{'precision':.8,'recall':.8})
 def test_safety_gate(self): self.assertFalse(gate(.99,.8,False))
 def test_invalid(self):
  with self.assertRaises(ValueError): binary_metrics(-1,0,0)
if __name__=='__main__': unittest.main()
