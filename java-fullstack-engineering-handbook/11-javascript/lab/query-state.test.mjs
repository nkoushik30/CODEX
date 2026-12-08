import test from 'node:test';
import assert from 'node:assert/strict';
import { parseQueryState, serializeQueryState } from './query-state.mjs';

test('parses supported state and ignores unknown parameters', () => {
  assert.deepEqual(parseQueryState('?page=4&sort=name&q=tea&admin=true'), { page: 4, sort: 'name', query: 'tea' });
});
test('uses defaults and serializes in canonical parameter order', () => {
  assert.equal(serializeQueryState({ page: 1, sort: 'newest', query: '' }), '');
  assert.equal(serializeQueryState({ page: 3, sort: 'oldest', query: 'green tea' }), 'page=3&sort=oldest&q=green+tea');
});
test('rejects malformed page, sort, and oversized query', () => {
  assert.throws(() => parseQueryState('?page=1.5'), RangeError);
  assert.throws(() => parseQueryState('?sort=admin'), RangeError);
  assert.throws(() => parseQueryState(`?q=${'x'.repeat(121)}`), RangeError);
});
