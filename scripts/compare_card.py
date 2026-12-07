"""Score two equally sized card PNGs and mark differences in red."""

import argparse
from pathlib import Path

from PIL import Image, ImageChops, ImageOps


def load_png(path: Path) -> Image.Image:
    with Image.open(path) as source:
        if source.format != "PNG" or getattr(source, "is_animated", False):
            raise ValueError(f"Expected a single-frame PNG: {path}")
        # Ignore invisible RGB values under transparent corners.
        white = Image.new("RGBA", source.size, "white")
        return Image.alpha_composite(white, source.convert("RGBA")).convert("RGB")


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("reference", type=Path)
    parser.add_argument("actual", type=Path)
    parser.add_argument("--diff", type=Path, default=Path("diff.png"))
    parser.add_argument("--tolerance", type=int, choices=range(256), metavar="0–255", default=8)
    args = parser.parse_args()

    try:
        for path in (args.reference, args.actual):
            if args.diff.resolve() == path.resolve() or (args.diff.exists() and args.diff.samefile(path)):
                raise ValueError("The diff must not overwrite an input PNG.")

        reference = load_png(args.reference)
        actual = load_png(args.actual)
        if reference.size != actual.size:
            rw, rh = reference.size
            aw, ah = actual.size
            raise ValueError(f"Image sizes differ: reference {rw}x{rh}, actual {aw}x{ah}. Export both with the same Preview settings.")

        red, green, blue = ImageChops.difference(reference, actual).split()
        largest_difference = ImageChops.lighter(ImageChops.lighter(red, green), blue)
        mask = largest_difference.point([255 if value > args.tolerance else 0 for value in range(256)])
        pixels = reference.width * reference.height
        matched = mask.histogram()[0]

        diff = Image.blend(ImageOps.grayscale(actual).convert("RGB"), Image.new("RGB", actual.size, "white"), 0.55)
        diff.paste((255, 0, 0), (0, 0, *actual.size), mask)
        diff.save(args.diff, format="PNG")
    except (OSError, ValueError, Image.DecompressionBombError) as error:
        parser.exit(2, f"Error: {error}\n")

    print(f"Pixel match: {100 * matched / pixels:.1f}% ({matched}/{pixels}; RGB tolerance {args.tolerance})")
    print(f"Diff: {args.diff}")


if __name__ == "__main__":
    main()
