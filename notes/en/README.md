# Jetpack Compose course notes

[Türkçe](../tr/README.md)

Your first milestone is to change **Hello, Ada!**. Your final challenge is to build a searchable favorites screen and explain why specific parts of a UI run again. Every chapter uses the actual Android Studio lessons. Predict an outcome before opening the answer, then change one input to test your reasoning.

[Learning paths and file map for all 40 examples](paths.md) · [Debugging guide](debugging.md) · [Assignments and answers](../../homework/README.md)

## First run

1. In Android Studio, open the folder containing settings.gradle.kts. Install Android SDK Platform 36 in SDK Manager and use JDK 17 or 21 for Gradle. The first sync downloads dependencies.
2. In Device Manager, start a phone on API 24 or later. Choose **00 · Start here: your first screen** in the Run menu and press ▶. If only **app** is available, run it and select **00** in the catalog.
3. In FirstScreen.kt replace Ada with your name and run it again. The greeting should change while the second line stays fixed. Choose Split for the preview. Subsequent lesson IDs also identify their Run configurations.

## Contents

- [01 · From XML to your first composable](01-foundations.md) · 00, 01a, 01b, 02a, 02b, 02p, 02s
- [02 · From compiler to observed read](02-composition.md) · 03, 04a, 04b, 05a, 05
- [03 · State ownership and lifetime](03-state.md) · 06a, 06b, 06c, 06d, 06e, 06f, 06g
- [04 · Measuring, placing and drawing a screen](04-layout.md) · 07a, 07b, 07c, 07d, 07e, 07f, 07p, 07s
- [05 · List identity and request states](05-lists.md) · 08a, 08b, 08c
- [06 · Workshop, accessibility and screen tests](06-workshop.md) · 09p, 09, 09b
- [07 · Skipping, snapshots and effect lifetime](07-runtime.md) · 10a, 10b, 10c, 10c1, 10c2
- [08 · Read scopes and performance experiments](08-performance.md) · 10d, 10e

[First lesson source](../../app/src/main/java/dev/lessons/compose/foundations/FirstScreen.kt) · [Presentation and instructor materials](../../README.md)

## How to check what you learned

| Topic | Build or explain | Observable outcome |
|---|---|---|
| Declarative UI and composable functions | Supply two different bodies to the same card function. | Adding text to the second call changes only that card. [02p assignment](01-foundations.md#lesson-02p) |
| State and identity | Reset a draft on topic change but retain a bookmark on device rotation. | Returning to the topic shows zero edits. Recreation restores both page and mark. [06g](03-state.md#lesson-06g) · [06e](03-state.md#lesson-06e) |
| Measurement and layout | Stack labels in a narrow box and place them side by side in a wider one. | Change the outer width without rotating the device and observe both arrangements. [07e](04-layout.md#lesson-07e) |
| Runtime and effects | Deliver signals using the current channel and detach the listener on disconnect. | Sending while disconnected leaves the last received message unchanged. [10c1](07-runtime.md#lesson-10c1) |

## If you get stuck

For a blank preview, inspect the first build error. If the device shows old text, check the selected lesson and target device and run again. If both fields survive rotation, confirm that the Activity was recreated. For log experiments, select the app process and the ComposeLessons tag. Re-enter a lesson from the catalog to repeat its local-state experiment.

Inspiration for the chapter index, code-along lessons and answer keys · [Kekod Kotlin Ders Notları](https://github.com/tolgaprm/Kekod_Kotlin_DersNotlari).
