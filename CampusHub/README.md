# CampusHub (Android, Java + XML)

One app that contains **Assignment 2** (common screens) and **Assignment 3** (adapters, data, menus, tabs, drawer).
Min SDK 24 · Target SDK 34 · Java 8 · Material Components.

## Assignment 2 features
- **Splash** (2 s) → **Login**
- **Login**: email/username + password, Login / Register / Forgot Password buttons (LinearLayout)
- **Register**: name, email, password, confirm password with validation (ConstraintLayout)
- **Forgot Password**: email check → simulated recovery → **Reset Password** (new + confirm, validated)
- **Dashboard**: 2-column grid of cards with icons (GridLayout): Courses, Students, Profile, Light/Dark
- **Profile**: user info + Logout
- Resources: `strings.xml`, `values-ur/strings.xml` (alternative language), `values-night/colors.xml` (dark mode)
- Explicit Intents between all Activities; auth is simulated locally (`UserStore`, SharedPreferences)
- Demo login: **demo@campus.com / 123456** (or register a new user)

## Assignment 3 features
| Requirement | Where |
|---|---|
| Adapters | `CourseAdapter` (custom RecyclerView adapter), `ArrayAdapter` in `StudentsFragment` (ListView) |
| Data source | SQLite (`DBHelper`, full CRUD, seeded) for courses; string-array resource for students |
| Options menu | `menu_home.xml` in `HomeActivity` (Add, Refresh, Toggle dark mode, About, Logout) |
| Context menu | Long-press a course (Edit / Delete) or a student (View / Remove) |
| Popup menu | ⋮ button on each course card (View details / Share / Duplicate) |
| Tab navigation | `TabLayout` + `ViewPager2` → Courses tab, Students tab |
| Navigation drawer | `NavigationView` in `HomeActivity` → Courses, Students, Dashboard, Profile, About, Logout |

## Navigation flow
```
Splash → Login ─┬─ Register → (back to Login)
                ├─ Forgot Password → Reset Password → Login
                └─ Dashboard ─┬─ Courses card  → Home (tab 1)
                              ├─ Students card → Home (tab 2)
                              ├─ Profile card  → Profile → Logout → Login
                              └─ Light/Dark card (toggles night mode)
Home (Drawer + Tabs + Options menu) ↔ Dashboard / Profile / Logout
```

## Run
Open the folder in Android Studio (Hedgehog or newer) → let Gradle sync → Run on an emulator/device.
