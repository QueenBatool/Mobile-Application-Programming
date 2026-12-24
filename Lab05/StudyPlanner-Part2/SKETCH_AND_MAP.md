# Semester App — Part 2: task detail sketch and map (P2.1)

**Task detail screen shows:** the task title, a Share button, a Back button.

**Needs in order to open:** the task title (so its route is `data class TaskDetail(val title: String)`).

**What the user can do:** `onShareClick`, `onBackClick`.

**Map**

```
PlannerHome  ──tap a task──▶  TaskDetail(title)
     ▲                              │
     └────────── Back ──────────────┘
```
