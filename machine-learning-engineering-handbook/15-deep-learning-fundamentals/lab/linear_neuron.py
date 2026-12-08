def loss_and_grad(x,y,w,b):
    if not x or len(x)!=len(y): raise ValueError('equal nonempty examples required')
    errors=[w*a+b-t for a,t in zip(x,y)]
    loss=sum(e*e for e in errors)/len(errors)
    dw=2*sum(e*a for e,a in zip(errors,x))/len(x)
    db=2*sum(errors)/len(x)
    return loss,dw,db
def step(x,y,w,b,learning_rate):
    if learning_rate<=0: raise ValueError('learning rate must be positive')
    loss,dw,db=loss_and_grad(x,y,w,b)
    return loss,w-learning_rate*dw,b-learning_rate*db
