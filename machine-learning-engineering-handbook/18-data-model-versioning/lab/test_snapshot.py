import unittest
from snapshot import validate_snapshot
class SnapshotTests(unittest.TestCase):
 def setUp(self): self.m=dict(dataset_id='d1',schema_version='s1',source_revision='r1',transform_revision='t1',content_digest='h1',split_manifest='sp1')
 def test_valid(self): self.assertTrue(validate_snapshot(self.m))
 def test_missing(self):
  with self.assertRaises(ValueError): validate_snapshot({'dataset_id':'d'})
 def test_blank(self):
  self.m['content_digest']=''
  with self.assertRaises(ValueError): validate_snapshot(self.m)
if __name__=='__main__': unittest.main()
