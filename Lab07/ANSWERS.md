# Lab 7 — Answers

**1.1** `setContentView(R.layout.activity_rate)`

**1.2** Imperative — the code tells the View exactly what to change, step by step, instead of describing the screen from state.

**1.3** `addToBackStack("news")`. Without it, Back leaves the screen (closes the activity) instead of returning to the previous screen.

**1.4**

| Old piece | Replaced in Compose by… | Task |
|---|---|---|
| RatingBar in activity_rate.xml | `AndroidView` with `RatingBar(context)` inside `StarRating` | 2 |
| RateActivity + findViewById | `CourseRatingRoute` / `CourseRatingScreen` composables (no 2nd Activity) | 2 |
| label.text = … | `Text("You gave ${uiState.stars} stars")` redrawn from state | 2 |
| NewsFragment + WebView | `CampusWebPage` (`AndroidView` with `WebView`) inside `CampusNewsScreen` | 3 |
| FragmentTransaction + addToBackStack | `NavHost` + `navController.navigate(CampusNews)` | 4 |

**2.4** The text goes back to "You gave 0.0 stars" and the stars clear.

**2.5** `factory` printed once; `update` printed once at start and once for each of the three changes (4 times).

**2.6** After Reset the text says 0.0 but the stars stay at 4. The "state flows down" half is broken: the View is no longer updated from state.

**2.7** Because `fromUser` is false when the code (update) changes the rating, so the listener does not call `onStarsChange`.

**2.8** With `remember` the rating resets to 0 after rotation, because the Activity is recreated and `remember` is lost; `rememberSaveable` saves it in the saved instance state.

**3.4** The link opens in the external browser app instead of inside the screen.

**3.5** The page does not load (e.g. `net::ERR_CACHE_MISS` / web page not available).

**3.6** `factory` runs once; `update` runs on every recomposition, so `loadUrl` there would reload the page again and again.

**4.4**

| Action | Back stack (bottom → top) |
|---|---|
| App starts | Home |
| Tap Rate CSC 402 | Home, CourseRating(CSC 402) |
| Press system Back | Home |
| Tap Campus news | Home, CampusNews |
| Tap the Back button | Home |

**4.5** It replaced the `FragmentTransaction` (`replace<NewsFragment>`); `addToBackStack` was replaced by the NavController's back stack.

**4.6** ✔ One `<activity>` · ✔ no Fragment / findViewById · ✔ AndroidView only in StarRating and CampusWebPage · ✔ every screen is Route + Screen · ✔ only CourseApp touches navController.
