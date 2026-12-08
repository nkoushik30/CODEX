import unittest
from timebox import allocate
class TimeboxTests(unittest.TestCase):
 def test_buffer(self): self.assertEqual(allocate(50)['buffer'],5)
 def test_exact(self): self.assertEqual(allocate(45)['buffer'],0)
 def test_over(self):
  with self.assertRaises(ValueError): allocate(30)
if __name__=='__main__': unittest.main()
