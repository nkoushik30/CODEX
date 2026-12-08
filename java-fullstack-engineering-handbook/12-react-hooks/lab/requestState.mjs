export function requestReducer(state, action) {
  switch (action.type) {
    case 'start': return { status: 'loading', requestId: action.requestId };
    case 'success':
      return state.status === 'loading' && state.requestId === action.requestId
        ? { status: 'success', data: action.data }
        : state;
    case 'failure':
      return state.status === 'loading' && state.requestId === action.requestId
        ? { status: 'error', message: action.message }
        : state;
    default: throw new TypeError('unknown request action');
  }
}
