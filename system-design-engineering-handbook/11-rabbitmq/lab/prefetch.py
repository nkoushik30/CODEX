class DeliveryWindow:
    def __init__(self, prefetch):
        if prefetch < 1: raise ValueError('prefetch must be positive')
        self.prefetch = prefetch
        self.unacked = set()

    def deliver(self, message_id):
        if message_id in self.unacked or len(self.unacked) >= self.prefetch: return False
        self.unacked.add(message_id)
        return True

    def acknowledge(self, message_id):
        if message_id not in self.unacked: return False
        self.unacked.remove(message_id)
        return True
