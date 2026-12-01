# Two pickup notices

[Assignments](../README.md) · [Türkçe](README.tr.md)

Your teammate sketched two cards for one screen. Both have a heading. One shows a pickup location, the other a delivery day and a reminder. You want to change the appearance of both cards in one place.

## Before you start

[00](../../notes/en/01-foundations.md#lesson-00) → [02a](../../notes/en/01-foundations.md#lesson-02a) → [02b](../../notes/en/01-foundations.md#lesson-02b)

## Build your version

[NoticePractice.kt](../../app/src/main/java/dev/lessons/compose/foundations/NoticePractice.kt) · [02p ▶](../../.run/02p-NoticePractice.run.xml)

Run 02p and record the order of its four labels. In NoticePractice.kt, extract a Notice that accepts a title and content. Pass Desk 4 to the first call, then Friday and Bring your ticket to the second. Define the heading style only in Notice.

## Acceptance criteria

Expect cards headed Pickup and Delivery, with each heading above its body. The second body has two lines. Change the reminder in the Delivery call and verify that Pickup stays the same.

<details>
<summary>Hint</summary>

Build one card with a title: String first. To vary the body length, give it a content: @Composable () -> Unit parameter. Invoke that parameter where the children should appear.

</details>

[Answer key and emulator output →](solution.md)
