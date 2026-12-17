---
title: "feature/contributors"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [ContributorsScreenImpl](#contributorsscreenimpl) | ✅ Yes | — | ✓ |
| [ContributorScreenUiTest](#contributorscreenuitest) | ➖ Not applicable | — | ✓ |

## ContributorsScreenImpl

**File:** [`feature/contributors/src/main/java/com/ivy/contributors/ContributorsScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/contributors/src/main/java/com/ivy/contributors/ContributorsScreen.kt#L52) (line 52)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ContributorsScreenImpl, light theme](../../../../../feature/contributors/src/test/snapshots/images/com.ivy.contributors_ContributorsScreenPaparazziTest_snapshot_Contributor_Screen%5BLight%5D.png) | ![ContributorsScreenImpl, dark theme](../../../../../feature/contributors/src/test/snapshots/images/com.ivy.contributors_ContributorsScreenPaparazziTest_snapshot_Contributor_Screen%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Contributors screen: loads and lists the project's GitHub contributors.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [IvyNavGraph](/components/module-app/#ivynavgraph)

**Material 3:** ✅ Yes — uses `FloatingActionButton`, `Icon`, `IconButton`, `Scaffold`, `TopAppBar`

Built from Material 3 components and theme tokens; no migration needed.

## ContributorScreenUiTest

**File:** [`feature/contributors/src/main/java/com/ivy/contributors/ContributorsScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/contributors/src/main/java/com/ivy/contributors/ContributorsScreen.kt#L419) (line 419)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ContributorScreenUiTest, light theme](../../../../../feature/contributors/src/test/snapshots/images/com.ivy.contributors_ContributorsScreenPaparazziTest_snapshot_Contributor_Screen%5BLight%5D.png) | ![ContributorScreenUiTest, dark theme](../../../../../feature/contributors/src/test/snapshots/images/com.ivy.contributors_ContributorsScreenPaparazziTest_snapshot_Contributor_Screen%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Screenshot-test hook for the Contributors screen.

**Depends on:** no other app components (only Compose and Material 3)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.
