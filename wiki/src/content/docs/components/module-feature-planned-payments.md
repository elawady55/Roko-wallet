---
title: "feature/planned-payments"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [EditPlannedScreen](#editplannedscreen) | ✅ Yes | 👁️ Yes | ✓ |
| [RecurringRule](#recurringrule) | 🟡 Partly | 👁️ Yes | ✓ |
| [RecurringRuleModal](#recurringrulemodal) | ✅ Yes | 👁️ Yes | — |
| [PlannedPaymentCard](#plannedpaymentcard) | 🟡 Partly | 👁️ Yes | ✓ |
| [PlannedPaymentsBottomBar](#plannedpaymentsbottombar) | ✅ Yes | 👁️ Yes | ✓ |
| [PlannedPaymentsLazyColumn](#plannedpaymentslazycolumn) | ✅ Yes | — | — |
| [PlannedPaymentsScreen](#plannedpaymentsscreen) | ✅ Yes | — | ✓ |

## EditPlannedScreen

**File:** [`feature/planned-payments/src/main/java/com/ivy/planned/edit/EditPlannedScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/planned-payments/src/main/java/com/ivy/planned/edit/EditPlannedScreen.kt#L55) (line 55)

**`@Preview`:** 👁️ `Preview` (EditPlannedScreen.kt)

| Light | Dark |
|---|---|
| ![EditPlannedScreen, light theme](images/EditPlannedScreen.png) | ![EditPlannedScreen, dark theme](images/EditPlannedScreen-dark.png) |

**Responsibilities:** Planned payment editor: like the transaction editor plus the recurring rule.

**Depends on:** [AccountModal](/components/module-shared-ui-common/#accountmodal), [Category](/components/module-shared-ui-common/#category), [CategoryModal](/components/module-shared-ui-common/#categorymodal), [ChangeTransactionTypeModal](/components/module-shared-ui-common/#changetransactiontypemodal), [ChooseCategoryModal](/components/module-shared-ui-common/#choosecategorymodal), [DeleteDialog](/components/module-shared-ui-core/#deletedialog), [Description](/components/module-shared-ui-common/#description), [EditBottomSheet](/components/module-shared-ui-common/#editbottomsheet), [ModalSet](/components/module-shared-ui-core/#modalset), [OnScreenStart](/components/module-shared-ui-navigation/#onscreenstart), [RecurringRule](/components/module-feature-planned-payments/#recurringrule), [RecurringRuleModal](/components/module-feature-planned-payments/#recurringrulemodal), [TextInputSheet](/components/module-shared-ui-core/#textinputsheet), [Title](/components/module-shared-ui-common/#title), [Toolbar](/components/module-shared-ui-common/#toolbar)

**Used by:** [IvyNavGraph](/components/module-app/#ivynavgraph)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## RecurringRule

**File:** [`feature/planned-payments/src/main/java/com/ivy/planned/edit/RecurringRule.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/planned-payments/src/main/java/com/ivy/planned/edit/RecurringRule.kt#L33) (line 33)

**`@Preview`:** 👁️ `Preview_Empty` (RecurringRule.kt), `Preview_Repeat` (RecurringRule.kt), `Preview_OneTime` (RecurringRule.kt)

| Light | Dark |
|---|---|
| ![RecurringRule, light theme](images/RecurringRule.png) | ![RecurringRule, dark theme](images/RecurringRule-dark.png) |

**Responsibilities:** Planned payment editor row showing the start date and repeat interval.

**Depends on:** [AddPrimaryAttributeButton](/components/module-shared-ui-core/#addprimaryattributebutton)

**Used by:** [EditPlannedScreen](/components/module-feature-planned-payments/#editplannedscreen)

**Material 3:** 🟡 Partly — uses `Icon`, `Surface`

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## RecurringRuleModal

**File:** [`feature/planned-payments/src/main/java/com/ivy/planned/edit/RecurringRuleModal.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/planned-payments/src/main/java/com/ivy/planned/edit/RecurringRuleModal.kt#L62) (line 62)

**`@Preview`:** 👁️ `Preview_oneTime` (RecurringRuleModal.kt)

_No image: Shown in a Material 3 modal bottom sheet, which Paparazzi renders blank (the sheet's show animation never runs)._

**Responsibilities:** Bottom sheet to set a planned payment's start date and repeat interval.

**Depends on:** [IntervalPickerRow](/components/module-shared-ui-common/#intervalpickerrow), [IvyFormSheet](/components/module-shared-ui-core/#ivyformsheet)

**Used by:** [EditPlannedScreen](/components/module-feature-planned-payments/#editplannedscreen)

**Material 3:** ✅ Yes — uses `FilledIconButton`, `HorizontalDivider`, `Icon`, `OutlinedCard`, `SegmentedButton`, `SingleChoiceSegmentedButtonRow`

Built from Material 3 components and theme tokens; no migration needed.

## PlannedPaymentCard

**File:** [`feature/planned-payments/src/main/java/com/ivy/planned/list/PlannedPaymentCard.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/planned-payments/src/main/java/com/ivy/planned/list/PlannedPaymentCard.kt#L67) (line 67)

**`@Preview`:** 👁️ `Preview_oneTime` (PlannedPaymentCard.kt), `Preview_recurring` (PlannedPaymentCard.kt), `Preview_recurringError` (PlannedPaymentCard.kt)

| Light | Dark |
|---|---|
| ![PlannedPaymentCard, light theme](images/PlannedPaymentCard.png) | ![PlannedPaymentCard, dark theme](images/PlannedPaymentCard-dark.png) |

**Responsibilities:** Card for one planned payment: category, account, amount and next date.

**Depends on:** [PrimaryButton](/components/module-shared-ui-core/#primarybutton), [TypeAmountCurrency](/components/module-shared-ui-common/#typeamountcurrency)

**Material 3:** 🟡 Partly — uses `Icon`

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.
- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## PlannedPaymentsBottomBar

**File:** [`feature/planned-payments/src/main/java/com/ivy/planned/list/PlannedPaymentsBottomBar.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/planned-payments/src/main/java/com/ivy/planned/list/PlannedPaymentsBottomBar.kt#L27) (line 27)

**`@Preview`:** 👁️ `PreviewBottomBar` (PlannedPaymentsBottomBar.kt)

| Light | Dark |
|---|---|
| ![PlannedPaymentsBottomBar, light theme](images/PlannedPaymentsBottomBar.png) | ![PlannedPaymentsBottomBar, dark theme](images/PlannedPaymentsBottomBar-dark.png) |

**Responsibilities:** Bottom bar of the Planned payments screen: back and 'Add planned payment'.

**Depends on:** [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton), [SecondaryButton](/components/module-shared-ui-core/#secondarybutton)

**Used by:** [PlannedPaymentsScreen](/components/module-feature-planned-payments/#plannedpaymentsscreen)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## PlannedPaymentsLazyColumn

**File:** [`feature/planned-payments/src/main/java/com/ivy/planned/list/PlannedPaymentsLazyColumn.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/planned-payments/src/main/java/com/ivy/planned/list/PlannedPaymentsLazyColumn.kt#L41) (line 41)

**`@Preview`:** none

_No image: No preview, and it needs app state that a static sample can't provide._

**Responsibilities:** List of one-time and recurring planned payments in collapsible sections.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [PlannedPaymentsScreen](/components/module-feature-planned-payments/#plannedpaymentsscreen)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## PlannedPaymentsScreen

**File:** [`feature/planned-payments/src/main/java/com/ivy/planned/list/PlannedPaymentsScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/planned-payments/src/main/java/com/ivy/planned/list/PlannedPaymentsScreen.kt#L39) (line 39)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![PlannedPaymentsScreen, light theme](images/PlannedPaymentsScreen.png) | ![PlannedPaymentsScreen, dark theme](images/PlannedPaymentsScreen-dark.png) |

**Responsibilities:** Planned payments screen.

**Depends on:** [PlannedPaymentsBottomBar](/components/module-feature-planned-payments/#plannedpaymentsbottombar), [PlannedPaymentsLazyColumn](/components/module-feature-planned-payments/#plannedpaymentslazycolumn)

**Used by:** [IvyNavGraph](/components/module-app/#ivynavgraph)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.
