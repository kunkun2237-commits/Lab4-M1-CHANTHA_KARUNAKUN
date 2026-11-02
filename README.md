# Lab 4: Lotus Ledger (theme, resources, state)

Continues Lab 3. Own colours in light and dark, all text in resources (English + Khmer), and a dashboard that reacts: add, delete, undo.

## Open and run
1. Android Studio > File > Open > the folder that contains `settings.gradle.kts`.
2. Gradle JDK = 17 or 21 (File > Settings > Build, Execution, Deployment > Build Tools > Gradle).
3. Run on a device or emulator with Android 11 (API 30) or newer.

## Files (app/src/main/java/com/example/lotusledger)
| File | What it does |
|------|--------------|
| `Expense.kt` | data class with the exact fields from the lab (id is a UUID String) |
| `SampleData.kt` | starting list + `newSampleExpense()` used by the add button |
| `ExpenseLogic.kt` | month total, totals per category, sorting, money format |
| `LotusLedgerApp.kt` | the CALLER: holds the state (`mutableStateListOf`), handles add / delete / undo, writes the Log.d lines |
| `DashboardScreen.kt` | STATELESS screen: gets the list and the events as parameters |
| `ui/theme/Color.kt, Type.kt, Theme.kt` | light + dark colour schemes, type scale, dynamic color with my colours as fallback |
| `MainActivity.kt` | sets the theme, lifecycle logs from Lab 3 |
| `res/values/strings.xml`, `values-km/strings.xml`, `dimens.xml` | all text (EN + KM) and spacing |

## Requirement check
- Part 1 / D4: own palette (lotus rose, jade, gold) in `Color.kt`, shown in the app bar
- Part 2: `LotusLedgerTheme` with light + dark, follows phone dark mode, dynamic color on Android 12+, `LightColors` / `DarkColors` as fallback. Composables use only `MaterialTheme.colorScheme` roles and `MaterialTheme.typography`
- Part 3: no hardcoded text, spacing from `dimens.xml`, Khmer in `values-km`
- Part 4 stateless: `DashboardScreen(expenses, snackbarHostState, onAddClick, onDelete)`
- D5: floating action button adds ONE sample expense dated today
- Total and categories: plain `val` worked out from the list on every recomposition
- Empty message: `isEmpty` uses `derivedStateOf`, shown instead of the rows
- Delete: trash button at the end of each row. Undo: snackbar with an Undo button
- `Log.d("LotusLedger", ...)` on add, delete and undo

## Good to know
- On Android 12+ dynamic color uses the wallpaper colours, so my palette only shows on Android 11 or when `dynamicColor = false` in `MainActivity` / `LotusLedgerTheme`.
- The list lives in `remember`, so rotating the phone resets it to the sample data (a later lab fixes this with a ViewModel).
- All sample expenses are in USD. The total adds amounts without converting KHR to USD.
