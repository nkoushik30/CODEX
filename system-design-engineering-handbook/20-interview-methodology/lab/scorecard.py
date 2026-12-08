CRITERIA={'requirements','estimates','architecture','tradeoffs','reliability','security','communication'}
def scorecard(scores):
    if set(scores)!=CRITERIA or any(not isinstance(v,int) or not 1<=v<=5 for v in scores.values()): raise ValueError('score each criterion from 1 to 5')
    return sum(scores.values())/len(scores)
