import unittest
from role import validate_role
class RoleTests(unittest.TestCase):
 def test_valid(self): self.assertTrue(validate_role(dict(actions=['s3:GetObject'],resources=['arn:bucket/data'],short_lived=True)))
 def test_wildcard(self):
  with self.assertRaises(ValueError): validate_role(dict(actions=['*'],resources=['arn:x'],short_lived=True))
 def test_missing(self):
  with self.assertRaises(ValueError): validate_role({'actions':[]})
if __name__=='__main__': unittest.main()
