# Music Card Workshop Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Recreate one Compose music card and report pixel similarity and a red diff from two exported PNGs.

**Architecture:** A fixed-size Android Studio Preview supplies the capture boundary. An offline Python CLI compares the reference and participant exports without rendering or resizing either image.

**Tech Stack:** Compose Preview, Android Studio, Python 3.9+, Pillow.

**Spec:** The approved conversation: mini music card, same export settings, two-PNG script, percentage and diff.

## Global Constraints

320 × 128 dp preview, API 36, font scale 1, light mode. Compare equal-sized PNGs against each other, not full-screen screenshots. Existing lesson and homework code stays available.

## Review Focus

Check identical images, single changed pixels, invalid files, mismatched size, transparency, and accidental input overwrite.

### Task 1: Compare two PNGs

- [ ] Add CLI integration tests in `scripts/test_compare_card.py`: identical images score 100%; one out of four differences scores 75% and paints that pixel red; a difference within 8 RGB units matches; unequal dimensions and non-PNGs fail; invisible RGB under full transparency does not count; output cannot replace input.
- [ ] Run `python3 -m unittest discover -s scripts` and observe missing CLI failure.
- [ ] Implement `scripts/compare_card.py REFERENCE ACTUAL [--diff diff.png] [--tolerance 8]` with Pillow. Composite on white, compare maximum RGB channel difference per pixel and draw red over mismatches on a muted copy of the participant image.
- [ ] Rerun the CLI tests.

### Task 2: Publish the exercise and capture workflow

- [ ] Use a fixed Preview in `app/src/main/java/dev/lessons/compose/workshop/MusicCardPractice.kt` with a participant entry point `MusicCardPractice()` and a preview named `MusicCardPracticePreview`. Render the target from a temporary implementation of the same Preview, then leave an incomplete starter and store only the reference PNG at `screenshots/music-card.png`.
- [ ] Replace the live exercises in `teaching/UI-Rendering-Workshop.html` and the related instructions in `teaching/Instructor-Workbook.html` and `README.md`. Explain export, Pillow install, CLI, scoring and diff; keep catalog as follow-up.
- [ ] Export the actual starter and verify it scores below 100%; compare the reference with itself and verify 100%. Verify links and build.
