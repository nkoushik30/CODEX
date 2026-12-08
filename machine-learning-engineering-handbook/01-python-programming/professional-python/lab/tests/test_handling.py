import unittest
from handling_lab import RowError, parse_row, run, total_rows
class HandlingTests(unittest.TestCase):
    def test_valid_rows(self):
        self.assertEqual(total_rows(["a=3", "b=4"]), 7)
        self.assertEqual(parse_row("x=0", 1), ("x", 0))
    def test_custom_error_and_cause(self):
        with self.assertRaises(RowError) as caught:
            parse_row("a=bad", 3)
        self.assertEqual(caught.exception.row, 3)
        self.assertIsInstance(caught.exception.__cause__, ValueError)
    def test_domain_failures(self):
        for text in ("bad label=1", "a=-1", "a=1000001"):
            with self.subTest(text=text), self.assertRaises(RowError):
                parse_row(text, 1)
    def test_boundary_status(self):
        self.assertEqual(run(["a=1", "b=nope"]).status, 2)
        self.assertEqual(run(["a=1", "b=2"]).total, 3)
if __name__ == "__main__":
    unittest.main()
