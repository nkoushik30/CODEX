def choose_replica(commit_position, replica_positions, *, max_lag=0):
    """Choose the freshest eligible replica, or primary when none meets the lag bound."""
    if commit_position < 0 or max_lag < 0 or any(p < 0 for p in replica_positions):
        raise ValueError("positions and max_lag must be nonnegative")
    eligible = [p for p in replica_positions if 0 <= commit_position - p <= max_lag]
    return max(eligible) if eligible else None
