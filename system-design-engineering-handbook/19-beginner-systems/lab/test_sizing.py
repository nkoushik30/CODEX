import unittest
from sizing import daily_storage,code_space
class SizingTests(unittest.TestCase):
 def test_storage(self): self.assertEqual(daily_storage(100,10,30,2),60000)
 def test_codes(self): self.assertEqual(code_space(10,4),10000)
 def test_invalid(self):
  with self.assertRaises(ValueError): daily_storage(0,10,1)
if __name__=='__main__': unittest.main()
