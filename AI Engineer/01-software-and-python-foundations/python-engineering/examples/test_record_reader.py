import tempfile
import unittest
from pathlib import Path

from record_reader import read_records


class ReadRecordsTests(unittest.TestCase):
    def read_text(self, text: str, **kwargs):
        temp = tempfile.TemporaryDirectory()
        self.addCleanup(temp.cleanup)
        path = Path(temp.name) / "records.jsonl"
        path.write_text(text, encoding="utf-8")
        return list(read_records(path, **kwargs))

    def test_valid_and_unicode_records(self):
        self.assertEqual(
            self.read_text('{"id":"1","text":"hello ☀"}\n'),
            [{"id": "1", "text": "hello ☀"}],
        )

    def test_blank_lines_are_skipped(self):
        self.assertEqual(self.read_text('\n{"id":"x","text":"y"}\n'), [{"id": "x", "text": "y"}])

    def test_invalid_json_reports_line(self):
        with self.assertRaisesRegex(ValueError, "line 1: invalid JSON"):
            self.read_text('{bad}\n')

    def test_required_fields_are_validated(self):
        with self.assertRaisesRegex(ValueError, "id must be"):
            self.read_text('{"id":"","text":"x"}\n')

    def test_line_size_is_bounded(self):
        with self.assertRaisesRegex(ValueError, "exceeds configured limit"):
            self.read_text('{"id":"x","text":"y"}\n', max_line_chars=5)


if __name__ == "__main__":
    unittest.main()
