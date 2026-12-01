# Experiment and debugging guide

[Learning paths](paths.md) · [Türkçe](../tr/debugging.md)

Test a prediction with a small experiment. Record the starting value, perform one action and compare the expected and observed results. Each experiment below separates two possible explanations.

| Observation | Discriminating experiment | Where to look |
|---|---|---|
| A field changes but the displayed number waits. | Write twice to the plain field, then once to the observed value. If both labels update to 2 and 1 on the last tap, the object was retained but its first two writes did not notify the UI. | [05a · Retained object and observed read](02-composition.md#lesson-05a) |
| Hiding the upper counter resets it. | Set upper to 3 and lower to 1, then remove only the upper call. If lower remains 1, the whole screen did not reset. Try keeping the value above the conditional. | [04b · Lifetime of a call](02-composition.md#lesson-04b) |
| A badge looks correct but the edge of the card ignores taps. | Tap the center and the colored edge in both examples. If only the edges differ, exchange clickable and padding and repeat the experiment. | [07c · Modifier order](04-layout.md#lesson-07c) |
| The wrong product is expanded after reversing the list. | Expand Notebook and reverse the list. Record both position and product ID. Repeat with each version. | [08a · Position](05-lists.md#lesson-08a) → [08b · Product identity](05-lists.md#lesson-08b) |
| Removing the last favorite traps the user on an empty screen. | Clear the query and disable the filter. If three products return, the source data is intact. If you cannot reach the filter, check whether the filter row sits inside the nonempty branch. | [Catalog assignment](../../homework/03-catalog/README.md) |
| The text stays the same but the number of Logcat entries changes. | Refresh the parent twice with the same list instance, then twice with new instances of equal content. Count initial rendering separately. The report shows skip eligibility, while SideEffect records applied work in this run. | [10a · Compiler and Logcat](07-runtime.md#lesson-10a) |

**Worked experiment record.** In 10b the starting stock is 10. The action adds 2 inside a draft. The inside read gives 12, the outside read before apply gives 10 and the outside read after apply gives 12. A second run should give 14, 12, 14. Mark each read site in the source. This turns “the UI shows an old value” into a precise account of which context saw which value. [Snapshot experiment](07-runtime.md#lesson-10b)
