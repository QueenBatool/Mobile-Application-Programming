# Semester App — Part 1: home screen state list (P1.1)

**What the screen shows**
- A greeting with my name
- A progress line, e.g. "3 of 7 done"
- A "Mark one task done" button

**What can change while the app runs (the state)**
- Number of done tasks (and so the progress line)
- Whether the button is enabled (it switches off when everything is done)
- Total number of tasks

**What the user can do (events)**
- `onMarkDoneClick` — mark one task done
