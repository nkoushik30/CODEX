def forward_folds(timestamps, *, n_splits=3, gap=0):
    """Return expanding train and forward validation index lists."""
    times = list(timestamps)
    if n_splits < 2 or gap < 0:
        raise ValueError("n_splits must be >= 2 and gap nonnegative")
    if len(times) < n_splits + 1:
        raise ValueError("not enough observations")
    if any(times[i] > times[i + 1] for i in range(len(times) - 1)):
        raise ValueError("timestamps must be sorted")
    first = len(times) // (n_splits + 1)
    width = (len(times) - first) // n_splits
    folds = []
    for fold in range(n_splits):
        start = first + fold * width
        stop = len(times) if fold == n_splits - 1 else start + width
        train_stop = start - gap
        if train_stop <= 0:
            raise ValueError("gap leaves no training observations")
        folds.append((list(range(train_stop)), list(range(start, stop))))
    return folds
