def binary_metrics(tp,fp,fn):
    if min(tp,fp,fn)<0: raise ValueError('counts must be nonnegative')
    precision=tp/(tp+fp) if tp+fp else 0.0
    recall=tp/(tp+fn) if tp+fn else 0.0
    return {'precision':precision,'recall':recall}
def gate(score,minimum,safety_ok):
    if not 0<=score<=1 or not 0<=minimum<=1: raise ValueError('scores must be in [0,1]')
    return bool(safety_ok and score>=minimum)
