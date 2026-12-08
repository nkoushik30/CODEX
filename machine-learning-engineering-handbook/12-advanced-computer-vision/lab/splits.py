def validate_group_split(splits):
    seen={}
    for split,groups in splits.items():
        for group in groups:
            if group in seen: raise ValueError(f'group {group!r} appears in {seen[group]} and {split}')
            seen[group]=split
    return True
def clip_duration(frame_count,fps):
    if frame_count<0 or fps<=0: raise ValueError('frame count nonnegative and fps positive required')
    return frame_count/fps
