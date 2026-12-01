package dev.lessons.compose

data class Checkpoint(val question: String, val answer: String)

val checkpoints = mapOf(
    "00" to Checkpoint(
        "How can you show two different greetings using the same function?",
        "Give the function a name parameter and use it in Text. Call it twice from a Column with different names. Lesson 02a shows a working version."
    ),
    "01a" to Checkpoint(
        "Which two view properties must the listener update?",
        "The star’s visibility and the button’s text. Remove the text assignment and the star still toggles while the label stays stale."
    ),
    "01b" to Checkpoint(
        "Where is the star created after the tap?",
        "The click handler changes favorite. When the composable reads true, its if branch includes Text. When false, that call leaves the composition."
    ),
    "02a" to Checkpoint(
        "If you change only the first name argument, what changes?",
        "Only the first greeting shows the new name. The two calls share a definition and receive different input."
    ),
    "02b" to Checkpoint(
        "Can the click handler directly call a composable?",
        "A normal onClick callback has no composable calling context. Update state in the handler and describe the resulting content inside the composable lambda."
    ),
    "02p" to Checkpoint(
        "What belongs to the shared card?",
        "The card owns the heading and spacing. Each caller supplies its body at the content call."
    ),
    "02s" to Checkpoint(
        "Where does the extra line enter the composition?",
        "At the content call inside the Pickup card. The two invocations use different lambdas."
    ),
    "03" to Checkpoint(
        "Who supplies the Composer when Message is called?",
        "The compiler plugin rewrites the call and passes the composition context. Message(text, composer, …) is a teaching sketch; generated parameters and optimizations depend on the compiler."
    ),
    "04a" to Checkpoint(
        "What values do you expect after three taps on Upper and one on Lower?",
        "Upper 3, Lower 1. Each call remembers its own counter at its own position. Sharing the function definition does not share its state."
    ),
    "04b" to Checkpoint(
        "What survives hiding and showing the upper counter?",
        "The lower value survives. Removing the upper call discards its remembered state. Showing it again runs its initializer."
    ),
    "05a" to Checkpoint(
        "Starting at zero, write plain twice and observable once. Predict both labels.",
        "After the first two taps both labels still show zero. The plain field already holds 2. The observable write causes the scope to read both again, so the labels become 2 and 1."
    ),
    "05" to Checkpoint(
        "Which line establishes a dependency on the counter?",
        "CounterValue reads count.value while describing its text. Passing the State object alone does not read its value. A new count invalidates the reading scope; the fixed heading has no such dependency."
    ),
    "06a" to Checkpoint(
        "Which value survives recreation? Would you store an order history this way?",
        "The saveable string can be restored through saved instance state. The ordinary remembered string is initialized again. Keep long-lived order records in persistent storage."
    ),
    "06b" to Checkpoint(
        "Where would a second Reset button send its event?",
        "To the owner of quantity. Both the selector and summary receive that same value, so resetting it once updates both."
    ),
    "06c" to Checkpoint(
        "What changes when the caller puts padding around the Surface?",
        "The gap is outside the colored surface. Padding on the inner Text adds space inside the colored area. The theme switch changes the colors while the name stays in state."
    ),
    "06d" to Checkpoint(
        "Would remembering an ordinary MutableList make add observable?",
        "No. An ordinary list keeps the new element but has no snapshot write to notify these readers. Use a state list for in-place edits, or store an immutable list in state and assign a new list. The sequence here is 1, 2, 3, 2."
    ),
    "06e" to Checkpoint(
        "Which values does Android need in order to restore the bookmark?",
        "The Int page number and Boolean mark. restore rebuilds a Bookmark from those values. Expect Page: 3 and Marked after recreation."
    ),
    "06f" to Checkpoint(
        "Why does the outside label keep its initial value?",
        "A read of current uses the nearest provider above that call. Outside uses the default Standard. Inside changes from Compact to Large and back."
    ),
    "06g" to Checkpoint(
        "Does switching back recover the first count of two?",
        "No. A key change replaces the remembered value at that position. Both switches initialize a fresh zero."
    ),
    "07a" to Checkpoint(
        "Which change can update pixels without measuring the box again?",
        "Color is read inside drawBehind. Changing it invalidates drawing. Size is read during composition and changing it can require measurement and placement."
    ),
    "07b" to Checkpoint(
        "What happens if you move the badge alignment to the outer Row?",
        "BoxScope.align positions a child inside its Box. Row uses a different alignment contract; outer alignment positions the whole avatar relative to its neighbor."
    ),
    "07c" to Checkpoint(
        "Which counter responds when you tap the outer colored padding?",
        "Only the first. Its clickable wraps the padding. Both inner targets are at least 48 dp tall so minimum touch-target expansion does not obscure the comparison."
    ),
    "07d" to Checkpoint(
        "Why does the price have room in the second row?",
        "The Row measures the unweighted price first. The title receives the remaining width through weight. maxLines and ellipsis control how its text fits there."
    ),
    "07e" to Checkpoint(
        "Can the layout change while the phone stays in portrait?",
        "Yes. The small box stacks the labels; the wide box places them on one row. If the parent offers under 180 dp, both settings stay compact."
    ),
    "07f" to Checkpoint(
        "With enough space, what is the side length for size(96.dp).size(48.dp)?",
        "96 dp. The outer modifier passes tight 96 dp constraints inward. Swapping the calls yields 48 dp. The parent can still impose a smaller maximum."
    ),
    "07p" to Checkpoint(
        "Which values require saved state?",
        "Save the quantity. Calculate the total and whether each button is enabled from that same number."
    ),
    "07s" to Checkpoint(
        "What survives rotation at four tickets?",
        "Quantity restores as 4. The total is recalculated as 48 and More is disabled. One Less gives 36."
    ),
    "08a" to Checkpoint(
        "Which product appears expanded after reversing the default list?",
        "Expand Notebook first. After reversing, Bag occupies its old position and shows its own details there. Position was the implicit identity."
    ),
    "08b" to Checkpoint(
        "Which product appears expanded when product IDs are keys?",
        "Notebook moves to the last position and stays expanded. Its stable ID identifies the same item across reordering."
    ),
    "08c" to Checkpoint(
        "Could this model show Loading and Failed at the same time?",
        "The when expression renders one variant of RequestResult. Retry sets Loading, increments the request key and starts a new coroutine. Loaded carries the topics for rendering."
    ),
    "09p" to Checkpoint(
        "How will you prove that filtering did not delete the original products?",
        "Turn Favorites only off after removing the last favorite. All three products should return with an empty query. Compare your implementation with CatalogWorkshop only after trying the cases."
    ),
    "09" to Checkpoint(
        "How many writable copies of the filtered list are needed?",
        "None. Store query, favorites and the filter choice. Derive the visible items. Removing the final favorite produces an empty result; disabling the filter restores all products matching the query."
    ),
    "09b" to Checkpoint(
        "What owns the selected topic and the completion record?",
        "The selection is saveable UI state. The Activity-scoped ViewModel keeps completion across configuration changes and lesson visits in this Activity. A new process needs saved or persistent data to restore it."
    ),
    "10a" to Checkpoint(
        "Why can two lists with equal contents produce different work?",
        "LabelSummary receives a List. Reuse on passes the same instance. Reuse off allocates an equal list with a new identity on each parent refresh. Compare the applied messages with the compiler report."
    ),
    "10b" to Checkpoint(
        "Why does the outside read see 10 while the first inside read sees 12?",
        "Both reads access the same state object under different snapshots. The isolated write becomes visible outside after a successful apply. The next experiment starts at 12."
    ),
    "10c" to Checkpoint(
        "When does the delayed reply run again?",
        "Changing the channel cancels the old delay and starts a job for the new key. Removing the call cancels its job. Re-entering starts a new job even for the same channel."
    ),
    "10c1" to Checkpoint(
        "Why does sending while disconnected leave the last received message unchanged?",
        "Leaving the branch runs onDispose and clears the listener. The last B message remains. Reconnecting registers a new listener, so the next signal reports A."
    ),
    "10c2" to Checkpoint(
        "Should recomposition by itself send a second message?",
        "No. Launch runs inside the click callback. The first job ends as Cancelled; the next completes as Sent. Leaving this screen cancels jobs in its scope."
    ),
    "10d" to Checkpoint(
        "Which read makes the marker move without changing its measured width?",
        "The placement block reads atEnd.value. The child keeps its measured width. The end position is the available width minus the marker width, relative to the layout direction."
    ),
    "10e" to Checkpoint(
        "Why does the badge keep the same label from three to four units?",
        "Both inputs map to true. The badge observes the derived value, while the count reader observes every unit. If the badge read units directly, each change would invalidate its reading scope."
    )
)
