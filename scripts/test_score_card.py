import os
import subprocess
import sys
import tempfile
import unittest
from pathlib import Path

from PIL import Image


class ScoreCardTest(unittest.TestCase):
    def test_render_is_scored_and_report_contains_the_diff(self):
        self.run_score(fail=False)

    def test_render_failure_does_not_score_or_publish_a_report(self):
        self.run_score(fail=True)

    def test_each_extra_card_uses_its_own_preview_and_reference(self):
        for card, file in (("weather", "WeatherCardPractice"), ("delivery", "DeliveryCardPractice")):
            with self.subTest(card=card):
                self.run_score(fail=False, card=card, preview=file)

    def run_score(self, fail, card=None, preview="MusicCardPractice"):
        source = Path(__file__).resolve().parent
        with tempfile.TemporaryDirectory() as directory:
            root = Path(directory) / "workshop with spaces"
            scripts = root / "scripts"
            scripts.mkdir(parents=True)
            for name in ("score_card.py", "compare_card.py"):
                origin = source / name
                if origin.exists():
                    (scripts / name).write_bytes(origin.read_bytes())
            cards = root / "app/src/main/java/dev/lessons/compose/workshop/cards"
            cards.mkdir(parents=True)
            Image.new("RGB", (2, 2), "black" if card else "white").save(cards / "music-card.png")
            if card:
                Image.new("RGB", (2, 2), "white").save(cards / f"{card}-card.png")
            renderer = Path(directory) / "android"
            renderer.write_text(
                f"#!{sys.executable}\n"
                "import sys\nfrom PIL import Image\n"
                "from pathlib import Path\n"
                "assert sys.argv[1:3] == ['studio', 'render-compose-preview']\n"
                "assert Path(sys.argv[sys.argv.index('--project') + 1]) == Path.cwd()\n"
                f"assert Path(sys.argv[-2]) == Path({str(cards / (preview + '.kt'))!r}).resolve()\n"
                f"assert sys.argv[-1] == '{preview}Preview'\n"
                "path = sys.argv[sys.argv.index('--output-image-file') + 1]\n"
                "image = Image.new('RGB', (2, 2), 'white')\n"
                "image.putpixel((0, 0), (0, 0, 0))\nimage.save(path)\n"
                f"sys.exit({2 if fail else 0})\n"
            )
            renderer.chmod(0o755)
            result = subprocess.run(
                [sys.executable, str(scripts / "score_card.py"), "--no-open"] +
                (["--card", card] if card else []),
                cwd=directory, capture_output=True, text=True,
                env={**os.environ, "PATH": f"{directory}{os.pathsep}{os.environ['PATH']}"},
            )
            reports = list((root / "build/card-score").glob("*/index.html"))
            if fail:
                self.assertIn("Preview render", result.stderr)
                self.assertNotEqual(result.returncode, 0)
                self.assertNotIn("75.0%", result.stdout)
                self.assertEqual(reports, [])
            else:
                self.assertEqual(result.returncode, 0, result.stderr)
                self.assertIn("75.0%", result.stdout)
                self.assertEqual(len(reports), 1)
                self.assertIn('src="diff.png"', reports[0].read_text())
                with Image.open(reports[0].with_name("diff.png")) as diff:
                    self.assertEqual(diff.getpixel((0, 0)), (255, 0, 0))
