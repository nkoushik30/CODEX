def area(box):
    x1,y1,x2,y2=box
    if x2<x1 or y2<y1: raise ValueError('unordered coordinates')
    return (x2-x1)*(y2-y1)
def iou(a,b):
    inter=max(0,min(a[2],b[2])-max(a[0],b[0]))*max(0,min(a[3],b[3])-max(a[1],b[1]))
    union=area(a)+area(b)-inter
    return 0.0 if union==0 else inter/union
def greedy_nms(boxes,scores,threshold):
    if len(boxes)!=len(scores) or not 0<=threshold<=1: raise ValueError('invalid inputs')
    keep=[]
    for i in sorted(range(len(scores)),key=lambda x:(-scores[x],x)):
        if all(iou(boxes[i],boxes[j])<=threshold for j in keep): keep.append(i)
    return keep
