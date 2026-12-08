import unittest
from review import validate_review
class ReviewTests(unittest.TestCase):
 def setUp(self): self.r={k:k for k in ('intended_use','affected_groups','harm','privacy','human_oversight','appeal','owner','monitoring')}
 def test_complete(self): self.assertTrue(validate_review(self.r))
 def test_missing(self):
  with self.assertRaises(ValueError): validate_review({'intended_use':'x'})
 def test_blank(self):
  self.r['appeal']=''
  with self.assertRaises(ValueError): validate_review(self.r)
if __name__=='__main__': unittest.main()
