import unittest
from rotation import rotation_plan
class RotationTests(unittest.TestCase):
 def test_plan(self): self.assertEqual(len(rotation_plan([{'record_id':'a','key_id':'old'}],'new')),1)
 def test_noop(self): self.assertEqual(rotation_plan([{'record_id':'a','key_id':'new'}],'new'),[])
 def test_duplicate(self):
  with self.assertRaises(ValueError): rotation_plan([{'record_id':'a','key_id':'x'},{'record_id':'a','key_id':'y'}],'z')
if __name__=='__main__': unittest.main()
