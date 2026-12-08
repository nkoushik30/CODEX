import unittest
from schema import validate_features
class SchemaTests(unittest.TestCase):
 def test_valid(self): self.assertTrue(validate_features({'age':3,'active':True},{'age':int,'active':bool}))
 def test_missing(self):
  with self.assertRaises(ValueError): validate_features({'age':3},{'age':int,'active':bool})
 def test_type(self):
  with self.assertRaises(ValueError): validate_features({'age':'3'},{'age':int})
if __name__=='__main__': unittest.main()
