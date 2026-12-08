class LamportClock:
    def __init__(self, node_id):
        if not node_id: raise ValueError('node id must be nonempty')
        self.node_id = node_id
        self.value = 0

    def tick(self):
        self.value += 1
        return self.value

    def receive(self, remote_value):
        if remote_value < 0: raise ValueError('remote clock must be nonnegative')
        self.value = max(self.value, remote_value) + 1
        return self.value

    def order_key(self):
        return self.value, self.node_id
