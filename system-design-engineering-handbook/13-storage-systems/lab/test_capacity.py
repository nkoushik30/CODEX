import unittest
from capacity import raw_capacity,restore_hours
class CapacityTests(unittest.TestCase):
    def test_replication_headroom(self): self.assertEqual(raw_capacity(100,2,0,.5),400)
    def test_restore(self): self.assertAlmostEqual(restore_hours(360000,100),1)
    def test_invalid(self):
        with self.assertRaises(ValueError): raw_capacity(100,0)
if __name__=='__main__': unittest.main()
