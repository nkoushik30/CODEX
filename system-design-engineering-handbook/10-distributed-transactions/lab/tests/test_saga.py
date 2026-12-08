import unittest
from saga import run_saga

class SagaTests(unittest.TestCase):
    def test_successful_workflow(self):
        result = run_saga([(lambda: 'a', lambda x: None), (lambda: 'b', lambda x: None)])
        self.assertEqual(result['status'], 'completed')
    def test_failure_compensates_reverse_order(self):
        calls = []
        result = run_saga([(lambda: 'one', lambda x: calls.append('undo-'+x)),
                           (lambda: 'two', lambda x: calls.append('undo-'+x)),
                           (lambda: (_ for _ in ()).throw(RuntimeError('fail')), lambda x: None)])
        self.assertEqual(calls, ['undo-two', 'undo-one'])
        self.assertEqual(result['status'], 'failed')
    def test_reports_compensation_error(self):
        def fail(_): raise RuntimeError('refund unavailable')
        result = run_saga([(lambda: 'payment', fail), (lambda: 1, lambda x: None),
                           (lambda: (_ for _ in ()).throw(RuntimeError('later')), lambda x: None)])
        self.assertEqual(result['compensation_errors'], ['refund unavailable'])
