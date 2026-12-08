import unittest
from policy_shape import issues
class PolicyTests(unittest.TestCase):
    def test_scoped(self): self.assertEqual(issues({'Statement':[{'Effect':'Allow','Action':['s3:GetObject'],'Resource':'arn:bucket/x/*'}]}),[])
    def test_wildcards(self): self.assertEqual(issues({'Statement':[{'Effect':'Allow','Action':'*','Principal':'*'}]}),['wildcard action','public principal'])
if __name__=='__main__': unittest.main()
