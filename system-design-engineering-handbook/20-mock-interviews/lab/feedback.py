def validate_feedback(item):
    required={'timestamp','observed_behavior','impact','next_action'}
    if not required<=item.keys() or any(not item[k] for k in required): raise ValueError('feedback must be specific and actionable')
    return True
