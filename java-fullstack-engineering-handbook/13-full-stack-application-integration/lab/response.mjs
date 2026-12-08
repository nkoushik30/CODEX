export function classifyResponse(status, body, contentType = '') {
  if (!Number.isInteger(status) || status < 100 || status > 599) throw new RangeError('invalid HTTP status');
  if (status === 204) return { kind: 'empty-success' };
  if (status < 200 || status >= 300) return { kind: 'http-error', status };
  if (!contentType.toLowerCase().includes('application/json')) return { kind: 'invalid-response' };
  if (typeof body !== 'object' || body === null || Array.isArray(body)) return { kind: 'invalid-response' };
  return { kind: 'success', body };
}
