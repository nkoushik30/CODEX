import unittest
from triage import redact,parse_pid,termination_signal
class TriageTests(unittest.TestCase):
    def test_redaction(self): self.assertEqual(redact('token=abc mode=prod'),'token=[REDACTED] mode=prod')
    def test_pid(self): self.assertEqual(parse_pid('42'),42)
    def test_safe_signal_default(self): self.assertEqual(termination_signal(),'TERM')
    def test_invalid_pid(self):
        with self.assertRaises(ValueError): parse_pid('0')
if __name__=='__main__': unittest.main()
