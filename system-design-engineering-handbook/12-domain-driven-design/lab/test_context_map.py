import unittest
from context_map import validate_owners,translate
class ContextTests(unittest.TestCase):
    def test_distinct_terms(self): self.assertEqual(validate_owners({'Sales':['Lead'],'Billing':['Invoice']}),{'Lead':'Sales','Invoice':'Billing'})
    def test_ambiguous_term(self):
        with self.assertRaises(ValueError): validate_owners({'Sales':['Account'],'Billing':['Account']})
    def test_translation(self): self.assertEqual(translate('Vendor','Local','acct',{'acct':'CustomerRef'}),'CustomerRef')
if __name__=='__main__': unittest.main()
