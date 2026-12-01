# Compose learning paths

[All course notes](README.md) · [Türkçe](../tr/paths.md)

Start with the first path if you are new to Compose. If you have a specific question, choose that path directly. Each ID opens its exact experiment in the notes. In Android Studio, select the Run configuration with that ID and press ▶. The last column links to the configuration file the IDE uses.

## How do I write my first screen?

[00](01-foundations.md#lesson-00) → [01a](01-foundations.md#lesson-01a) → [01b](01-foundations.md#lesson-01b) → [02a](01-foundations.md#lesson-02a) → [02b](01-foundations.md#lesson-02b) → [02p](01-foundations.md#lesson-02p) → [02s](01-foundations.md#lesson-02s)

Change Ada’s name, then trace a tap through both favorite implementations. Finish by giving two cards different bodies through one shared function.

## Why does state disappear?

[03](02-composition.md#lesson-03) → [04a](02-composition.md#lesson-04a) → [04b](02-composition.md#lesson-04b) → [05a](02-composition.md#lesson-05a) → [05](02-composition.md#lesson-05) → [06a](03-state.md#lesson-06a) → [06b](03-state.md#lesson-06b) → [06c](03-state.md#lesson-06c) → [06d](03-state.md#lesson-06d) → [06e](03-state.md#lesson-06e) → [06f](03-state.md#lesson-06f) → [06g](03-state.md#lesson-06g)

Make separate predictions for hiding, recomposition and rotation. When two components display one name, identify where that name is stored.

## How do I build a screen for a narrow width?

[07a](04-layout.md#lesson-07a) → [07b](04-layout.md#lesson-07b) → [07c](04-layout.md#lesson-07c) → [07d](04-layout.md#lesson-07d) → [07e](04-layout.md#lesson-07e) → [07f](04-layout.md#lesson-07f) → [07p](04-layout.md#lesson-07p) → [07s](04-layout.md#lesson-07s)

Sketch a profile row and compare taps at its edge. In the 280 dp ticket preview, both controls must remain visible while the title truncates.

## How do I build and verify a feature?

[08a](05-lists.md#lesson-08a) → [08b](05-lists.md#lesson-08b) → [08c](05-lists.md#lesson-08c) → [09p](06-workshop.md#lesson-09p) → [09](06-workshop.md#lesson-09) → [09b](06-workshop.md#lesson-09b)

Track an expanded product across reordering. In your own catalog, remove the last favorite and recover from the filter. Run both acceptance tests.

## Which work repeats inside Compose?

[10a](07-runtime.md#lesson-10a) → [10b](07-runtime.md#lesson-10b) → [10c](07-runtime.md#lesson-10c) → [10c1](07-runtime.md#lesson-10c1) → [10c2](07-runtime.md#lesson-10c2) → [10d](08-performance.md#lesson-10d) → [10e](08-performance.md#lesson-10e)

Read the compiler report for list identity, the three reads for snapshot visibility and the cancellation timeline for effects. Finish by identifying measurement, placement and the badge read separately.

## Topic → source file → Run configuration

In Android Studio’s Project view, open app/src/main/java/dev/lessons/compose. Each directory corresponds to a Kotlin package. SharedExamples.kt contains the shared counter and list bodies.

[SharedExamples.kt](../../app/src/main/java/dev/lessons/compose/SharedExamples.kt) · [MainActivity.kt](../../app/src/main/java/dev/lessons/compose/MainActivity.kt) · [Assignments and answers](../../homework/README.md)

| Lesson notes | Topic directory | Kotlin example | Run file |
|---|---|---|---|
| [00 · Start here: your first screen](01-foundations.md#lesson-00) | [foundations](../../app/src/main/java/dev/lessons/compose/foundations) | [FirstScreen.kt](../../app/src/main/java/dev/lessons/compose/foundations/FirstScreen.kt) | [00 ▶](../../.run/00-FirstScreen.run.xml) |
| [01a · XML favorites](01-foundations.md#lesson-01a) | [foundations](../../app/src/main/java/dev/lessons/compose/foundations) | [XmlFavorite.kt](../../app/src/main/java/dev/lessons/compose/foundations/XmlFavorite.kt) | [01a ▶](../../.run/01a-XmlFavorite.run.xml) |
| [01b · Declarative favorites](01-foundations.md#lesson-01b) | [foundations](../../app/src/main/java/dev/lessons/compose/foundations) | [ComposeFavorite.kt](../../app/src/main/java/dev/lessons/compose/foundations/ComposeFavorite.kt) | [01b ▶](../../.run/01b-ComposeFavorite.run.xml) |
| [02a · One function, two calls](01-foundations.md#lesson-02a) | [foundations](../../app/src/main/java/dev/lessons/compose/foundations) | [Greetings.kt](../../app/src/main/java/dev/lessons/compose/foundations/Greetings.kt) | [02a ▶](../../.run/02a-Greetings.run.xml) |
| [02b · Content and event lambdas](01-foundations.md#lesson-02b) | [foundations](../../app/src/main/java/dev/lessons/compose/foundations) | [ContentLambdas.kt](../../app/src/main/java/dev/lessons/compose/foundations/ContentLambdas.kt) | [02b ▶](../../.run/02b-ContentLambdas.run.xml) |
| [02p · Two pickup notices · starter](01-foundations.md#lesson-02p) | [foundations](../../app/src/main/java/dev/lessons/compose/foundations) | [NoticePractice.kt](../../app/src/main/java/dev/lessons/compose/foundations/NoticePractice.kt) | [02p ▶](../../.run/02p-NoticePractice.run.xml) |
| [02s · Two pickup notices · solution](01-foundations.md#lesson-02s) | [foundations](../../app/src/main/java/dev/lessons/compose/foundations) | [NoticeSolution.kt](../../app/src/main/java/dev/lessons/compose/foundations/NoticeSolution.kt) | [02s ▶](../../.run/02s-NoticeSolution.run.xml) |
| [03 · Compiler and Composer](02-composition.md#lesson-03) | [composition](../../app/src/main/java/dev/lessons/compose/composition) | [CompilerExample.kt](../../app/src/main/java/dev/lessons/compose/composition/CompilerExample.kt) | [03 ▶](../../.run/03-CompilerExample.run.xml) |
| [04a · Call identity](02-composition.md#lesson-04a) | [composition](../../app/src/main/java/dev/lessons/compose/composition) | [IndependentCounters.kt](../../app/src/main/java/dev/lessons/compose/composition/IndependentCounters.kt) | [04a ▶](../../.run/04a-IndependentCounters.run.xml) |
| [04b · Leaving the composition](02-composition.md#lesson-04b) | [composition](../../app/src/main/java/dev/lessons/compose/composition) | [ConditionalCounter.kt](../../app/src/main/java/dev/lessons/compose/composition/ConditionalCounter.kt) | [04b ▶](../../.run/04b-ConditionalCounter.run.xml) |
| [05a · Remembering and observing](02-composition.md#lesson-05a) | [composition](../../app/src/main/java/dev/lessons/compose/composition) | [PlainAndObservable.kt](../../app/src/main/java/dev/lessons/compose/composition/PlainAndObservable.kt) | [05a ▶](../../.run/05a-PlainAndObservable.run.xml) |
| [05 · State reads and recomposition](02-composition.md#lesson-05) | [composition](../../app/src/main/java/dev/lessons/compose/composition) | [StateReads.kt](../../app/src/main/java/dev/lessons/compose/composition/StateReads.kt) | [05 ▶](../../.run/05-StateReads.run.xml) |
| [06a · State lifetime](03-state.md#lesson-06a) | [state](../../app/src/main/java/dev/lessons/compose/state) | [StateLifetime.kt](../../app/src/main/java/dev/lessons/compose/state/StateLifetime.kt) | [06a ▶](../../.run/06a-StateLifetime.run.xml) |
| [06b · State ownership](03-state.md#lesson-06b) | [state](../../app/src/main/java/dev/lessons/compose/state) | [StateOwnership.kt](../../app/src/main/java/dev/lessons/compose/state/StateOwnership.kt) | [06b ▶](../../.run/06b-StateOwnership.run.xml) |
| [06c · Reusable components and themes](03-state.md#lesson-06c) | [state](../../app/src/main/java/dev/lessons/compose/state) | [ThemeAndInput.kt](../../app/src/main/java/dev/lessons/compose/state/ThemeAndInput.kt) | [06c ▶](../../.run/06c-ThemeAndInput.run.xml) |
| [06d · An observable collection](03-state.md#lesson-06d) | [state](../../app/src/main/java/dev/lessons/compose/state) | [ObservableList.kt](../../app/src/main/java/dev/lessons/compose/state/ObservableList.kt) | [06d ▶](../../.run/06d-ObservableList.run.xml) |
| [06e · Restoring a custom value](03-state.md#lesson-06e) | [state](../../app/src/main/java/dev/lessons/compose/state) | [SavedBookmark.kt](../../app/src/main/java/dev/lessons/compose/state/SavedBookmark.kt) | [06e ▶](../../.run/06e-SavedBookmark.run.xml) |
| [06f · Values supplied to a subtree](03-state.md#lesson-06f) | [state](../../app/src/main/java/dev/lessons/compose/state) | [LocalReadingStyle.kt](../../app/src/main/java/dev/lessons/compose/state/LocalReadingStyle.kt) | [06f ▶](../../.run/06f-LocalReadingStyle.run.xml) |
| [06g · Resetting a remembered draft](03-state.md#lesson-06g) | [state](../../app/src/main/java/dev/lessons/compose/state) | [KeyedDraft.kt](../../app/src/main/java/dev/lessons/compose/state/KeyedDraft.kt) | [06g ▶](../../.run/06g-KeyedDraft.run.xml) |
| [07a · The phases of a frame](04-layout.md#lesson-07a) | [layout](../../app/src/main/java/dev/lessons/compose/layout) | [FramePhases.kt](../../app/src/main/java/dev/lessons/compose/layout/FramePhases.kt) | [07a ▶](../../.run/07a-FramePhases.run.xml) |
| [07b · Row, Column and Box](04-layout.md#lesson-07b) | [layout](../../app/src/main/java/dev/lessons/compose/layout) | [ProfileLayout.kt](../../app/src/main/java/dev/lessons/compose/layout/ProfileLayout.kt) | [07b ▶](../../.run/07b-ProfileLayout.run.xml) |
| [07c · Modifier order](04-layout.md#lesson-07c) | [layout](../../app/src/main/java/dev/lessons/compose/layout) | [TouchTargets.kt](../../app/src/main/java/dev/lessons/compose/layout/TouchTargets.kt) | [07c ▶](../../.run/07c-TouchTargets.run.xml) |
| [07d · Weight in a Row](04-layout.md#lesson-07d) | [layout](../../app/src/main/java/dev/lessons/compose/layout) | [WeightedWidth.kt](../../app/src/main/java/dev/lessons/compose/layout/WeightedWidth.kt) | [07d ▶](../../.run/07d-WeightedWidth.run.xml) |
| [07e · Adapting to available width](04-layout.md#lesson-07e) | [layout](../../app/src/main/java/dev/lessons/compose/layout) | [AvailableWidth.kt](../../app/src/main/java/dev/lessons/compose/layout/AvailableWidth.kt) | [07e ▶](../../.run/07e-AvailableWidth.run.xml) |
| [07f · Tracing size modifiers](04-layout.md#lesson-07f) | [layout](../../app/src/main/java/dev/lessons/compose/layout) | [SizeConstraints.kt](../../app/src/main/java/dev/lessons/compose/layout/SizeConstraints.kt) | [07f ▶](../../.run/07f-SizeConstraints.run.xml) |
| [07p · A ticket selector on a narrow screen · starter](04-layout.md#lesson-07p) | [layout](../../app/src/main/java/dev/lessons/compose/layout) | [TicketPractice.kt](../../app/src/main/java/dev/lessons/compose/layout/TicketPractice.kt) | [07p ▶](../../.run/07p-TicketPractice.run.xml) |
| [07s · A ticket selector on a narrow screen · solution](04-layout.md#lesson-07s) | [layout](../../app/src/main/java/dev/lessons/compose/layout) | [TicketSolution.kt](../../app/src/main/java/dev/lessons/compose/layout/TicketSolution.kt) | [07s ▶](../../.run/07s-TicketSolution.run.xml) |
| [08a · List identity by position](05-lists.md#lesson-08a) | [collections](../../app/src/main/java/dev/lessons/compose/collections) | [PositionalList.kt](../../app/src/main/java/dev/lessons/compose/collections/PositionalList.kt) | [08a ▶](../../.run/08a-PositionalList.run.xml) |
| [08b · List identity by product](05-lists.md#lesson-08b) | [collections](../../app/src/main/java/dev/lessons/compose/collections) | [KeyedList.kt](../../app/src/main/java/dev/lessons/compose/collections/KeyedList.kt) | [08b ▶](../../.run/08b-KeyedList.run.xml) |
| [08c · Loading, error and retry](05-lists.md#lesson-08c) | [collections](../../app/src/main/java/dev/lessons/compose/collections) | [RequestStates.kt](../../app/src/main/java/dev/lessons/compose/collections/RequestStates.kt) | [08c ▶](../../.run/08c-RequestStates.run.xml) |
| [09p · Build your own catalog](06-workshop.md#lesson-09p) | [workshop](../../app/src/main/java/dev/lessons/compose/workshop) | [CatalogPractice.kt](../../app/src/main/java/dev/lessons/compose/workshop/CatalogPractice.kt) | [09p ▶](../../.run/09p-CatalogPractice.run.xml) |
| [09 · Catalog workshop](06-workshop.md#lesson-09) | [workshop](../../app/src/main/java/dev/lessons/compose/workshop) | [CatalogWorkshop.kt](../../app/src/main/java/dev/lessons/compose/workshop/CatalogWorkshop.kt) | [09 ▶](../../.run/09-CatalogWorkshop.run.xml) |
| [09b · List, detail and a state holder](06-workshop.md#lesson-09b) | [workshop](../../app/src/main/java/dev/lessons/compose/workshop) | [ReadingList.kt](../../app/src/main/java/dev/lessons/compose/workshop/ReadingList.kt) | [09b ▶](../../.run/09b-ReadingList.run.xml) |
| [10a · Stable inputs and strong skipping](07-runtime.md#lesson-10a) | [runtime](../../app/src/main/java/dev/lessons/compose/runtime) | [SkippingLab.kt](../../app/src/main/java/dev/lessons/compose/runtime/SkippingLab.kt) | [10a ▶](../../.run/10a-SkippingLab.run.xml) |
| [10b · Snapshot isolation](07-runtime.md#lesson-10b) | [runtime](../../app/src/main/java/dev/lessons/compose/runtime) | [SnapshotLab.kt](../../app/src/main/java/dev/lessons/compose/runtime/SnapshotLab.kt) | [10b ▶](../../.run/10b-SnapshotLab.run.xml) |
| [10c · Effect lifetime](07-runtime.md#lesson-10c) | [runtime](../../app/src/main/java/dev/lessons/compose/runtime) | [EffectKeysLab.kt](../../app/src/main/java/dev/lessons/compose/runtime/EffectKeysLab.kt) | [10c ▶](../../.run/10c-EffectKeysLab.run.xml) |
| [10c1 · Registering and removing a listener](07-runtime.md#lesson-10c1) | [runtime](../../app/src/main/java/dev/lessons/compose/runtime) | [ListenerLifetime.kt](../../app/src/main/java/dev/lessons/compose/runtime/ListenerLifetime.kt) | [10c1 ▶](../../.run/10c1-ListenerLifetime.run.xml) |
| [10c2 · Starting work from a user event](07-runtime.md#lesson-10c2) | [runtime](../../app/src/main/java/dev/lessons/compose/runtime) | [EventCoroutine.kt](../../app/src/main/java/dev/lessons/compose/runtime/EventCoroutine.kt) | [10c2 ▶](../../.run/10c2-EventCoroutine.run.xml) |
| [10d · Measurement and placement](08-performance.md#lesson-10d) | [runtime](../../app/src/main/java/dev/lessons/compose/runtime) | [PlacementLab.kt](../../app/src/main/java/dev/lessons/compose/runtime/PlacementLab.kt) | [10d ▶](../../.run/10d-PlacementLab.run.xml) |
| [10e · Derived state and read scope](08-performance.md#lesson-10e) | [runtime](../../app/src/main/java/dev/lessons/compose/runtime) | [ThresholdLab.kt](../../app/src/main/java/dev/lessons/compose/runtime/ThresholdLab.kt) | [10e ▶](../../.run/10e-ThresholdLab.run.xml) |
