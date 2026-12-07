import subprocess
import sys
import tempfile
import unittest
from pathlib import Path

from PIL import Image


class CompareCardTest(unittest.TestCase):
    def setUp(self):
        directory = tempfile.TemporaryDirectory()
        self.addCleanup(directory.cleanup)
        self.path = Path(directory.name)
        self.reference = self.path / "reference.png"
        self.actual = self.path / "actual.png"
        self.diff = self.path / "diff.png"
        Image.new("RGB", (2, 2), "white").save(self.reference)

    def compare(self, *options):
        return subprocess.run(
            [sys.executable, str(Path(__file__).with_name("compare_card.py")),
             str(self.reference), str(self.actual), *options],
            cwd=self.path, capture_output=True, text=True,
        )

    def test_score_and_diff_use_per_pixel_tolerance(self):
        image = Image.new("RGB", (2, 2), "white")
        image.putpixel((0, 0), (247, 255, 255))
        image.putpixel((1, 1), (246, 255, 255))
        image.save(self.actual)
        result = self.compare()
        self.assertEqual(result.returncode, 0, result.stderr)
        self.assertIn("75.0%", result.stdout)
        with Image.open(self.diff) as diff:
            self.assertNotEqual(diff.getpixel((0, 0)), (255, 0, 0))
            self.assertEqual(diff.getpixel((1, 1)), (255, 0, 0))

    def test_invisible_color_does_not_count(self):
        Image.new("RGBA", (2, 2), (5, 60, 30, 0)).save(self.actual)
        result = self.compare()
        self.assertEqual(result.returncode, 0, result.stderr)
        self.assertIn("100.0%", result.stdout)

    def test_size_mismatch_is_not_resized(self):
        Image.new("RGB", (2, 3), "white").save(self.actual)
        result = self.compare()
        self.assertNotEqual(result.returncode, 0)
        self.assertIn("2x3", result.stderr)
        self.assertFalse(self.diff.exists())

    def test_rejects_non_png_content(self):
        Image.new("RGB", (2, 2), "white").save(self.actual, format="JPEG")
        result = self.compare()
        self.assertNotEqual(result.returncode, 0)
        self.assertIn("PNG", result.stderr)
        self.assertFalse(self.diff.exists())

    def test_output_cannot_overwrite_input(self):
        self.actual.write_bytes(self.reference.read_bytes())
        before = self.actual.read_bytes()
        result = self.compare("--diff", str(self.actual))
        self.assertNotEqual(result.returncode, 0)
        self.assertIn("overwrite", result.stderr)
        self.assertEqual(self.actual.read_bytes(), before)
