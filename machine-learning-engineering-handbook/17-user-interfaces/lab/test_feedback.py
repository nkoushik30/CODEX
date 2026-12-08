import unittest
from feedback import accept_feedback
class FeedbackTests(unittest.TestCase):
 def test_accept(self): self.assertTrue(accept_feedback(True,False,30))
 def test_sensitive(self): self.assertFalse(accept_feedback(True,True,30))
 def test_invalid(self):
  with self.assertRaises(ValueError): accept_feedback(True,False,-1)
if __name__=='__main__': unittest.main()
