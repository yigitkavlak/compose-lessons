"""Render and score the workshop card without a manual screenshot."""

import argparse
import html
import os
import shutil
import subprocess
import sys
import tempfile
import webbrowser
from pathlib import Path

CARDS = {
    "music": ("MusicCardPractice", "Mini müzik kartı"),
    "weather": ("WeatherCardPractice", "Hava durumu kartı"),
    "delivery": ("DeliveryCardPractice", "Kargo durum kartı"),
}


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--card", choices=CARDS, default="music")
    parser.add_argument("--no-open", action="store_true", help="Do not open the HTML report")
    args = parser.parse_args()

    root = Path(__file__).resolve().parents[1]
    local_android = Path.home() / ".local" / "bin" / ("android.exe" if os.name == "nt" else "android")
    android = shutil.which("android")
    if not android and local_android.is_file():
        android = str(local_android)
    if not android:
        parser.exit(2, "Android CLI bulunamadı. Android CLI’ı kurup PATH’e ekleyin.\n")

    try:
        import PIL  # noqa: F401 — check before starting the render
    except ImportError:
        parser.exit(2, f'Pillow bulunamadı. Kurulum: "{sys.executable}" -m pip install Pillow\n')

    output = root / "build" / "card-score"
    output.mkdir(parents=True, exist_ok=True)
    run = Path(tempfile.mkdtemp(prefix="run-", dir=output))
    actual = run / "my-card.png"
    cards = root / "app/src/main/java/dev/lessons/compose/workshop/cards"
    reference = cards / f"{args.card}-card.png"
    name, title = CARDS[args.card]
    preview = cards / f"{name}.kt"

    try:
        subprocess.run(
            [android, "studio", "render-compose-preview", "--project", str(root),
             "--output-image-file", str(actual), str(preview), f"{name}Preview"],
            cwd=root, check=True, timeout=120,
        )
        if not actual.is_file():
            raise OSError("PNG oluşturulmadı.")
    except (OSError, subprocess.SubprocessError) as error:
        parser.exit(2, f"Preview render başarısız. Projenin Android Studio’da açık ve senkronize olduğunu kontrol edin.\n{error}\n")

    result = subprocess.run(
        [sys.executable, str(root / "scripts/compare_card.py"), str(reference), str(actual),
         "--diff", str(run / "diff.png")],
        cwd=root, capture_output=True, text=True,
    )
    if result.returncode:
        parser.exit(result.returncode, result.stderr)

    score = result.stdout.splitlines()[0].replace("Pixel match:", "Piksel eşleşmesi:")
    shutil.copyfile(reference, run / "reference.png")
    report = run / "index.html"
    report.write_text(f"""<!doctype html>
<html lang="tr"><meta charset="utf-8"><meta name="viewport" content="width=device-width, initial-scale=1">
<title>{html.escape(title)} · Kartı Puanla</title>
<style>
body {{ font: 18px system-ui, sans-serif; margin: 2rem; color: #173432; background: #faf7ef; }}
main {{ display: grid; grid-template-columns: repeat(auto-fit, minmax(min(100%, 260px), 1fr)); gap: 1rem; }}
figure {{ margin: 0; }} img {{ display: block; width: 100%; height: auto; }}
figcaption {{ margin-bottom: .5rem; font-weight: bold; }}
</style>
<h1>{html.escape(title)}</h1>
<p>{html.escape(score)}</p>
<p>Kırmızı pikseller renk toleransının aşıldığı yerleri gösterir.</p>
<main>
<figure><figcaption>Referans</figcaption><img src="reference.png" alt="Referans kart"></figure>
<figure><figcaption>Senin kartın</figcaption><img src="my-card.png" alt="Compose Preview çıktısı"></figure>
<figure><figcaption>Fark</figcaption><img src="diff.png" alt="Kırmızıyla işaretlenmiş piksel farkları"></figure>
</main></html>
""", encoding="utf-8")
    print(score)
    print(f"Rapor: {report.as_uri()}")
    if not args.no_open:
        try:
            opened = webbrowser.open(report.as_uri())
        except OSError:
            opened = False
        if not opened:
            print("Tarayıcı açılamadı. Yukarıdaki rapor bağlantısını açabilirsiniz.")


if __name__ == "__main__":
    main()
