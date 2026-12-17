---
title: "feature/reports"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [FilterOverlay](#filteroverlay) | 🟡 Partly | 👁️ Yes | ✓ |
| [TagsFilter](#tagsfilter) | ✅ Yes | — | ✓ |
| [TagFilter](#tagfilter) | ✅ Yes | — | ✓ |
| [ReportScreen](#reportscreen) | 🟡 Partly | — | ✓ |
| [ReportUiTest](#reportuitest) | ➖ Not applicable | — | ✓ |
| [ReportNoFilterUiTest](#reportnofilteruitest) | ➖ Not applicable | — | ✓ |

## FilterOverlay

**File:** [`feature/reports/src/main/java/com/ivy/reports/FilterOverlay.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/reports/src/main/java/com/ivy/reports/FilterOverlay.kt#L98) (line 98)

**`@Preview`:** 👁️ `Preview` (FilterOverlay.kt)

| Light | Dark |
|---|---|
| ![FilterOverlay, light theme](images/FilterOverlay.png) | ![FilterOverlay, dark theme](images/FilterOverlay-dark.png) |

**Responsibilities:** Reports filter panel: transaction type, period, accounts, categories, amount range, keywords and tags.

**Depends on:** [AmountCurrency (core)](/components/module-shared-ui-core/#amountcurrency-core), [AmountModal](/components/module-shared-ui-common/#amountmodal), [BottomFade](/components/module-shared-ui-core/#bottomfade), [CheckboxWithText](/components/module-shared-ui-core/#checkboxwithtext), [ChoosePeriodModal](/components/module-shared-ui-common/#chooseperiodmodal), [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton), [ItemIconSDefaultIcon](/components/module-shared-ui-core/#itemiconsdefaulticon), [PrimaryButton](/components/module-shared-ui-core/#primarybutton), [SecondaryButton](/components/module-shared-ui-core/#secondarybutton), [SelectableChip](/components/module-shared-ui-core/#selectablechip), [ShowTagModal](/components/module-shared-ui-common/#showtagmodal), [TagsFilter](/components/module-feature-reports/#tagsfilter), [TextInputSheet](/components/module-shared-ui-core/#textinputsheet)

**Used by:** [ReportScreen](/components/module-feature-reports/#reportscreen)

**Material 3:** 🟡 Partly — uses `HorizontalDivider`

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## TagsFilter

**File:** [`feature/reports/src/main/java/com/ivy/reports/FilterOverlay.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/reports/src/main/java/com/ivy/reports/FilterOverlay.kt#L472) (line 472)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![TagsFilter, light theme](images/TagsFilter.png) | ![TagsFilter, dark theme](images/TagsFilter-dark.png) |

**Responsibilities:** Reports filter section for included/excluded tags.

**Depends on:** [TagFilter](/components/module-feature-reports/#tagfilter)

**Used by:** [FilterOverlay](/components/module-feature-reports/#filteroverlay)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## TagFilter

**File:** [`feature/reports/src/main/java/com/ivy/reports/FilterOverlay.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/reports/src/main/java/com/ivy/reports/FilterOverlay.kt#L517) (line 517)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![TagFilter, light theme](images/TagFilter.png) | ![TagFilter, dark theme](images/TagFilter-dark.png) |

**Responsibilities:** One tag filter row: selected tags and the button to choose them.

**Depends on:** [AddTagButton](/components/module-shared-ui-common/#addtagbutton), [SecondaryButton](/components/module-shared-ui-core/#secondarybutton)

**Used by:** [TagsFilter](/components/module-feature-reports/#tagsfilter)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## ReportScreen

**File:** [`feature/reports/src/main/java/com/ivy/reports/ReportScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/reports/src/main/java/com/ivy/reports/ReportScreen.kt#L75) (line 75)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ReportScreen, light theme](../../../../../feature/reports/src/test/snapshots/images/com.ivy.report_ReportPaparazziTest_snapshot_Report_Screen%5BLight%5D.png) | ![ReportScreen, dark theme](../../../../../feature/reports/src/test/snapshots/images/com.ivy.report_ReportPaparazziTest_snapshot_Report_Screen%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Reports screen: filtered transaction list with totals and export.

**Depends on:** [BalanceRow](/components/module-shared-ui-common/#balancerow), [CheckboxWithText](/components/module-shared-ui-core/#checkboxwithtext), [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton), [FilterOverlay](/components/module-feature-reports/#filteroverlay), [IncomeExpensesCards](/components/module-shared-ui-common/#incomeexpensescards), [IvyTopBar](/components/module-shared-ui-core/#ivytopbar), [PrimaryButton](/components/module-shared-ui-core/#primarybutton), [SecondaryButton](/components/module-shared-ui-core/#secondarybutton)

**Used by:** [IvyNavGraph](/components/module-app/#ivynavgraph)

**Material 3:** 🟡 Partly — uses `HorizontalDivider`, `Icon`

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## ReportUiTest

**File:** [`feature/reports/src/main/java/com/ivy/reports/ReportScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/reports/src/main/java/com/ivy/reports/ReportScreen.kt#L534) (line 534)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ReportUiTest, light theme](../../../../../feature/reports/src/test/snapshots/images/com.ivy.report_ReportPaparazziTest_snapshot_Report_Screen%5BLight%5D.png) | ![ReportUiTest, dark theme](../../../../../feature/reports/src/test/snapshots/images/com.ivy.report_ReportPaparazziTest_snapshot_Report_Screen%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Screenshot-test hook for the Reports screen.

**Depends on:** no other app components (only Compose and Material 3)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.

## ReportNoFilterUiTest

**File:** [`feature/reports/src/main/java/com/ivy/reports/ReportScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/reports/src/main/java/com/ivy/reports/ReportScreen.kt#L542) (line 542)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ReportNoFilterUiTest, light theme](../../../../../feature/reports/src/test/snapshots/images/com.ivy.report_ReportPaparazziTest_snapshot_Report_Screen_no_filter%5BLight%5D.png) | ![ReportNoFilterUiTest, dark theme](../../../../../feature/reports/src/test/snapshots/images/com.ivy.report_ReportPaparazziTest_snapshot_Report_Screen_no_filter%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Screenshot-test hook for the Reports screen without a filter.

**Depends on:** no other app components (only Compose and Material 3)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.
