def align_word_labels(word_ids,word_labels,ignore=-100):
    if any(i is not None and (i<0 or i>=len(word_labels)) for i in word_ids): raise ValueError('word index outside label sequence')
    out=[]; seen=set()
    for i in word_ids:
        if i is None or i in seen: out.append(ignore)
        else: out.append(word_labels[i]); seen.add(i)
    return out
def apply_attention_mask(losses,mask):
    if len(losses)!=len(mask) or not losses or not any(mask): raise ValueError('valid nonempty mask required')
    return sum(x for x,m in zip(losses,mask) if m)/sum(mask)
