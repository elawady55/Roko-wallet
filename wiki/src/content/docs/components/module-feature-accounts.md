---
title: "feature/accounts"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [AccountsTab](#accountstab) | 🟡 Partly | — | ✓ |
| [AccountsTabNonCompactUITest](#accountstabnoncompactuitest) | ➖ Not applicable | — | ✓ |
| [AccountsTabCompactUITest](#accountstabcompactuitest) | ➖ Not applicable | — | ✓ |
| [IncomeExpensesRow](#incomeexpensesrow) | 🟡 Partly | — | ✓ |

## AccountsTab

**File:** [`feature/accounts/src/main/java/com/ivy/accounts/AccountsTab.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/accounts/src/main/java/com/ivy/accounts/AccountsTab.kt#L67) (line 67)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![AccountsTab, light theme](../../../../../feature/accounts/src/test/snapshots/images/com.ivy.accounts_AccountsTabPaparazziTest_snapshot_accountTab_nonCompact_composable%5BLight%5D.png) | ![AccountsTab, dark theme](../../../../../feature/accounts/src/test/snapshots/images/com.ivy.accounts_AccountsTabPaparazziTest_snapshot_accountTab_nonCompact_composable%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Accounts tab of the main screen: gets AccountsViewModel and renders the list of accounts with their balances.

**Depends on:** [BalanceRow](/components/module-shared-ui-common/#balancerow), [BalanceRowMini](/components/module-shared-ui-common/#balancerowmini), [IncomeExpensesRow](/components/module-feature-accounts/#incomeexpensesrow), [ItemIconSDefaultIcon](/components/module-shared-ui-core/#itemiconsdefaulticon), [ReorderButton](/components/module-shared-ui-common/#reorderbutton)

**Used by:** [MainScreen](/components/module-feature-main/#mainscreen)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
- **Ad-hoc borders.** Use `OutlinedCard`/`OutlinedButton`, or `outlineVariant` through an M3 component.

## AccountsTabNonCompactUITest

**File:** [`feature/accounts/src/main/java/com/ivy/accounts/AccountsTab.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/accounts/src/main/java/com/ivy/accounts/AccountsTab.kt#L514) (line 514)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![AccountsTabNonCompactUITest, light theme](../../../../../feature/accounts/src/test/snapshots/images/com.ivy.accounts_AccountsTabPaparazziTest_snapshot_accountTab_nonCompact_composable%5BLight%5D.png) | ![AccountsTabNonCompactUITest, dark theme](../../../../../feature/accounts/src/test/snapshots/images/com.ivy.accounts_AccountsTabPaparazziTest_snapshot_accountTab_nonCompact_composable%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Screenshot-test hook: the Accounts tab with static data in normal mode.

**Depends on:** no other app components (only Compose and Material 3)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.

## AccountsTabCompactUITest

**File:** [`feature/accounts/src/main/java/com/ivy/accounts/AccountsTab.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/accounts/src/main/java/com/ivy/accounts/AccountsTab.kt#L524) (line 524)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![AccountsTabCompactUITest, light theme](../../../../../feature/accounts/src/test/snapshots/images/com.ivy.accounts_AccountsTabPaparazziTest_snapshot_accountTab_compact_composable%5BLight%5D.png) | ![AccountsTabCompactUITest, dark theme](../../../../../feature/accounts/src/test/snapshots/images/com.ivy.accounts_AccountsTabPaparazziTest_snapshot_accountTab_compact_composable%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Screenshot-test hook: the Accounts tab with static data in compact mode.

**Depends on:** no other app components (only Compose and Material 3)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.

## IncomeExpensesRow

**File:** [`feature/accounts/src/main/java/com/ivy/accounts/IncomeExpensesRow.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/accounts/src/main/java/com/ivy/accounts/IncomeExpensesRow.kt#L24) (line 24)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![IncomeExpensesRow, light theme](images/IncomeExpensesRow.png) | ![IncomeExpensesRow, dark theme](images/IncomeExpensesRow-dark.png) |

**Responsibilities:** Two-column row showing an income and an expenses amount with labels and a divider (used in account cards).

**Depends on:** [AmountCurrency (core)](/components/module-shared-ui-core/#amountcurrency-core)

**Used by:** [AccountsTab](/components/module-feature-accounts/#accountstab)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.
