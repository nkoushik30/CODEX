class InMemoryQueue:
    def __init__(self):
        self._messages = {}
        self._next_id = 1

    def publish(self, payload):
        message_id = self._next_id
        self._next_id += 1
        self._messages[message_id] = payload
        return message_id

    def deliver(self, message_id):
        if message_id not in self._messages: raise KeyError(message_id)
        return {'id': message_id, 'payload': self._messages[message_id]}

    def acknowledge(self, message_id):
        if message_id not in self._messages: return False
        del self._messages[message_id]
        return True
