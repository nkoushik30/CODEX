import unittest
from docker_policy import policy_issues
class DockerTests(unittest.TestCase):
    def test_safe_minimum(self): self.assertEqual(policy_issues('FROM eclipse-temurin:21-jre\nUSER 10001'),[])
    def test_root_latest_secret(self): self.assertEqual(set(policy_issues('FROM app:latest\nUSER root\nARG TOKEN=x')),{'runs as root','mutable latest base','credential-like build setting'})
if __name__=='__main__': unittest.main()
