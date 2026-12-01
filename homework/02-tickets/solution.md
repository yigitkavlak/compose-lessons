# A ticket selector on a narrow screen · Solution

[← Back to the assignment](README.md) · [Türkçe](solution.tr.md)

[TicketSolution.kt](../../app/src/main/java/dev/lessons/compose/layout/TicketSolution.kt) · [07s ▶](../../.run/07s-TicketSolution.run.xml)

TicketSolution stores the quantity with rememberSaveable and calculates the total as quantity × 12. TicketRow displays the value and proposes a replacement via onQuantityChange. Both labels use the same updated input. The enabled conditions disable actions at the limits. Weight gives the title the remaining width, while maxLines and ellipsis fit text within it. Storing a separate total would allow the two numbers to drift after a missed write.

## Compare on the emulator

Initially expect 1 and 12 credits with Less disabled. Three increments yield 4 and 48 with More disabled. Rotate and expect 4. One decrement yields 3 and 36. In the narrow preview, the long title truncates and both buttons remain readable.

![At four tickets the total is 48 credits and More is disabled.](../../screenshots/ticket-selector.png)

At four tickets the total is 48 credits and More is disabled.
