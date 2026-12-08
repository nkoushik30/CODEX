import json
import unittest
from pathlib import Path

from verify_requirements import demo_attempts, score_window, verify_trace


class RequirementChecks(unittest.TestCase):
    def setUp(self):
        path = Path(__file__).resolve().parents[1] / "requirements.json"
        self.document = json.loads(path.read_text(encoding="utf-8"))
        self.rule = self.document["requirements"][2]["measure"]

    def test_trace_contains_cases_and_unconfirmed_assumption(self):
        trace = verify_trace(self.document)
        self.assertEqual(len(trace), 6)
        self.assertEqual(trace["F-02"], ("T-02",))
        self.assertEqual(trace["A-01"], ())

    def test_unknown_link(self):
        self.document["cases"][0]["covers"] = ["F-99"]
        with self.assertRaisesRegex(ValueError, "invalid linked requirement"):
            verify_trace(self.document)

    def test_missing_acceptance(self):
        self.document["cases"].pop(0)
        with self.assertRaisesRegex(ValueError, "F-01: missing acceptance case"):
            verify_trace(self.document)

    def test_duplicate_identity(self):
        self.document["requirements"].append(self.document["requirements"][0])
        with self.assertRaisesRegex(ValueError, "duplicate requirement F-01"):
            verify_trace(self.document)

    def test_measure_rejects_boolean_integer(self):
        self.rule["window_days"] = True
        with self.assertRaisesRegex(ValueError, "invalid window_days"):
            verify_trace(self.document)

    def test_slo_limit_inclusive_and_timeout_counted(self):
        self.assertEqual(score_window(self.rule, demo_attempts()), {"eligible": 1000, "good": 999, "bad": 1, "passes": True})
        short = [(True, "success", 249), (True, "success", 251), (True, "timeout", None)]
        self.assertEqual(score_window(self.rule, short), {"eligible": 3, "good": 1, "bad": 2, "passes": False})

    def test_no_eligible_observations(self):
        self.assertEqual(score_window(self.rule, [(False, "failure", 1)])["passes"], None)

    def test_success_requires_duration(self):
        with self.assertRaisesRegex(ValueError, "invalid attempt"):
            score_window(self.rule, [(True, "success", None)])
