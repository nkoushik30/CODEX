class FencingIssuer:
    def __init__(self):
        self._last_issued = 0
        self._last_accepted = 0

    def acquire_token(self):
        self._last_issued += 1
        return self._last_issued

    def accept_write(self, token):
        if token < self._last_accepted:
            return False
        self._last_accepted = token
        return True
