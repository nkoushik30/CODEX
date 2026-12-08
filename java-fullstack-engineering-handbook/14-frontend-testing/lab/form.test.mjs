import test from 'node:test';
import assert from 'node:assert/strict';
import { validateRegistration } from './form.mjs';

test('accepts valid values and trims email for validation', () => {
  assert.deepEqual(validateRegistration({ email: ' user@example.com ', password: 'long-password' }), {});
});
test('reports each invalid field independently', () => {
  assert.deepEqual(validateRegistration({ email: 'broken', password: 'short' }), { email: 'Enter a valid email', password: 'Use at least 12 characters' });
});
test('handles missing and wrong-type values', () => assert.equal(Object.keys(validateRegistration({})).length, 2));
