export function budgetViolations(metrics, limits) {
  const violations = [];
  for (const [name, limit] of Object.entries(limits)) {
    const value = metrics[name];
    if (typeof value !== 'number' || !Number.isFinite(value) || value < 0) {
      violations.push(`${name}:missing-or-invalid`);
    } else if (value > limit) violations.push(`${name}:over-budget`);
  }
  return violations;
}
