# Lab 5 — Answers

**1.1** `onWebsiteClick`, `onCallClick`, `onCoursesClick`

**1.4**

| Button | Action | Data (Uri) | Scheme | App that opened |
|---|---|---|---|---|
| University website | ACTION_VIEW | https://www.iau.edu.sa | https | Browser (Chrome) |
| Call the department | ACTION_DIAL | tel:0138000000 | tel | Phone (dialer) |

**1.5** A Toast "No app can open this". No app handles the `csc402` scheme, so `startActivity` threw `ActivityNotFoundException`, and the `catch` caught it instead of crashing.

**1.6** The app crashes. Logcat: `android.content.ActivityNotFoundException`.

**2.1** Home, Course list, Course detail.

**2.2** Course detail — it needs the course code.

**2.3** Home → `object Home`; Course list → `object CourseList`; Course detail → `data class CourseDetail(val code: String)`.

**3.3** It shows "CSC 231". The code was carried by `navController.navigate(CourseDetail(code))` and read back with `backStackEntry.toRoute()`.

**3.4** Course list, then Home. The NavHost / NavController handled the system Back by popping the back stack.

**3.5** No. It only calls the `onCourseClick(code)` lambda; `CourseApp` decides where to go.

**4.2** e.g. Gmail and Messages. No `try/catch` because `createChooser` always opens the system sheet, even with no matching app.

**4.3**

| Step | What you do | Back stack (bottom → top) |
|---|---|---|
| 1 | The app opens | Home |
| 2 | Tap Browse courses | Home, CourseList |
| 3 | Tap CSC 402 | Home, CourseList, CourseDetail(CSC 402) |
| 4 | Tap the on-screen Back button | Home, CourseList |
| 5 | Tap CSC 231 | Home, CourseList, CourseDetail(CSC 231) |

**4.4** Android Studio shows no error while editing. The app builds and runs, then crashes when tapping a course (navigating to CourseDetail), with a `SerializationException` saying the serializer for `CourseDetail` was not found (the class is not marked `@Serializable`).
