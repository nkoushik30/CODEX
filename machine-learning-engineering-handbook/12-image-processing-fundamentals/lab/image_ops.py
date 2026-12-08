import numpy as np


def validate_rgb(image):
    arr = np.asarray(image)
    if arr.ndim != 3 or arr.shape[2] != 3 or arr.size == 0:
        raise ValueError('expected nonempty HWC RGB image')
    if arr.dtype != np.uint8:
        raise ValueError('expected uint8 pixels')
    return arr


def center_crop_scale(image, height, width):
    arr = validate_rgb(image)
    if height < 1 or width < 1 or height > arr.shape[0] or width > arr.shape[1]:
        raise ValueError('crop dimensions must fit image')
    top, left = (arr.shape[0]-height)//2, (arr.shape[1]-width)//2
    crop = arr[top:top+height, left:left+width]
    return crop.astype(np.float32) / 255.0
