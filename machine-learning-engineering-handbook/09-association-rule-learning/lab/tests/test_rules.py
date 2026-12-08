import unittest
from rules import rule_metrics


class RuleTests(unittest.TestCase):
    def test_known_metrics(self):
        tx=[{"a","b"},{"a","b"},{"a"},{"b"}]
        self.assertEqual(rule_metrics(tx,{"a"},{"b"}),{"support":0.5,"confidence":2/3,"lift":8/9})

    def test_rejects_invalid_rule(self):
        with self.assertRaises(ValueError): rule_metrics([],{"a"},{"b"})
        with self.assertRaises(ValueError): rule_metrics([["a"]],{"a"},{"a"})


if __name__ == "__main__": unittest.main()
