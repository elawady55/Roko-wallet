---
title: "feature/categories"
sidebar:
  order: 1
---

| Component | Material 3 | Image |
|---|---|---|
| [CategoriesBottomBar](#categoriesbottombar) 👁️ | ✅ Yes | ✓ |
| [CategoriesScreen](#categoriesscreen) | 🟡 Partly | ✓ |
| [AddedSpent](#addedspent) 👁️ | 🟡 Partly | ✓ |
| [SortModal](#sortmodal) | 🟡 Partly | — |
| [CategoriesScreenUiTest](#categoriesscreenuitest) | ➖ Not applicable | ✓ |
| [CategoriesScreenWithSearchBarUiTest](#categoriesscreenwithsearchbaruitest) | ➖ Not applicable | ✓ |
| [CategoriesScreenCompactUiTest](#categoriesscreencompactuitest) | ➖ Not applicable | ✓ |
| [CategoriesScreenWithSearchBarCompactUiTest](#categoriesscreenwithsearchbarcompactuitest) | ➖ Not applicable | ✓ |

## CategoriesBottomBar

**File:** [`feature/categories/src/main/java/com/ivy/categories/CategoriesBottomBar.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/categories/src/main/java/com/ivy/categories/CategoriesBottomBar.kt#L18) (line 18) 👁️

| Light | Dark |
|---|---|
| ![CategoriesBottomBar, light theme](images/CategoriesBottomBar.png) | ![CategoriesBottomBar, dark theme](images/CategoriesBottomBar-dark.png) |

**Responsibilities:** Bottom bar of the Categories screen: back button and 'Add category' action.

**Depends on:** [BackActionsBar](/components/module-shared-ui-core/#backactionsbar), [PrimaryButton](/components/module-shared-ui-core/#primarybutton)

**Used by:** [CategoriesScreen](/components/module-feature-categories/#categoriesscreen)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## CategoriesScreen

**File:** [`feature/categories/src/main/java/com/ivy/categories/CategoriesScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/categories/src/main/java/com/ivy/categories/CategoriesScreen.kt#L93) (line 93)

| Light | Dark |
|---|---|
| ![CategoriesScreen, light theme](../../../../../feature/categories/src/test/snapshots/images/com.ivy.categories_CategoriesScreenPaparazziTest_snapshot_Categories_nonCompact_Screen%5BLight%5D.png) | ![CategoriesScreen, dark theme](../../../../../feature/categories/src/test/snapshots/images/com.ivy.categories_CategoriesScreenPaparazziTest_snapshot_Categories_nonCompact_Screen%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Categories screen: list of categories with monthly income/expenses, search and sorting.

**Depends on:** [AddedSpent](/components/module-feature-categories/#addedspent), [BalanceRow](/components/module-shared-ui-common/#balancerow), [CategoriesBottomBar](/components/module-feature-categories/#categoriesbottombar), [CategoryModal](/components/module-shared-ui-common/#categorymodal), [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton), [ItemIconSDefaultIcon](/components/module-shared-ui-core/#itemiconsdefaulticon), [IvySearchField](/components/module-shared-ui-core/#ivysearchfield), [ReorderButton](/components/module-shared-ui-common/#reorderbutton), [SortModal](/components/module-feature-categories/#sortmodal)

**Used by:** [IvyNavGraph](/components/module-app/#ivynavgraph)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.
- **Ad-hoc borders.** Use `OutlinedCard`/`OutlinedButton`, or `outlineVariant` through an M3 component.

## AddedSpent

**File:** [`feature/categories/src/main/java/com/ivy/categories/CategoriesScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/categories/src/main/java/com/ivy/categories/CategoriesScreen.kt#L399) (line 399) 👁️

| Light | Dark |
|---|---|
| ![AddedSpent, light theme](images/AddedSpent.png) | ![AddedSpent, dark theme](images/AddedSpent-dark.png) |

**Responsibilities:** Row with a category's monthly income and expenses.

**Depends on:** [AmountCurrency (core)](/components/module-shared-ui-core/#amountcurrency-core)

**Used by:** [CategoriesScreen](/components/module-feature-categories/#categoriesscreen)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## SortModal

**File:** [`feature/categories/src/main/java/com/ivy/categories/CategoriesScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/categories/src/main/java/com/ivy/categories/CategoriesScreen.kt#L560) (line 560)

_No image: Shown in a Material 3 modal bottom sheet, which Paparazzi renders blank (the sheet's show animation never runs)._

**Responsibilities:** Bottom sheet to choose the sort order of the categories list.

**Depends on:** [IvyBottomSheet](/components/module-shared-ui-core/#ivybottomsheet), [ModalSet](/components/module-shared-ui-core/#modalset), [ModalTitle](/components/module-shared-ui-core/#modaltitle)

**Used by:** [CategoriesScreen](/components/module-feature-categories/#categoriesscreen)

**Material 3:** 🟡 Partly — uses `Icon`

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
- **Gradient fills.** Replace gradients with solid `colorScheme` roles (e.g. `primaryContainer`/`onPrimaryContainer`).

## CategoriesScreenUiTest

**File:** [`feature/categories/src/main/java/com/ivy/categories/CategoriesScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/categories/src/main/java/com/ivy/categories/CategoriesScreen.kt#L884) (line 884)

| Light | Dark |
|---|---|
| ![CategoriesScreenUiTest, light theme](../../../../../feature/categories/src/test/snapshots/images/com.ivy.categories_CategoriesScreenPaparazziTest_snapshot_Categories_nonCompact_Screen%5BLight%5D.png) | ![CategoriesScreenUiTest, dark theme](../../../../../feature/categories/src/test/snapshots/images/com.ivy.categories_CategoriesScreenPaparazziTest_snapshot_Categories_nonCompact_Screen%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Screenshot-test hook for the Categories screen.

**Depends on:** no other app components (only Compose and Material 3)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.

## CategoriesScreenWithSearchBarUiTest

**File:** [`feature/categories/src/main/java/com/ivy/categories/CategoriesScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/categories/src/main/java/com/ivy/categories/CategoriesScreen.kt#L894) (line 894)

| Light | Dark |
|---|---|
| ![CategoriesScreenWithSearchBarUiTest, light theme](../../../../../feature/categories/src/test/snapshots/images/com.ivy.categories_CategoriesScreenPaparazziTest_snapshot_Categories_nonCompact_Screen_with_search_bar%5BLight%5D.png) | ![CategoriesScreenWithSearchBarUiTest, dark theme](../../../../../feature/categories/src/test/snapshots/images/com.ivy.categories_CategoriesScreenPaparazziTest_snapshot_Categories_nonCompact_Screen_with_search_bar%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Screenshot-test hook for the Categories screen with the search bar open.

**Depends on:** no other app components (only Compose and Material 3)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.

## CategoriesScreenCompactUiTest

**File:** [`feature/categories/src/main/java/com/ivy/categories/CategoriesScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/categories/src/main/java/com/ivy/categories/CategoriesScreen.kt#L904) (line 904)

| Light | Dark |
|---|---|
| ![CategoriesScreenCompactUiTest, light theme](../../../../../feature/categories/src/test/snapshots/images/com.ivy.categories_CategoriesScreenPaparazziTest_snapshot_Categories_compact_Screen%5BLight%5D.png) | ![CategoriesScreenCompactUiTest, dark theme](../../../../../feature/categories/src/test/snapshots/images/com.ivy.categories_CategoriesScreenPaparazziTest_snapshot_Categories_compact_Screen%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Screenshot-test hook for the Categories screen in compact mode.

**Depends on:** no other app components (only Compose and Material 3)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.

## CategoriesScreenWithSearchBarCompactUiTest

**File:** [`feature/categories/src/main/java/com/ivy/categories/CategoriesScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/categories/src/main/java/com/ivy/categories/CategoriesScreen.kt#L914) (line 914)

| Light | Dark |
|---|---|
| ![CategoriesScreenWithSearchBarCompactUiTest, light theme](../../../../../feature/categories/src/test/snapshots/images/com.ivy.categories_CategoriesScreenPaparazziTest_snapshot_Categories_compact_Screen_with_search_bar%5BLight%5D.png) | ![CategoriesScreenWithSearchBarCompactUiTest, dark theme](../../../../../feature/categories/src/test/snapshots/images/com.ivy.categories_CategoriesScreenPaparazziTest_snapshot_Categories_compact_Screen_with_search_bar%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Screenshot-test hook for the compact Categories screen with search.

**Depends on:** no other app components (only Compose and Material 3)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.
