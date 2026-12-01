# Hands-on assignments

[Türkçe](README.tr.md) · [Learning paths](../notes/en/paths.md)

Run the starter first. Try the acceptance criteria against your own work before opening the answer key. Match the on-screen lesson ID to the Android Studio run configuration.

| [Pickup notices](01-notices/README.md) | [Ticket selector](02-tickets/README.md) | [Empty catalog](03-catalog/README.md) |
|---|---|---|
| ![Pickup notices](../screenshots/notice-cards.png) | ![Ticket selector](../screenshots/ticket-selector.png) | ![Empty catalog](../screenshots/empty-catalog.png) |

## [Two pickup notices](01-notices/README.md)

Your teammate sketched two cards for one screen. Both have a heading. One shows a pickup location, the other a delivery day and a reminder. You want to change the appearance of both cards in one place.

[NoticePractice.kt](../app/src/main/java/dev/lessons/compose/foundations/NoticePractice.kt) → [NoticeSolution.kt](../app/src/main/java/dev/lessons/compose/foundations/NoticeSolution.kt) · [Answer key](01-notices/solution.md)

## [A ticket selector on a narrow screen](02-tickets/README.md)

A museum ticket costs 12 credits. The user can select one to four tickets. The long event title must leave room for the controls. Rotation should preserve the selection.

[TicketPractice.kt](../app/src/main/java/dev/lessons/compose/layout/TicketPractice.kt) → [TicketSolution.kt](../app/src/main/java/dev/lessons/compose/layout/TicketSolution.kt) · [Answer key](02-tickets/solution.md)

## [A searchable favorites catalog](03-catalog/README.md)

Build a catalog with search, favorites and a favorites-only filter. The tricky transition is removing the last favorite: the list becomes empty, but the user must still be able to turn off the filter.

[CatalogPractice.kt](../app/src/main/java/dev/lessons/compose/workshop/CatalogPractice.kt) → [CatalogWorkshop.kt](../app/src/main/java/dev/lessons/compose/workshop/CatalogWorkshop.kt) · [Answer key](03-catalog/solution.md)
