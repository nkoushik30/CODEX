import unittest
from metadata import validate_run
class MetadataTests(unittest.TestCase):
 def setUp(self): self.m=dict(run_id='r1',source='git',data_version='d1',config='c1',environment='e',seed=3,metric_definition='accuracy')
 def test_valid(self): self.assertTrue(validate_run(self.m))
 def test_missing(self):
  with self.assertRaises(ValueError): validate_run({'run_id':'r'})
 def test_blank(self):
  self.m['source']=''
  with self.assertRaises(ValueError): validate_run(self.m)
if __name__=='__main__': unittest.main()
