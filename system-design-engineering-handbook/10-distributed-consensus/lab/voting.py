def majority(replica_count):
    if replica_count < 1:
        raise ValueError('replica_count must be positive')
    return replica_count // 2 + 1


class VoteLedger:
    """Single-term teaching model: one voter records at most one candidate."""
    def __init__(self, voters):
        if len(set(voters)) != len(voters) or not voters:
            raise ValueError('voters must be a nonempty unique set')
        self.voters = set(voters)
        self.votes = {}

    def vote(self, voter, candidate):
        if voter not in self.voters or candidate not in self.voters:
            raise ValueError('unknown voter or candidate')
        if voter in self.votes and self.votes[voter] != candidate:
            return False
        self.votes[voter] = candidate
        return True

    def elected(self, candidate):
        return sum(choice == candidate for choice in self.votes.values()) >= majority(len(self.voters))
