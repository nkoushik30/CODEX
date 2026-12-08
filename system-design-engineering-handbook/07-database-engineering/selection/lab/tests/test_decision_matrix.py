import unittest
from decision_matrix import rank


class DecisionMatrixTests(unittest.TestCase):
    def test_weighted_order_and_stable_tie(self):
        options={"document":{"transaction":2,"flexibility":5},"relational":{"transaction":5,"flexibility":2}}
        result=rank(options,{"transaction":3,"flexibility":1})
        self.assertEqual(result[0][0],"relational")

    def test_rejects_incomplete_or_invalid_matrix(self):
        with self.assertRaises(ValueError): rank({"db":{"a":2}},{"a":0})
        with self.assertRaises(ValueError): rank({"db":{"a":6}},{"a":1})

    def test_tie_break_is_deterministic(self):
        self.assertEqual(rank({"z":{"x":3},"a":{"x":3}},{"x":1})[0][0],"a")


if __name__ == "__main__": unittest.main()
