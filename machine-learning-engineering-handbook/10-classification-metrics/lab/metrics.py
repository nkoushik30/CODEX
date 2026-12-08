import numpy as np


def confusion(actual,predicted):
    y=np.asarray(actual); p=np.asarray(predicted)
    if y.ndim!=1 or p.shape!=y.shape or y.size==0 or not set(np.unique(y)).issubset({0,1}) or not set(np.unique(p)).issubset({0,1}): raise ValueError("aligned binary vectors required")
    tp=int(np.sum((y==1)&(p==1))); fp=int(np.sum((y==0)&(p==1))); tn=int(np.sum((y==0)&(p==0))); fn=int(np.sum((y==1)&(p==0)))
    return {"tp":tp,"fp":fp,"tn":tn,"fn":fn}


def classification_metrics(actual,predicted):
    c=confusion(actual,predicted); tp,fp,tn,fn=(c[k] for k in ("tp","fp","tn","fn"))
    precision=tp/(tp+fp) if tp+fp else 0.0; recall=tp/(tp+fn) if tp+fn else 0.0
    specificity=tn/(tn+fp) if tn+fp else 0.0
    f1=2*precision*recall/(precision+recall) if precision+recall else 0.0
    return {**c,"precision":precision,"recall":recall,"specificity":specificity,"f1":f1,"balanced_accuracy":(recall+specificity)/2}
