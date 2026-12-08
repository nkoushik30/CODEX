import unittest
from citations import validate_citations
class CitationTests(unittest.TestCase):
 def test_missing_ids(self): self.assertEqual(validate_citations(['s1','s2'],['s1']),['s2'])
 def test_all_known(self): self.assertEqual(validate_citations(['a'],['a']),[])
 def test_blank(self):
  with self.assertRaises(ValueError): validate_citations([' '],[])
if __name__=='__main__': unittest.main()
