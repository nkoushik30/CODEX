import unittest
from reliability import series_availability,recovery_objectives
class ReliabilityTests(unittest.TestCase):
    def test_series(self): self.assertAlmostEqual(series_availability([.99,.99]),.9801)
    def test_objectives(self): self.assertEqual(recovery_objectives(30,5),{'rto_minutes':30,'rpo_minutes':5})
    def test_invalid(self):
        with self.assertRaises(ValueError): series_availability([1.2])
if __name__=='__main__': unittest.main()
