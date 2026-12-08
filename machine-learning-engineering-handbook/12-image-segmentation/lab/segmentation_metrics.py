def per_class_scores(truth,prediction,classes):
    if len(truth)!=len(prediction) or not truth: raise ValueError('nonempty equal-length arrays required')
    out={}
    for c in classes:
        tp=sum(a==c and b==c for a,b in zip(truth,prediction))
        fp=sum(a!=c and b==c for a,b in zip(truth,prediction))
        fn=sum(a==c and b!=c for a,b in zip(truth,prediction))
        union=tp+fp+fn
        out[c]={'iou':None if union==0 else tp/union,'dice':None if 2*tp+fp+fn==0 else 2*tp/(2*tp+fp+fn)}
    return out
