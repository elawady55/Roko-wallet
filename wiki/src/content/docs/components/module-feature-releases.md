---
title: "feature/releases"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [ReleasesScreenImpl](#releasesscreenimpl) | ✅ Yes | — | — |

## ReleasesScreenImpl

**File:** [`feature/releases/src/main/java/com/ivy/releases/ReleasesScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/releases/src/main/java/com/ivy/releases/ReleasesScreen.kt#L38) (line 38)

**`@Preview`:** none

_No image: Needs a ViewModel from Hilt and has no stateless preview to render._

**Responsibilities:** Releases screen: list of app releases from GitHub.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [IvyNavGraph](/components/module-app/#ivynavgraph)

**Material 3:** ✅ Yes — uses `FloatingActionButton`, `Icon`, `IconButton`, `Scaffold`, `TopAppBar`

Built from Material 3 components and theme tokens; no migration needed.
