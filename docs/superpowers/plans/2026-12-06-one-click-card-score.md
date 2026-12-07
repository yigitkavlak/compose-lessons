# One-click Card Score Implementation Plan

**Goal:** Run **Kartı Puanla** from Android Studio to render the existing Preview, show its pixel score, and open the visual diff.

**Architecture:** A shared Gradle Run configuration invokes a Python entry point. The entry point uses Android CLI only for rendering and delegates comparison to the existing script. Reports go under `build/card-score/`.

**Spec:** The approved Android Studio Run menu proposal in the conversation.

- [x] Exercise the CLI with a fixture renderer: successful grading from any directory; a render failure never displays a score.
- [x] Implement `scripts/score_card.py [--no-open]` and the shared `:scoreCard` Run configuration. The score is printed in the console; the local HTML report shows reference, actual and diff.
- [x] Update participant and instructor instructions, then verify the real Gradle → Preview → score pipeline and run the Python suite.
