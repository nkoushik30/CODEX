import unittest

from message_consumer import ConsumerState, Message


class ConsumerTests(unittest.TestCase):
    def test_redelivery_does_not_repeat_effect(self):
        state = ConsumerState.empty()
        message = Message("m-1", 7)
        self.assertTrue(state.handle(message))
        self.assertFalse(state.handle(message))
        self.assertEqual(state.total, 7)

    def test_distinct_messages_apply_independently(self):
        state = ConsumerState.empty()
        self.assertTrue(state.handle(Message("m-1", 3)))
        self.assertTrue(state.handle(Message("m-2", -1)))
        self.assertEqual(state.total, 2)

    def test_empty_id_rejected(self):
        with self.assertRaises(ValueError):
            ConsumerState.empty().handle(Message("", 1))


if __name__ == "__main__":
    unittest.main()
