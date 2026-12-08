// Parse only supported view state from a URL query string. Unknown keys are discarded.
export function parseQueryState(search) {
  if (typeof search !== 'string') throw new TypeError('search must be a string');
  const params = new URLSearchParams(search.startsWith('?') ? search.slice(1) : search);
  const rawPage = params.get('page');
  const page = rawPage === null ? 1 : Number(rawPage);
  if (!Number.isSafeInteger(page) || page < 1 || page > 10000) {
    throw new RangeError('page must be an integer between 1 and 10000');
  }
  const rawSort = params.get('sort') ?? 'newest';
  if (!['newest', 'oldest', 'name'].includes(rawSort)) throw new RangeError('unsupported sort');
  const query = (params.get('q') ?? '').trim();
  if (query.length > 120) throw new RangeError('query is too long');
  return Object.freeze({ page, sort: rawSort, query });
}

export function serializeQueryState(state) {
  const parsed = parseQueryState(new URLSearchParams({
    page: String(state.page), sort: state.sort, q: state.query
  }).toString());
  const params = new URLSearchParams();
  if (parsed.page !== 1) params.set('page', String(parsed.page));
  if (parsed.sort !== 'newest') params.set('sort', parsed.sort);
  if (parsed.query) params.set('q', parsed.query);
  return params.toString();
}
