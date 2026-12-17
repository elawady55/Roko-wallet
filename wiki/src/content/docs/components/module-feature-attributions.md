---
title: "feature/attributions"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [AttributionsScreenImpl](#attributionsscreenimpl) | 🟡 Partly | — | ✓ |
| [AttributionScreenUiTest](#attributionscreenuitest) | ➖ Not applicable | — | ✓ |

## AttributionsScreenImpl

**File:** [`feature/attributions/src/main/java/com/ivy/attributions/AttributionsScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/attributions/src/main/java/com/ivy/attributions/AttributionsScreen.kt#L38) (line 38)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![AttributionsScreenImpl, light theme](../../../../../feature/attributions/src/test/snapshots/images/com.ivy.attributions_AttributionsScreenPaparazziTest_snapshot_Attribution_Screen%5BLight%5D.png) | ![AttributionsScreenImpl, dark theme](../../../../../feature/attributions/src/test/snapshots/images/com.ivy.attributions_AttributionsScreenPaparazziTest_snapshot_Attribution_Screen%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Attributions screen: lists the third-party resources and their authors.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [IvyNavGraph](/components/module-app/#ivynavgraph)

**Material 3:** 🟡 Partly — uses `Card`, `Icon`, `IconButton`, `Scaffold`, `TopAppBar`

**Migration plan:**

- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## AttributionScreenUiTest

**File:** [`feature/attributions/src/main/java/com/ivy/attributions/AttributionsScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/attributions/src/main/java/com/ivy/attributions/AttributionsScreen.kt#L194) (line 194)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![AttributionScreenUiTest, light theme](../../../../../feature/attributions/src/test/snapshots/images/com.ivy.attributions_AttributionsScreenPaparazziTest_snapshot_Attribution_Screen%5BLight%5D.png) | ![AttributionScreenUiTest, dark theme](../../../../../feature/attributions/src/test/snapshots/images/com.ivy.attributions_AttributionsScreenPaparazziTest_snapshot_Attribution_Screen%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Screenshot-test hook for the Attributions screen.

**Depends on:** no other app components (only Compose and Material 3)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.
