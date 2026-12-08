export function reduceEntities(state, action) {
  switch (action.type) {
    case 'upsert':
      return { ...state, byId: { ...state.byId, [action.item.id]: action.item },
        ids: state.byId[action.item.id] ? state.ids : [...state.ids, action.item.id] };
    case 'remove': {
      if (!state.byId[action.id]) return state;
      const { [action.id]: removed, ...byId } = state.byId;
      return { byId, ids: state.ids.filter(id => id !== action.id) };
    }
    default: throw new TypeError('unknown entity action');
  }
}
