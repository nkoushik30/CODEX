import unittest
from voting import VoteLedger, majority

class VotingTests(unittest.TestCase):
    def test_majority_threshold(self):
        self.assertEqual(majority(5), 3)
    def test_one_vote_per_voter_and_majority(self):
        ledger = VoteLedger(['a','b','c','d','e'])
        self.assertTrue(ledger.vote('a','b'))
        self.assertFalse(ledger.vote('a','c'))
        ledger.vote('c','b'); ledger.vote('d','b')
        self.assertTrue(ledger.elected('b'))
    def test_rejects_unknown_nodes(self):
        with self.assertRaises(ValueError): VoteLedger([])
