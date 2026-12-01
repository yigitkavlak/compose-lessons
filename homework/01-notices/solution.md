# Two pickup notices · Solution

[← Back to the assignment](README.md) · [Türkçe](solution.tr.md)

[NoticeSolution.kt](../../app/src/main/java/dev/lessons/compose/foundations/NoticeSolution.kt) · [02s ▶](../../.run/02s-NoticeSolution.run.xml)

NoticeSolution invokes Notice twice. The shared Card and Column place the heading. At content(), one call contributes a single Text and the other contributes two. Identical bodies suggest the shared function hardcodes the text. Headings without bodies usually mean the content parameter was declared but never invoked.

## Compare on the emulator

Expect cards headed Pickup and Delivery, with each heading above its body. The second body has two lines. Change the reminder in the Delivery call and verify that Pickup stays the same.

![The second card shows the day and reminder on separate lines.](../../screenshots/notice-cards.png)

The second card shows the day and reminder on separate lines.
