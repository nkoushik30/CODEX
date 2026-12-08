class OrderWorkflow:
    """Local failure model for outbox publication and idempotent SQS consumption."""
    def __init__(self):
        self.outbox = []
        self.published = []
        self.processed = set()
        self.status = {}

    def create(self, event_id, order_id):
        self.status[order_id] = 'PENDING'
        self.outbox.append((event_id, order_id))

    def publish_one(self, fail_after_publish=False):
        for event in self.outbox:
            self.published.append(event)
            if fail_after_publish:
                return False  # publisher crash before marking row; next poll republishes
            self.outbox.remove(event)
            return True
        return False

    def consume(self, event):
        event_id, order_id = event
        if event_id in self.processed:
            return False
        self.processed.add(event_id)
        self.status[order_id] = 'PROCESSING'
        return True
