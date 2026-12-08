import unittest
from dataclasses import FrozenInstanceError
from unittest.mock import patch

from examples.fitted_functions import Fit, apply_samples, clip, fit_standardizer, make_batch_counter


class FunctionChecks(unittest.TestCase):
    def test_training_statistics_and_held_value(self):
        fit, transform = fit_standardizer(iter([1., 3.]))
        self.assertEqual(fit, Fit(2, 2., 1.))
        self.assertEqual(apply_samples(transform, 1., 3., 9.), [-1., 1., 7.])
        self.assertEqual(fit.mean, 2.)

    def test_constant_fallback(self):
        fit, transform = fit_standardizer([2., 2.])
        self.assertEqual(fit.scale, 1.)
        self.assertEqual(transform(3.), 1.)

    def test_fits_are_independent(self):
        source = [1., 3.]
        fit, left = fit_standardizer(source)
        source[:] = [9., 11.]
        _, right = fit_standardizer(source)
        self.assertEqual(left(3.), 1.)
        self.assertEqual(right(3.), -7.)
        with self.assertRaises(FrozenInstanceError):
            setattr(fit, "scale", 4.)

    def test_argument_binding(self):
        with self.assertRaises(TypeError):
            fit_standardizer(samples=[1., 3.])
        with self.assertRaises(TypeError):
            fit_standardizer([1., 3.], 0.01)
        with self.assertRaises(TypeError):
            apply_samples(clip, 8., extra=3)

    def test_variadic_forwarding(self):
        self.assertEqual(apply_samples(clip, -8., 0., 8., limit=2.), [-2., 0., 2.])
        self.assertEqual(apply_samples(clip, 8.), [1.])
        with patch("examples.fitted_functions._finite") as convert:
            self.assertEqual(apply_samples(clip), [])
            convert.assert_not_called()

    def test_invalid_training_and_minimum(self):
        for rows in ([], [True], [10**400], [float('nan')], [float('inf')]):
            with self.subTest(rows=rows), self.assertRaises(ValueError):
                fit_standardizer(rows)
        with self.assertRaises(ValueError):
            fit_standardizer([1], minimum_scale=1e-15)

    def test_invalid_serving_values(self):
        _, transform = fit_standardizer([1, 3])
        for value in (False, None, "0", float('inf'), 10**400):
            with self.subTest(value=value), self.assertRaises(ValueError):
                transform(value)

    def test_counter_scope(self):
        first = make_batch_counter()
        second = make_batch_counter()
        self.assertEqual(first(3), (1, 3))
        self.assertEqual(second(0), (1, 0))
        with self.assertRaises(ValueError):
            first(False)
        self.assertEqual(first(2), (2, 5))
        self.assertEqual(second(1), (2, 1))
