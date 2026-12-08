import unittest
from requirements import validate
class RequirementsTests(unittest.TestCase):
    def test_valid(self): self.assertTrue(validate({'actors':['user'],'use_cases':['create'],'latency_p99_ms':200,'availability':.999,'rto_minutes':30,'rpo_minutes':5,'non_goals':['analytics']}))
    def test_missing(self):
        with self.assertRaises(ValueError): validate({})
    def test_invalid_target(self):
        with self.assertRaises(ValueError): validate({'actors':['u'],'use_cases':['x'],'latency_p99_ms':0,'availability':1.2,'rto_minutes':-1,'rpo_minutes':0,'non_goals':[]})
if __name__=='__main__': unittest.main()
