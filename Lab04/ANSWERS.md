# Lab 4 — Answers

**1.1** `android:name=".MainActivity"`

**1.2** `<action android:name="android.intent.action.MAIN" />` and `<category android:name="android.intent.category.LAUNCHER" />`

**1.3** `super.onCreate(savedInstanceState)` → `enableEdgeToEdge()` → `setContent { ... }`

**1.4** The app still installs, but its icon disappears from the app drawer, so it cannot be opened from the launcher.

**2.1** Session title, the number of students checked in, and a "Check in" button.

**2.2** The checked-in count and whether the button is enabled (whether this student has checked in).

**2.3** `onCheckIn`

**3.5** In "Not checked in yet" the button is enabled; in "Already checked in" it is disabled. The field that caused it is `isCheckedIn`.

**4.4 Trace**

| Step | What happens | Which function |
|---|---|---|
| 1 | The user taps the Button | AttendanceScreen |
| 2 | The Button calls `onCheckIn` | AttendanceScreen → AttendanceRoute |
| 3 | The lambda builds a new state with `copy` (count + 1, isCheckedIn = true) | AttendanceRoute |
| 4 | `uiState` gets the new object; Compose sees the change | AttendanceRoute |
| 5 | The screen is drawn again with the new count and a disabled button | AttendanceScreen |

**4.6** Nothing changes on screen when tapping. Step 3/4 failed: the new value was calculated but never stored in `uiState`, so Compose had no change to redraw.
