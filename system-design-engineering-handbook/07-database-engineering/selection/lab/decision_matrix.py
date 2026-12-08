"""Transparent weighted-score calculator for a human-reviewed DB decision."""


def rank(options, weights):
    if not options or not weights or any(v < 0 for v in weights.values()) or sum(weights.values()) <= 0:
        raise ValueError("options and non-negative positive-sum weights required")
    scored=[]
    for name,capabilities in options.items():
        if set(capabilities) != set(weights): raise ValueError("each option must score every criterion")
        if any(not 0 <= score <= 5 for score in capabilities.values()): raise ValueError("scores must be 0..5")
        score=sum(capabilities[k]*weights[k] for k in weights)/sum(weights.values())
        scored.append((name,score))
    return sorted(scored,key=lambda row:(-row[1],row[0]))
