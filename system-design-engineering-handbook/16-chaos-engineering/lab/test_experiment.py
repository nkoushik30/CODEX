import unittest
from experiment import authorize_experiment
class ExperimentTests(unittest.TestCase):
 def test_staging(self): self.assertTrue(authorize_experiment('staging','kill','SLI','team'))
 def test_prod_scope(self):
  with self.assertRaises(ValueError): authorize_experiment('global','kill','SLI','team',True)
 def test_missing(self):
  with self.assertRaises(ValueError): authorize_experiment('staging','','SLI','team')
if __name__=='__main__': unittest.main()
