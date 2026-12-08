import unittest
from storage import estimate_storage
class StorageTests(unittest.TestCase):
 def test_total(self): self.assertEqual(estimate_storage(100,10,.5,2),3000)
 def test_replicas(self): self.assertEqual(estimate_storage(10,10,0,3),300)
 def test_invalid(self):
  with self.assertRaises(ValueError): estimate_storage(0,1,0,1)
if __name__=='__main__': unittest.main()
