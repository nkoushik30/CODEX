import unittest
from rendezvous import owner

class RendezvousTests(unittest.TestCase):
    def test_assignment_is_deterministic(self):
        self.assertEqual(owner('customer-7', ['a','b','c']), owner('customer-7', ['a','b','c']))
    def test_adding_node_only_moves_keys_to_new_owner(self):
        old = {i: owner(str(i), ['a','b','c']) for i in range(100)}
        new = {i: owner(str(i), ['a','b','c','d']) for i in range(100)}
        for key in old:
            if new[key] != old[key]: self.assertEqual(new[key], 'd')
    def test_rejects_invalid_nodes(self):
        with self.assertRaises(ValueError): owner('x', [])
        with self.assertRaises(ValueError): owner('x', ['a','a'])
