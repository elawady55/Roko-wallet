---
title: "Used components"
sidebar:
  order: 0
---

All 190 non-private composables in the app, one page per module. Each entry has its file, an image, its responsibilities, the app components it depends on and is used by, and whether it follows Material 3, with a migration plan if it doesn't.

See the [component graph](/components/graph/) for what depends on what.

## Summary

| Material 3 | Components |
|---|---|
| ✅ Yes — only M3 components and theme tokens | 100 |
| 🟡 Partly — M3 tokens, but some hand-built styling | 79 |
| ❌ No — mostly hand-built styling | 6 |
| ➖ Not applicable — Glance widget | 5 |

Screenshot-test hooks and composables with no UI of their own (28) are listed on the [Helpers](/components/helpers/) page instead.

👁️ marks a component that has a `@Preview`.

184 components have images, in the light and dark theme side by side. Screens with a Paparazzi screenshot test show that test's committed baseline. The other images are rendered with Paparazzi (Pixel 6 Pro) from the component's `@Preview`, whose static sample data lives in the source (in the component's own file). Each module's `WikiPreviewsTest` lists which preview shows which component; `wiki/scripts/render-images.sh` renders them all and crops them into this wiki.

## How the status is decided

The status comes from reading each component's source, including the private composables it calls. A component counts as following Material 3 when it is built from `androidx.compose.material3` components and reads colors, type and shapes from `MaterialTheme`. These patterns count against it:

- clickable `Row`/`Box` layouts instead of M3 buttons, cards, list items or chips
- gradient fills
- hardcoded `fontSize`, `RoundedCornerShape`/`CircleShape` and borders
- colors from `IvyTheme.extraColors`, which are outside the M3 color scheme

Custom drawing is noted but is acceptable where M3 has nothing similar, like the pie chart.

## Findings

- **Several composables cast `LocalContext` to `RootScreen`** (import instructions, settings, the Home more menu, customer journey cards, the archived privacy step). Outside `RootActivity` they crash, so their Android Studio previews fail; the wiki images were rendered with a test context that implements `RootScreen`.
- **Fixed: bottom sheets.** Material 3 sheets start hidden and slide in, so previews showed nothing. Every sheet now gets its state from `rememberIvySheetState()`, which starts expanded in previews (`LocalInspectionMode`).
- **Fixed: `AmountKeyboard`** read a Hilt entry point inside the composable, which crashed every preview containing it. It now reads `LocalStandardKeypadLayout`, which `RootActivity` provides from the setting.
- **`IvyTheme.extraColors`** (green, red, orange, …) is the most common reason a component is only partly M3. Moving those colors into M3 custom color roles would fix many components at once.

## Modules

| Module | Components | ✅ | 🟡 | ❌ | ➖ |
|---|---|---|---|---|---|
| [shared/ui/core](/components/module-shared-ui-core/) | 39 | 28 | 10 | 1 | 0 |
| [shared/ui/common](/components/module-shared-ui-common/) | 42 | 15 | 27 | 0 | 0 |
| [app](/components/module-app/) | 1 | 0 | 1 | 0 | 0 |
| [feature/accounts](/components/module-feature-accounts/) | 2 | 0 | 2 | 0 | 0 |
| [feature/attributions](/components/module-feature-attributions/) | 1 | 0 | 1 | 0 | 0 |
| [feature/balance](/components/module-feature-balance/) | 1 | 0 | 1 | 0 | 0 |
| [feature/budgets](/components/module-feature-budgets/) | 4 | 3 | 1 | 0 | 0 |
| [feature/categories](/components/module-feature-categories/) | 4 | 1 | 3 | 0 | 0 |
| [feature/contributors](/components/module-feature-contributors/) | 1 | 1 | 0 | 0 | 0 |
| [feature/disclaimer](/components/module-feature-disclaimer/) | 6 | 5 | 1 | 0 | 0 |
| [feature/edit-transaction](/components/module-feature-edit-transaction/) | 2 | 1 | 1 | 0 | 0 |
| [feature/exchange-rates](/components/module-feature-exchange-rates/) | 4 | 2 | 2 | 0 | 0 |
| [feature/features](/components/module-feature-features/) | 1 | 1 | 0 | 0 | 0 |
| [feature/home](/components/module-feature-home/) | 10 | 7 | 2 | 1 | 0 |
| [feature/import-data](/components/module-feature-import-data/) | 23 | 16 | 7 | 0 | 0 |
| [feature/loans](/components/module-feature-loans/) | 7 | 3 | 3 | 1 | 0 |
| [feature/main](/components/module-feature-main/) | 2 | 1 | 1 | 0 | 0 |
| [feature/onboarding](/components/module-feature-onboarding/) | 11 | 3 | 7 | 1 | 0 |
| [feature/piechart](/components/module-feature-piechart/) | 3 | 0 | 2 | 1 | 0 |
| [feature/planned-payments](/components/module-feature-planned-payments/) | 7 | 5 | 2 | 0 | 0 |
| [feature/poll/impl](/components/module-feature-poll-impl/) | 5 | 4 | 1 | 0 | 0 |
| [feature/releases](/components/module-feature-releases/) | 1 | 1 | 0 | 0 | 0 |
| [feature/reports](/components/module-feature-reports/) | 4 | 2 | 2 | 0 | 0 |
| [feature/search](/components/module-feature-search/) | 1 | 1 | 0 | 0 | 0 |
| [feature/settings](/components/module-feature-settings/) | 2 | 0 | 1 | 1 | 0 |
| [feature/transactions](/components/module-feature-transactions/) | 1 | 0 | 1 | 0 | 0 |
| [widget/balance](/components/module-widget-balance/) | 5 | 0 | 0 | 0 | 5 |
