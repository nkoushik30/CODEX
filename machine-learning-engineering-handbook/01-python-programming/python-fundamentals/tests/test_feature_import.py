import io
import json
import os
import subprocess
import sys
import tempfile
import unittest
from pathlib import Path
from unittest.mock import patch

from feature_import import RecordError, publish
from feature_import.__main__ import run


class ImportChecks(unittest.TestCase):
    def setUp(self):
        work = tempfile.TemporaryDirectory()
        self.addCleanup(work.cleanup)
        self.root = Path(work.name)
        self.source = self.root / "source.jsonl"
        self.output = self.root / "ready.jsonl"
        self.old = b'{"id":"PRIOR","value":4.0}\n'
        self.output.write_bytes(self.old)

    def no_staging(self):
        self.assertEqual(list(self.root.glob(".features-*.tmp")), [])

    def test_publish_replaces_only_after_validation(self):
        self.source.write_bytes(b'{"id":"ROW-A","value":1}\r\n{"id":"ROW-B","value":-2.5}')
        self.assertEqual(publish(self.source, self.output), 2)
        self.assertEqual([json.loads(line) for line in self.output.read_text().splitlines()],
                         [{"id":"ROW-A", "value":1.}, {"id":"ROW-B", "value":-2.5}])
        self.assertTrue(self.output.read_bytes().endswith(b"\n"))
        self.no_staging()

    def test_failed_suffix_keeps_prior_output_and_cause(self):
        self.source.write_text('{"id":"ROW","value":0}\n{bad\n', encoding="utf-8")
        with self.assertRaisesRegex(RecordError, "row 2: invalid_json") as caught:
            publish(self.source, self.output)
        self.assertIsInstance(caught.exception.__cause__, json.JSONDecodeError)
        self.assertEqual(self.output.read_bytes(), self.old)
        self.no_staging()

    def test_duplicate_and_invalid_values(self):
        for row, code in (('{"id":"ROW","id":"OTHER","value":1}', "duplicate_field"),
                          ('{"id":"ROW","value":true}', "invalid_value"),
                          ('{"id":"ROW","value":NaN}', "invalid_value"),
                          ('{"id":"ROW"}', "invalid_fields"), ('', "invalid_json")):
            with self.subTest(code=code):
                self.source.write_text(row + "\n", encoding="utf-8")
                with self.assertRaisesRegex(RecordError, f"row 1: {code}"):
                    publish(self.source, self.output)
                self.assertEqual(self.output.read_bytes(), self.old)
                self.no_staging()

    def test_malformed_utf8_cli(self):
        self.source.write_bytes(b'\xff\n')
        out, err = io.StringIO(), io.StringIO()
        self.assertEqual(run([str(self.source), str(self.output)], out, err), 1)
        self.assertEqual(out.getvalue(), "")
        self.assertIn("Unable to decode", err.getvalue())
        self.assertEqual(self.output.read_bytes(), self.old)
        self.no_staging()

    def test_guard_size_and_record_count(self):
        self.source.write_text('x'*4_097, encoding="utf-8")
        with self.assertRaisesRegex(RecordError, "row 1: line_limit"):
            publish(self.source, self.output)
        self.source.write_text('{"id":"ROW","value":0}\n'*3, encoding="utf-8")
        with patch("feature_import.pipeline.MAX_RECORDS", 2), self.assertRaisesRegex(RecordError, "row 3: record_limit"):
            publish(self.source, self.output)
        self.assertEqual(self.output.read_bytes(), self.old)
        self.no_staging()

    def test_replace_failure_leaves_old_file(self):
        self.source.write_text('{"id":"ROW","value":1}', encoding="utf-8")
        with patch("feature_import.pipeline.os.replace", side_effect=PermissionError), self.assertRaises(PermissionError):
            publish(self.source, self.output)
        self.assertEqual(self.output.read_bytes(), self.old)
        self.no_staging()

    def test_refuse_same_file_and_hard_link(self):
        self.source.write_bytes(self.old)
        with self.assertRaisesRegex(ValueError, "distinct"):
            publish(self.source, self.source)
        linked = self.root / "linked.jsonl"
        os.link(self.source, linked)
        with self.assertRaisesRegex(ValueError, "distinct"):
            publish(self.source, linked)
        self.assertEqual(self.source.read_bytes(), self.old)
        self.no_staging()

    def test_module_entry_and_side_effect_free_import(self):
        self.source.write_text('{"id":"ROW","value":0}', encoding="utf-8")
        import_only = subprocess.run([sys.executable, "-B", "-c", "import feature_import"],
                                     capture_output=True, text=True, check=True)
        self.assertEqual(import_only.stdout + import_only.stderr, "")
        result = subprocess.run([sys.executable, "-B", "-m", "feature_import", str(self.source), str(self.output)],
                                capture_output=True, text=True, check=True)
        self.assertEqual(result.stdout.strip(), "published=1")
        self.assertEqual(result.stderr, "")
        self.no_staging()
