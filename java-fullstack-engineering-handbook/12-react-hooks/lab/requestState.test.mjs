import test from 'node:test';
import assert from 'node:assert/strict';
import { requestReducer } from './requestState.mjs';

test('accepts result for active request', () => {
  const loading = requestReducer({ status: 'idle' }, { type: 'start', requestId: 2 });
  assert.deepEqual(requestReducer(loading, { type: 'success', requestId: 2, data: ['ok'] }), { status: 'success', data: ['ok'] });
});
test('ignores stale completion after newer request starts', () => {
  let state = requestReducer({ status: 'idle' }, { type: 'start', requestId: 1 });
  state = requestReducer(state, { type: 'start', requestId: 2 });
  assert.equal(requestReducer(state, { type: 'success', requestId: 1, data: ['old'] }), state);
});
test('rejects unknown action', () => assert.throws(() => requestReducer({}, { type: 'bad' }), TypeError));
