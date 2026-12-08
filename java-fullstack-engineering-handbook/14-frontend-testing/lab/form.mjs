export function validateRegistration({ email, password }) {
  const errors = {};
  if (typeof email !== 'string' || !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email.trim())) errors.email = 'Enter a valid email';
  if (typeof password !== 'string' || password.length < 12) errors.password = 'Use at least 12 characters';
  return errors;
}
