import test from 'node:test';
import assert from 'node:assert/strict';
import { reduceEntities } from './entities.mjs';

test('upserts without duplicating ids and preserves prior state', () => {
  const original = { ids: [], byId: {} };
  const one = reduceEntities(original, { type: 'upsert', item: { id: 'a', value: 1 } });
  const two = reduceEntities(one, { type: 'upsert', item: { id: 'a', value: 2 } });
  assert.deepEqual(two.ids, ['a']);
  assert.equal(two.byId.a.value, 2);
  assert.deepEqual(original, { ids: [], byId: {} });
});
test('removes known item and ignores missing item', () => {
  const state = { ids: ['x'], byId: { x: { id: 'x' } } };
  assert.deepEqual(reduceEntities(state, { type: 'remove', id: 'missing' }), state);
  assert.deepEqual(reduceEntities(state, { type: 'remove', id: 'x' }), { ids: [], byId: {} });
});
test('rejects unknown action', () => assert.throws(() => reduceEntities({}, { type: 'bad' }), TypeError));
