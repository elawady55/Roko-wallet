---
title: "feature/search"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [SearchScreen](#searchscreen) | ✅ Yes | — | ✓ |
| [SearchUiTest](#searchuitest) | ➖ Not applicable | — | ✓ |

## SearchScreen

**File:** [`feature/search/src/main/java/com/ivy/search/SearchScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/search/src/main/java/com/ivy/search/SearchScreen.kt#L40) (line 40)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![SearchScreen, light theme](../../../../../feature/search/src/test/snapshots/images/com.ivy.search_SearchPaparazziTest_snapshot_Search_Screen%5BLight%5D.png) | ![SearchScreen, dark theme](../../../../../feature/search/src/test/snapshots/images/com.ivy.search_SearchPaparazziTest_snapshot_Search_Screen%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Transaction search screen.

**Depends on:** [IvySearchField](/components/module-shared-ui-core/#ivysearchfield)

**Used by:** [IvyNavGraph](/components/module-app/#ivynavgraph)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## SearchUiTest

**File:** [`feature/search/src/main/java/com/ivy/search/SearchScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/search/src/main/java/com/ivy/search/SearchScreen.kt#L153) (line 153)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![SearchUiTest, light theme](../../../../../feature/search/src/test/snapshots/images/com.ivy.search_SearchPaparazziTest_snapshot_Search_Screen%5BLight%5D.png) | ![SearchUiTest, dark theme](../../../../../feature/search/src/test/snapshots/images/com.ivy.search_SearchPaparazziTest_snapshot_Search_Screen%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Screenshot-test hook for the Search screen.

**Depends on:** no other app components (only Compose and Material 3)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.
