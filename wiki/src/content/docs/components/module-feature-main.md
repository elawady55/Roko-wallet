---
title: "feature/main"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [BottomBar](#bottombar) | 🟡 Partly | — | ✓ |
| [MainScreen](#mainscreen) | ✅ Yes | — | — |

## BottomBar

**File:** [`feature/main/src/main/java/com/ivy/main/MainBottomBar.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/main/src/main/java/com/ivy/main/MainBottomBar.kt#L39) (line 39)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![BottomBar, light theme](images/BottomBar.png) | ![BottomBar, dark theme](images/BottomBar-dark.png) |

**Responsibilities:** Main navigation bar (Home/Accounts) with the add button and its menu (income, expense, transfer, planned payment, account).

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [MainScreen](/components/module-feature-main/#mainscreen)

**Material 3:** 🟡 Partly — uses `FloatingActionButton`, `Icon`, `ListItem`, `ModalBottomSheet`, `NavigationBar`, `NavigationBarItem`

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## MainScreen

**File:** [`feature/main/src/main/java/com/ivy/main/MainScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/main/src/main/java/com/ivy/main/MainScreen.kt#L33) (line 33)

**`@Preview`:** none

_No image: Needs a ViewModel from Hilt and has no stateless preview to render._

**Responsibilities:** Main screen: hosts the Home and Accounts tabs and the bottom bar.

**Depends on:** [AccountModal](/components/module-shared-ui-common/#accountmodal), [AccountsTab](/components/module-feature-accounts/#accountstab), [BottomBar](/components/module-feature-main/#bottombar), [HomeTab](/components/module-feature-home/#hometab), [OnScreenStart](/components/module-shared-ui-navigation/#onscreenstart)

**Used by:** [IvyNavGraph](/components/module-app/#ivynavgraph)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.
