# A searchable favorites catalog · Solution

[← Back to the assignment](README.md) · [Türkçe](solution.tr.md)

[CatalogWorkshop.kt](../../app/src/main/java/dev/lessons/compose/workshop/CatalogWorkshop.kt) · [09 ▶](../../.run/09-CatalogWorkshop.run.xml)

CatalogWorkshop selects products matching the query and, when required, membership in favorites. An empty result leaves the source catalog intact. Row.toggleable lets the label and checkbox act as one control. The UI tests cover case-insensitive search, recovery from no matches and recovery after removing the last favorite. Test rotation separately on the device. If disabling the filter still shows an empty list, inspect whether the filter operation changed the source collection.

## Compare on the emulator

PEN matches only Pen. Clearing an unmatched query restores three products. Favorite Notebook, filter, then remove the last favorite: expect an empty message and a usable filter. Turn the filter off and all three products return. Rotate with a query and a favorite set and verify that both survive.

![The last favorite is gone. The filter remains accessible above the empty message.](../../screenshots/empty-catalog.png)

The last favorite is gone. The filter remains accessible above the empty message.

## Test your implementation

Run the command below from the project root with a device connected. The untouched starter initially fails. Both tests should pass once search and the last-favorite scenario work.

```sh
./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.catalogTarget=practice
```

[CatalogWorkshopTest.kt](../../app/src/androidTest/java/dev/lessons/compose/CatalogWorkshopTest.kt)
