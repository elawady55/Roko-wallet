---
title: "Used components"
sidebar:
  order: 0
---

All 218 non-private composables in the app, one page per module. Each entry has its file, an image, its responsibilities, the app components it depends on and is used by, and whether it follows Material 3, with a migration plan if it doesn't.

See the [component graph](/components/graph/) for what depends on what.

## Summary

| Material 3 | Components |
|---|---|
| ✅ Yes — only M3 components and theme tokens | 101 |
| 🟡 Partly — M3 tokens, but some hand-built styling | 79 |
| ❌ No — mostly hand-built styling | 6 |
| ➖ Not applicable — no UI of its own, test hook or Glance widget | 32 |

👁️ marks a component that has a `@Preview`.

170 components have images, in the light and dark theme side by side. Screens with a Paparazzi screenshot test show that test's committed baseline. The other images are rendered with Paparazzi (Pixel 6 Pro) from the component's `@Preview`, whose static sample data lives in the source (in the component's own file). Each module's `WikiPreviewsTest` lists which preview shows which component; `wiki/scripts/render-images.sh` renders them all and crops them into this wiki.

## How the status is decided

The status comes from reading each component's source, including the private composables it calls. A component counts as following Material 3 when it is built from `androidx.compose.material3` components and reads colors, type and shapes from `MaterialTheme`. These patterns count against it:

- clickable `Row`/`Box` layouts instead of M3 buttons, cards, list items or chips
- gradient fills
- hardcoded `fontSize`, `RoundedCornerShape`/`CircleShape` and borders
- colors from `IvyTheme.extraColors`, which are outside the M3 color scheme

Custom drawing is noted but is acceptable where M3 has nothing similar, like the pie chart.

## Findings

- **Bottom sheets can't be previewed.** Every modal built on `IvyBottomSheet`, `IvyFormSheet`, `TextInputSheet` or `ModalBottomSheet` renders blank in Paparazzi and Android Studio previews, because the M3 sheet starts hidden and animates in.
- **`AmountKeyboard` reads a Hilt entry point inside the composable** (`shared/ui/common/.../AmountModal.kt`). That crashes every preview and screenshot that contains it: `AmountInput`, `AmountModal`, `CalculatorModal`, the transaction editor and `LoanRecordModal`.
- **Several composables cast `LocalContext` to `RootScreen`** (import instructions, settings, the Home more menu, customer journey cards, the archived privacy step). Outside `RootActivity` they crash, so Android Studio previews fail; the wiki images were rendered with a test context that implements `RootScreen`.
- **`IvyTheme.extraColors`** (green, red, orange, …) is the most common reason a component is only partly M3. Moving those colors into M3 custom color roles would fix many components at once.

## Modules

| Module | Components | ✅ | 🟡 | ❌ | ➖ |
|---|---|---|---|---|---|
| [shared/ui/core](/components/module-shared-ui-core/) | 43 | 29 | 10 | 1 | 3 |
| [shared/ui/common](/components/module-shared-ui-common/) | 42 | 15 | 27 | 0 | 0 |
| [shared/ui/navigation](/components/module-shared-ui-navigation/) | 2 | 0 | 0 | 0 | 2 |
| [app](/components/module-app/) | 2 | 0 | 1 | 0 | 1 |
| [feature/accounts](/components/module-feature-accounts/) | 4 | 0 | 2 | 0 | 2 |
| [feature/attributions](/components/module-feature-attributions/) | 2 | 0 | 1 | 0 | 1 |
| [feature/balance](/components/module-feature-balance/) | 2 | 0 | 1 | 0 | 1 |
| [feature/budgets](/components/module-feature-budgets/) | 4 | 3 | 1 | 0 | 0 |
| [feature/categories](/components/module-feature-categories/) | 8 | 1 | 3 | 0 | 4 |
| [feature/contributors](/components/module-feature-contributors/) | 2 | 1 | 0 | 0 | 1 |
| [feature/disclaimer](/components/module-feature-disclaimer/) | 6 | 5 | 1 | 0 | 0 |
| [feature/edit-transaction](/components/module-feature-edit-transaction/) | 3 | 1 | 1 | 0 | 1 |
| [feature/exchange-rates](/components/module-feature-exchange-rates/) | 5 | 2 | 2 | 0 | 1 |
| [feature/features](/components/module-feature-features/) | 1 | 1 | 0 | 0 | 0 |
| [feature/home](/components/module-feature-home/) | 11 | 7 | 2 | 1 | 1 |
| [feature/import-data](/components/module-feature-import-data/) | 25 | 16 | 7 | 0 | 2 |
| [feature/loans](/components/module-feature-loans/) | 9 | 3 | 3 | 1 | 2 |
| [feature/main](/components/module-feature-main/) | 2 | 1 | 1 | 0 | 0 |
| [feature/onboarding](/components/module-feature-onboarding/) | 11 | 3 | 7 | 1 | 0 |
| [feature/piechart](/components/module-feature-piechart/) | 3 | 0 | 2 | 1 | 0 |
| [feature/planned-payments](/components/module-feature-planned-payments/) | 7 | 5 | 2 | 0 | 0 |
| [feature/poll/impl](/components/module-feature-poll-impl/) | 5 | 4 | 1 | 0 | 0 |
| [feature/releases](/components/module-feature-releases/) | 1 | 1 | 0 | 0 | 0 |
| [feature/reports](/components/module-feature-reports/) | 6 | 2 | 2 | 0 | 2 |
| [feature/search](/components/module-feature-search/) | 2 | 1 | 0 | 0 | 1 |
| [feature/settings](/components/module-feature-settings/) | 3 | 0 | 1 | 1 | 1 |
| [feature/transactions](/components/module-feature-transactions/) | 2 | 0 | 1 | 0 | 1 |
| [widget/balance](/components/module-widget-balance/) | 5 | 0 | 0 | 0 | 5 |
