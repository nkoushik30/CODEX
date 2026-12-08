_ALLOWED={"GET","POST","PUT","PATCH","DELETE"}


def validate_operation(method,path,page_size=None):
    if method not in _ALLOWED or not path.startswith("/") or " " in path: raise ValueError("invalid operation shape")
    if page_size is not None and not 1<=page_size<=100: raise ValueError("page size outside 1..100")
    return method,path
