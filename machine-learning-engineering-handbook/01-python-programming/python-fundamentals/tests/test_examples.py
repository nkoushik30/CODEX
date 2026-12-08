import contextlib
import io
import json
import tempfile
import unittest
from pathlib import Path

from examples.binding_demo import run_demo
from examples.bytecode_demo import make_scale
from examples.profile_batch import (
    MAX_LINE_BYTES,
    BatchFormatError,
    Profile,
    main,
    profile_values,
    read_latencies,
)


class BindingTests(unittest.TestCase):
    def test_aliasing_and_snapshot(self):
        self.assertEqual(run_demo(), (["latency_ms", "bytes"], ["latency_ms"], ["errors"]))

    def test_compiled_scale(self):
        scale = make_scale()
        self.assertEqual(scale(4), 8)
        self.assertEqual(scale(4, factor=3), 12)
        self.assertEqual(scale.__defaults__, (2,))
        self.assertEqual(scale.__code__.co_argcount, 2)


class ProfileTests(unittest.TestCase):
    def setUp(self):
        temporary = tempfile.TemporaryDirectory()
        self.addCleanup(temporary.cleanup)
        self.path = Path(temporary.name) / "batch.jsonl"

    def test_read_and_summarize(self):
        self.path.write_bytes(b'{"latency_ms":12}\n\n{"latency_ms":32}')
        self.assertEqual(profile_values(read_latencies(self.path)), Profile(2, 12, 32, 22.0))

    def test_empty(self):
        self.assertEqual(profile_values(iter([])), Profile(0, None, None, None))

    def test_invalid_shapes_and_types(self):
        for record in ([], {}, {"latency_ms": 1, "other": 2}, {"latency_ms": True},
                       {"latency_ms": 5.0}, {"latency_ms": -1}, {"latency_ms": 1_000_001}):
            with self.subTest(record=record):
                self.path.write_text(json.dumps(record), encoding="utf-8")
                with self.assertRaisesRegex(BatchFormatError, r"line 1:"):
                    list(read_latencies(self.path))

    def test_malformed_or_oversized_record(self):
        for content, message in ((b'\xff', "invalid UTF-8 or JSON"),
                                 (b'{', "invalid UTF-8 or JSON"),
                                 (b'{"latency_ms":1,"latency_ms":2}', "invalid UTF-8 or JSON"),
                                 (b' ' * MAX_LINE_BYTES + b'\n', "exceeds byte limit")):
            with self.subTest(message=message):
                self.path.write_bytes(content)
                with self.assertRaisesRegex(BatchFormatError, message):
                    list(read_latencies(self.path))

    def test_cli_does_not_emit_partial_summary(self):
        self.path.write_bytes(b'{"latency_ms":3}\n{"latency_ms":false}\n')
        out, err = io.StringIO(), io.StringIO()
        with contextlib.redirect_stdout(out), contextlib.redirect_stderr(err):
            self.assertEqual(main([str(self.path)]), 1)
        self.assertEqual(out.getvalue(), "")
        self.assertIn("line 2", err.getvalue())
        self.assertNotIn("false", err.getvalue())

    def test_cli_success_and_missing_file(self):
        out, err = io.StringIO(), io.StringIO()
        with contextlib.redirect_stdout(out), contextlib.redirect_stderr(err):
            self.assertEqual(main([str(self.path)]), 1)
            self.path.write_bytes(b'{"latency_ms":7}')
            self.assertEqual(main([str(self.path)]), 0)
        self.assertEqual(json.loads(out.getvalue()), {
            "count": 1, "minimum_ms": 7, "maximum_ms": 7, "mean_ms": 7.0,
        })
        self.assertEqual(err.getvalue().strip(), "Could not read batch file")


if __name__ == "__main__":
    unittest.main()
