# A ticket selector on a narrow screen

[Assignments](../README.md) · [Türkçe](README.tr.md)

A museum ticket costs 12 credits. The user can select one to four tickets. The long event title must leave room for the controls. Rotation should preserve the selection.

## Before you start

[06a](../../notes/en/03-state.md#lesson-06a) → [06b](../../notes/en/03-state.md#lesson-06b) → [07c](../../notes/en/04-layout.md#lesson-07c) → [07d](../../notes/en/04-layout.md#lesson-07d)

## Build your version

[TicketPractice.kt](../../app/src/main/java/dev/lessons/compose/layout/TicketPractice.kt) · [07p ▶](../../.run/07p-TicketPractice.run.xml)

Start from the static row in 07p. Store a saveable quantity in the parent. Pass the quantity and a change callback to the row. Add Less and More, display the total below and inspect a preview at 280 dp.

## Acceptance criteria

Initially expect 1 and 12 credits with Less disabled. Three increments yield 4 and 48 with More disabled. Rotate and expect 4. One decrement yields 3 and 36. In the narrow preview, the long title truncates and both buttons remain readable.

<details>
<summary>Hint</summary>

Connect both buttons to one owner's quantity first. Then give only the title weight(1f) in the Row. Sketch which children are measured before space is allocated to the title.

</details>

[Answer key and emulator output →](solution.md)
