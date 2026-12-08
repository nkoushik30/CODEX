import unittest
from manifest import validate_manifest
class ManifestTests(unittest.TestCase):
 def setUp(self): self.m=dict(digest='sha256:abc',source_revision='git1',runtime='r1',schema_version='v1',evaluation_id='e1',approval='a1')
 def test_valid(self): self.assertTrue(validate_manifest(self.m))
 def test_missing(self):
  with self.assertRaises(ValueError): validate_manifest({'digest':'sha256:x'})
 def test_digest(self):
  self.m['digest']='abc'
  with self.assertRaises(ValueError): validate_manifest(self.m)
if __name__=='__main__': unittest.main()
