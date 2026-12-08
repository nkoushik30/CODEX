def masked_accuracy(truth,prediction,mask):
    if not (len(truth)==len(prediction)==len(mask)) or not truth: raise ValueError('equal nonempty inputs required')
    active=[(a==b) for a,b,m in zip(truth,prediction,mask) if m]
    if not active: raise ValueError('mask selects no tokens')
    return sum(active)/len(active)
def pad(sequence,length,pad_value=0):
    if len(sequence)>length: raise ValueError('sequence exceeds length')
    return list(sequence)+[pad_value]*(length-len(sequence))
