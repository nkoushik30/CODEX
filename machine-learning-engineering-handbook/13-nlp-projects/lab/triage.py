def confusion(truth,scores,threshold):
    if len(truth)!=len(scores) or not truth or not 0<=threshold<=1: raise ValueError('invalid inputs')
    tp=fp=tn=fn=0
    for y,s in zip(truth,scores):
        if y not in (0,1) or not 0<=s<=1: raise ValueError('binary labels and [0,1] scores required')
        pred=int(s>=threshold)
        if y and pred: tp+=1
        elif not y and pred: fp+=1
        elif y: fn+=1
        else: tn+=1
    return {'tp':tp,'fp':fp,'tn':tn,'fn':fn}
def expected_cost(matrix,false_positive_cost,false_negative_cost):
    if min(false_positive_cost,false_negative_cost)<0: raise ValueError('costs must be nonnegative')
    return matrix['fp']*false_positive_cost+matrix['fn']*false_negative_cost
