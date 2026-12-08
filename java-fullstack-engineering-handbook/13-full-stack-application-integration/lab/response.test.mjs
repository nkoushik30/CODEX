import test from 'node:test';
import assert from 'node:assert/strict';
import { classifyResponse } from './response.mjs';

test('distinguishes JSON success from no-content', () => {
  assert.deepEqual(classifyResponse(200, { id: 2 }, 'application/json'), { kind: 'success', body: { id: 2 } });
  assert.deepEqual(classifyResponse(204, null), { kind: 'empty-success' });
});
test('reports HTTP and malformed contract errors', () => {
  assert.deepEqual(classifyResponse(503, {}, 'application/json'), { kind: 'http-error', status: 503 });
  assert.deepEqual(classifyResponse(200, null, 'application/json'), { kind: 'invalid-response' });
});
test('rejects invalid status', () => assert.throws(() => classifyResponse(999, {}), RangeError));
