import test from 'node:test';
import assert from 'node:assert/strict';
import { transition } from './formState.mjs';

test('blocks duplicate submit while pending', () => {
  const pending = transition({ status: 'idle' }, { type: 'submit', requestId: 1 });
  assert.equal(transition(pending, { type: 'submit', requestId: 2 }), pending);
});
test('accepts only matching response', () => {
  const pending = { status: 'pending', requestId: 3 };
  assert.equal(transition(pending, { type: 'success', requestId: 2, receipt: 'x' }), pending);
  assert.deepEqual(transition(pending, { type: 'success', requestId: 3, receipt: 'x' }), { status: 'success', receipt: 'x' });
});
test('handles failure and rejects unknown action', () => {
  assert.equal(transition({ status: 'pending', requestId: 1 }, { type: 'failure', requestId: 1, message: 'offline' }).status, 'error');
  assert.throws(() => transition({}, { type: 'bad' }), TypeError);
});
