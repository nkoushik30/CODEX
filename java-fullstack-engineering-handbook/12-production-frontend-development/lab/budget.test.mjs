import test from 'node:test';
import assert from 'node:assert/strict';
import { budgetViolations } from './budget.mjs';

test('accepts metrics at or under limits', () => assert.deepEqual(budgetViolations({ lcp: 2, js: 180 }, { lcp: 2.5, js: 200 }), []));
test('reports over-budget and missing data', () => assert.deepEqual(budgetViolations({ lcp: 3 }, { lcp: 2.5, cls: 0.1 }), ['lcp:over-budget', 'cls:missing-or-invalid']));
test('rejects negative and nonfinite metrics', () => assert.deepEqual(budgetViolations({ size: Infinity }, { size: 100 }), ['size:missing-or-invalid']));
