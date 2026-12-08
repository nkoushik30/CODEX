import unittest
from scaling import aggregate_capacity,replicas_needed
class ScalingTests(unittest.TestCase):
    def test_capacity(self): self.assertEqual(aggregate_capacity(100,4,.75),300); self.assertEqual(replicas_needed(250,100,.75),4)
    def test_invalid(self):
        with self.assertRaises(ValueError): aggregate_capacity(100,0,1)
if __name__=='__main__': unittest.main()
