# A searchable favorites catalog

[Assignments](../README.md) · [Türkçe](README.tr.md)

Build a catalog with search, favorites and a favorites-only filter. The tricky transition is removing the last favorite: the list becomes empty, but the user must still be able to turn off the filter.

## Before you start

[05](../../notes/en/02-composition.md#lesson-05) → [06b](../../notes/en/03-state.md#lesson-06b) → [08b](../../notes/en/05-lists.md#lesson-08b) → [08c](../../notes/en/05-lists.md#lesson-08c)

## Build your version

[CatalogPractice.kt](../../app/src/main/java/dev/lessons/compose/workshop/CatalogPractice.kt) · [09p ▶](../../.run/09p-CatalogPractice.run.xml)

Start with the three products in 09p. Assign each a stable ID. Keep the query, favorite IDs and filter in the screen owner. Implement search first, then favorites, then the empty state. Open the 09 reference after trying all three.

## Acceptance criteria

PEN matches only Pen. Clearing an unmatched query restores three products. Favorite Notebook, filter, then remove the last favorite: expect an empty message and a usable filter. Turn the filter off and all three products return. Rotate with a query and a favorite set and verify that both survive.

<details>
<summary>Hint</summary>

Derive the visible list from the three inputs. Keep the filter row outside the visible.isEmpty() branch. When adding a favorite, assign a new value to state instead of mutating the existing array in place.

</details>

[Answer key and emulator output →](solution.md)
