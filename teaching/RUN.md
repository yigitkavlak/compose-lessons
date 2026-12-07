# Run the presentation and workshop

Open the project folder in Android Studio. Start a phone emulator. On macOS, double-click **Start Slides.command**. On other systems, run `python3 run_slides.py` with Python 3.9+ and a configured Android SDK. Keep the terminal open. Stop the server with Ctrl+C.

Open [Workshop](Workshop.html#xml) from the matching slide or visit [the local workshop](http://127.0.0.1:8766/Workshop.html#xml) while the launcher is running. Predict the result, reveal the answer, then try the change on Android. **Matching slide** and **Handbook** take you back to the same topic. The HTML files also work offline for reading and answering questions. Keep all three in one folder.

Essentials has 41 predictions and a final catalog project. All slides adds eight optional predictions in place. Live 45 min keeps seven predictions and adds the three card exercises below. Switching routes keeps your answers in the current browser tab. The reusable card lesson also links to three optional practice designs.

**Run on emulator** builds and installs the debug app on the first click. Save Kotlin edits before clicking again. The launcher rebuilds when source files change. With more than one connected device, set `ANDROID_SERIAL` before launching. The server listens only on this computer.

**Open in Studio** opens the lesson file in Android Studio. Open the project folder once before using this button. If Studio is in a custom location, set `STUDIO_BIN` to its launcher. In the IDE, choose a configuration by its S number and press Run. These numbers always follow All slides. The app defaults to Essentials when opened normally. Slide links carry the active route.

**Open on Android** opens the installed app on the phone viewing the slide. Copy the HTML to the phone or open it in a browser that supports app links. Preview annotations render in Studio’s Split or Design view. The device examples let you explore the same inputs.

The cover and agenda introduce the course. Lessons begin on slide 3. The last lesson includes a starter and a working solution. Extra practice retains the original lesson IDs. The visibility policy, design tokens and locale lookup are local teaching examples.

| Essentials | All slides | Android Studio configuration | Source |
|---:|---:|---|---|
| 3 | 3 | S03 · How Android turns XML into a screen | [XmlTree.kt](../app/src/main/java/dev/lessons/compose/slides/XmlTree.kt) |
| 4 | 4 | S04 · Imperative updates change existing Views | [XmlFavorite.kt](../app/src/main/java/dev/lessons/compose/foundations/XmlFavorite.kt) |
| 5 | 5 | S05 · Declarative UI describes each state | [ComposeFavorite.kt](../app/src/main/java/dev/lessons/compose/foundations/ComposeFavorite.kt) |
| 6 | 6 | S06 · Where does Compose start? | [FirstScreen.kt](../app/src/main/java/dev/lessons/compose/foundations/FirstScreen.kt) |
| 7 | 7 | S07 · What makes a function composable? | [Greetings.kt](../app/src/main/java/dev/lessons/compose/foundations/Greetings.kt) |
| 8 | 8 | S08 · How calls become a tree | [FavoriteTree.kt](../app/src/main/java/dev/lessons/compose/slides/FavoriteTree.kt) |
| 9 | 9 | S09 · What runs now and what runs on a tap? | [ContentLambdas.kt](../app/src/main/java/dev/lessons/compose/foundations/ContentLambdas.kt) |
| 10 | 10 | S10 · How Compose finds the same call again | [CompilerExample.kt](../app/src/main/java/dev/lessons/compose/composition/CompilerExample.kt) |
| 11 | 11 | S11 · Standard layouts · Column, Row and Box | [ProfileLayout.kt](../app/src/main/java/dev/lessons/compose/layout/ProfileLayout.kt) |
| 12 | 12 | S12 · How do children share a row? | [RowAxes.kt](../app/src/main/java/dev/lessons/compose/slides/RowAxes.kt) |
| 13 | 13 | S13 · Distribute the remaining space | [WeightedWidth.kt](../app/src/main/java/dev/lessons/compose/layout/WeightedWidth.kt) |
| Optional | 14 | S14 · Adapt to the space a parent offers | [AvailableWidth.kt](../app/src/main/java/dev/lessons/compose/layout/AvailableWidth.kt) |
| 14 | 15 | S15 · ConstraintLayout links sibling positions | [AnchoredPrice.kt](../app/src/main/java/dev/lessons/compose/slides/AnchoredPrice.kt) |
| 15 | 16 | S16 · Text, buttons and editable fields | [ProductInput.kt](../app/src/main/java/dev/lessons/compose/slides/ProductInput.kt) |
| 16 | 17 | S17 · Modifier order changes the bounds | [TouchTargets.kt](../app/src/main/java/dev/lessons/compose/layout/TouchTargets.kt) |
| Optional | 18 | S18 · Trace constraints from parent to child | [SizeConstraints.kt](../app/src/main/java/dev/lessons/compose/layout/SizeConstraints.kt) |
| 17 | 19 | S19 · Background and padding have an order | [PaintOrder.kt](../app/src/main/java/dev/lessons/compose/slides/PaintOrder.kt) |
| 18 | 20 | S20 · A reusable product card | [ReusableCard.kt](../app/src/main/java/dev/lessons/compose/slides/ReusableCard.kt) |
| 19 | 21 | S21 · Trendyol extensions · onFirstVisible | [FirstVisibility.kt](../app/src/main/java/dev/lessons/compose/slides/FirstVisibility.kt) |
| 20 | 22 | S22 · What changes when you tap? | [RememberCount.kt](../app/src/main/java/dev/lessons/compose/slides/RememberCount.kt) |
| 21 | 23 | S23 · Remembering and observing are separate jobs | [PlainAndObservable.kt](../app/src/main/java/dev/lessons/compose/composition/PlainAndObservable.kt) |
| 22 | 24 | S24 · Choose a lifetime for each value | [StateLifetime.kt](../app/src/main/java/dev/lessons/compose/state/StateLifetime.kt) |
| Optional | 25 | S25 · A changed key resets a remembered value | [KeyedDraft.kt](../app/src/main/java/dev/lessons/compose/state/KeyedDraft.kt) |
| 23 | 26 | S26 · State hoisting · stateful parent, stateless child | [StateOwnership.kt](../app/src/main/java/dev/lessons/compose/state/StateOwnership.kt) |
| Optional | 27 | S27 · Build a recoverable empty state | [CatalogWorkshop.kt](../app/src/main/java/dev/lessons/compose/workshop/CatalogWorkshop.kt) |
| 24 | 28 | S28 · Composition → Layout → Drawing | [FramePhases.kt](../app/src/main/java/dev/lessons/compose/layout/FramePhases.kt) |
| 25 | 29 | S29 · What triggers recomposition? | [StateReads.kt](../app/src/main/java/dev/lessons/compose/composition/StateReads.kt) |
| Optional | 30 | S30 · A snapshot can stage a change | [SnapshotLab.kt](../app/src/main/java/dev/lessons/compose/runtime/SnapshotLab.kt) |
| 26 | 31 | S31 · Can Compose reuse a child? | [SkipHeading.kt](../app/src/main/java/dev/lessons/compose/slides/SkipHeading.kt) |
| Optional | 32 | S32 · Observe the threshold a badge needs | [ThresholdLab.kt](../app/src/main/java/dev/lessons/compose/runtime/ThresholdLab.kt) |
| 27 | 33 | S33 · Enter → recompose → leave | [CallLifetime.kt](../app/src/main/java/dev/lessons/compose/slides/CallLifetime.kt) |
| Optional | 34 | S34 · What survives when a call leaves? | [ConditionalCounter.kt](../app/src/main/java/dev/lessons/compose/composition/ConditionalCounter.kt) |
| 28 | 35 | S35 · Which row owns the expanded details? | [SharedExamples.kt](../app/src/main/java/dev/lessons/compose/SharedExamples.kt) |
| 29 | 36 | S36 · When should work restart? | [EffectKeysLab.kt](../app/src/main/java/dev/lessons/compose/runtime/EffectKeysLab.kt) |
| 30 | 37 | S37 · DisposableEffect registers and cleans up a listener | [ListenerLifetime.kt](../app/src/main/java/dev/lessons/compose/runtime/ListenerLifetime.kt) |
| 31 | 38 | S38 · SideEffect publishes applied state | [PublishTier.kt](../app/src/main/java/dev/lessons/compose/slides/PublishTier.kt) |
| Optional | 39 | S39 · Start a coroutine from a user event | [EventCoroutine.kt](../app/src/main/java/dev/lessons/compose/runtime/EventCoroutine.kt) |
| 32 | 40 | S40 · MaterialTheme and custom design tokens | [DesignTokens.kt](../app/src/main/java/dev/lessons/compose/slides/DesignTokens.kt) |
| 33 | 41 | S41 · CompositionLocal supplies values to a subtree | [LocalReadingStyle.kt](../app/src/main/java/dev/lessons/compose/state/LocalReadingStyle.kt) |
| 34 | 42 | S42 · GetTextWithLocaleUseCase and localized labels | [LocalizedTitle.kt](../app/src/main/java/dev/lessons/compose/slides/LocalizedTitle.kt) |
| 35 | 43 | S43 · LocalLayoutDirection controls placement | [DirectionScope.kt](../app/src/main/java/dev/lessons/compose/slides/DirectionScope.kt) |
| 36 | 44 | S44 · Start and End follow reading direction | [LogicalEdges.kt](../app/src/main/java/dev/lessons/compose/slides/LogicalEdges.kt) |
| 37 | 45 | S45 · Mirror directional icons once | [DirectionalIcons.kt](../app/src/main/java/dev/lessons/compose/slides/DirectionalIcons.kt) |
| 38 | 46 | S46 · BiDi text, numbers and prices | [MixedPrice.kt](../app/src/main/java/dev/lessons/compose/slides/MixedPrice.kt) |
| 39 | 47 | S47 · Preview and verify RTL | [RtlComparison.kt](../app/src/main/java/dev/lessons/compose/slides/RtlComparison.kt) |
| 40 | 48 | S48 · @Preview renders a specific UI state | [TitlePreviewLab.kt](../app/src/main/java/dev/lessons/compose/slides/TitlePreviewLab.kt) |
| 41 | 49 | S49 · PreviewParameterProvider supplies sample data | [PreviewSamples.kt](../app/src/main/java/dev/lessons/compose/slides/PreviewSamples.kt) |
| 42 | 50 | S50 · Multi-preview annotations reuse configurations | [PreviewVariants.kt](../app/src/main/java/dev/lessons/compose/slides/PreviewVariants.kt) |
| 43 | 51 | S51 · Which part of the screen updated? | [InspectUpdates.kt](../app/src/main/java/dev/lessons/compose/slides/InspectUpdates.kt) |
| 44 | 52 | S52 · Build and test the catalog | [CatalogPractice.kt](../app/src/main/java/dev/lessons/compose/workshop/CatalogPractice.kt) |
