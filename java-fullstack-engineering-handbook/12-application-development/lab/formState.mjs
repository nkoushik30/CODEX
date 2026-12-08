export function transition(state, action) {
  switch (action.type) {
    case 'submit':
      return state.status === 'pending' ? state : { status: 'pending', requestId: action.requestId };
    case 'success':
      return state.status === 'pending' && state.requestId === action.requestId
        ? { status: 'success', receipt: action.receipt } : state;
    case 'failure':
      return state.status === 'pending' && state.requestId === action.requestId
        ? { status: 'error', message: action.message } : state;
    default: throw new TypeError('unknown form action');
  }
}
