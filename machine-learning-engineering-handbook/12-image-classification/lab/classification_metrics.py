def confusion_matrix(truth, prediction, labels):
    labels=list(labels); index={x:i for i,x in enumerate(labels)}
    if len(index)!=len(labels): raise ValueError('labels must be unique')
    if len(truth)!=len(prediction): raise ValueError('length mismatch')
    m=[[0 for _ in labels] for _ in labels]
    for y,p in zip(truth,prediction):
        if y not in index or p not in index: raise ValueError('unknown label')
        m[index[y]][index[p]]+=1
    return m

def macro_f1(matrix):
    if not matrix or any(len(row)!=len(matrix) for row in matrix): raise ValueError('square matrix required')
    scores=[]
    for i in range(len(matrix)):
        tp=matrix[i][i]; fp=sum(row[i] for row in matrix)-tp; fn=sum(matrix[i])-tp
        denom=2*tp+fp+fn; scores.append(0.0 if denom==0 else 2*tp/denom)
    return sum(scores)/len(scores)

def threshold_decision(score, threshold):
    if not 0<=score<=1 or not 0<=threshold<=1: raise ValueError('scores and thresholds must be in [0,1]')
    return score>=threshold
