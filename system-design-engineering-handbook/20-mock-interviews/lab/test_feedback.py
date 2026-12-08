import unittest
from feedback import validate_feedback
class FeedbackTests(unittest.TestCase):
 def test_valid(self): self.assertTrue(validate_feedback(dict(timestamp='10m',observed_behavior='no capacity estimate',impact='cannot size',next_action='practice QPS arithmetic')))
 def test_missing(self):
  with self.assertRaises(ValueError): validate_feedback({'observed_behavior':'x'})
 def test_blank(self):
  with self.assertRaises(ValueError): validate_feedback(dict(timestamp='t',observed_behavior='x',impact='',next_action='y'))
if __name__=='__main__': unittest.main()
