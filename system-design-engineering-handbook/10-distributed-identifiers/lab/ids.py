class IdGenerator:
    def __init__(self, worker_id, *, worker_bits=4, sequence_bits=4, epoch_ms=0):
        if worker_bits < 1 or sequence_bits < 1 or not 0 <= worker_id < 2**worker_bits:
            raise ValueError('invalid worker configuration')
        self.worker_id, self.worker_bits, self.sequence_bits = worker_id, worker_bits, sequence_bits
        self.epoch_ms, self.last_ms, self.sequence = epoch_ms, -1, 0

    def next_id(self, now_ms):
        if now_ms < self.epoch_ms or now_ms < self.last_ms:
            raise ValueError('clock before epoch or moved backward')
        if now_ms == self.last_ms:
            self.sequence += 1
            if self.sequence >= 2**self.sequence_bits: raise OverflowError('sequence exhausted for timestamp')
        else:
            self.last_ms, self.sequence = now_ms, 0
        timestamp = now_ms - self.epoch_ms
        return (timestamp << (self.worker_bits+self.sequence_bits)) | (self.worker_id << self.sequence_bits) | self.sequence
