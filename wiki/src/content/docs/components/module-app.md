---
title: "app"
sidebar:
  order: 1
---

| Component | Material 3 | Image |
|---|---|---|
| [AppLockedScreen](#applockedscreen) 👁️ | 🟡 Partly | — |

## AppLockedScreen

**File:** [`app/src/main/java/com/ivy/wallet/ui/applocked/AppLockedScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/app/src/main/java/com/ivy/wallet/ui/applocked/AppLockedScreen.kt#L41) (line 41) 👁️

_No image: It has a preview, but the app module has no Paparazzi setup, so the wiki can't render it._

**Responsibilities:** Lock screen shown when app lock is on; asks for OS biometrics or lets the user continue without authentication.

**Depends on:** [PrimaryButton](/components/module-shared-ui-core/#primarybutton)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.
