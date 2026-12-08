import unittest
from scorecard import scorecard
class ScoreTests(unittest.TestCase):
 def test_mean(self): self.assertEqual(scorecard(dict.fromkeys(['requirements','estimates','architecture','tradeoffs','reliability','security','communication'],4)),4)
 def test_missing(self):
  with self.assertRaises(ValueError): scorecard({'requirements':4})
 def test_range(self):
  with self.assertRaises(ValueError): scorecard(dict.fromkeys(['requirements','estimates','architecture','tradeoffs','reliability','security','communication'],6))
if __name__=='__main__': unittest.main()
