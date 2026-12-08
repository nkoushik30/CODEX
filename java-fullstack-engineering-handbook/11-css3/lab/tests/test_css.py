from pathlib import Path
import unittest


class CssChecks(unittest.TestCase):
    def test_responsive_and_keyboard_focus(self):
        css=Path(__file__).parents[1].joinpath("styles.css").read_text()
        self.assertIn("auto-fit",css); self.assertIn(":focus-visible",css); self.assertIn("outline",css)
    def test_reduced_motion_preference(self):
        css=Path(__file__).parents[1].joinpath("styles.css").read_text()
        self.assertIn("prefers-reduced-motion: reduce",css)


if __name__ == "__main__": unittest.main()
