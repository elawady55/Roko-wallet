---
title: "feature/disclaimer"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [DisclaimerScreenImpl](#disclaimerscreenimpl) | ✅ Yes | — | ✓ |
| [DisclaimerScreenUi](#disclaimerscreenui) | ✅ Yes | — | ✓ |
| [AcceptTermsText](#accepttermstext) | ✅ Yes | — | ✓ |
| [AgreeButton](#agreebutton) | ✅ Yes | — | ✓ |
| [AgreementCheckBox](#agreementcheckbox) | 🟡 Partly | — | ✓ |
| [DisclaimerTopAppBar](#disclaimertopappbar) | ✅ Yes | — | ✓ |

## DisclaimerScreenImpl

**File:** [`feature/disclaimer/src/main/java/com/ivy/disclaimer/DisclaimerScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/disclaimer/src/main/java/com/ivy/disclaimer/DisclaimerScreen.kt#L19) (line 19)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![DisclaimerScreenImpl, light theme](../../../../../feature/disclaimer/src/test/snapshots/images/com.ivy.disclaimer_DisclaimerScreenPaparazziTest_none_checked%5BLight%5D.png) | ![DisclaimerScreenImpl, dark theme](../../../../../feature/disclaimer/src/test/snapshots/images/com.ivy.disclaimer_DisclaimerScreenPaparazziTest_none_checked%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Disclaimer screen entry: gets the ViewModel and renders DisclaimerScreenUi.

**Depends on:** [DisclaimerScreenUi](/components/module-feature-disclaimer/#disclaimerscreenui)

**Used by:** [IvyNavGraph](/components/module-app/#ivynavgraph)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## DisclaimerScreenUi

**File:** [`feature/disclaimer/src/main/java/com/ivy/disclaimer/DisclaimerScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/disclaimer/src/main/java/com/ivy/disclaimer/DisclaimerScreen.kt#L26) (line 26)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![DisclaimerScreenUi, light theme](../../../../../feature/disclaimer/src/test/snapshots/images/com.ivy.disclaimer_DisclaimerScreenPaparazziTest_none_checked%5BLight%5D.png) | ![DisclaimerScreenUi, dark theme](../../../../../feature/disclaimer/src/test/snapshots/images/com.ivy.disclaimer_DisclaimerScreenPaparazziTest_none_checked%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Stateless disclaimer screen: checkboxes the user must tick and the Agree button.

**Depends on:** [AcceptTermsText](/components/module-feature-disclaimer/#accepttermstext), [AgreeButton](/components/module-feature-disclaimer/#agreebutton), [AgreementCheckBox](/components/module-feature-disclaimer/#agreementcheckbox), [DisclaimerTopAppBar](/components/module-feature-disclaimer/#disclaimertopappbar), [OpenSourceCard](/components/module-shared-ui-core/#opensourcecard)

**Used by:** [DisclaimerScreenImpl](/components/module-feature-disclaimer/#disclaimerscreenimpl)

**Material 3:** ✅ Yes — uses `Scaffold`

Built from Material 3 components and theme tokens; no migration needed.

## AcceptTermsText

**File:** [`feature/disclaimer/src/main/java/com/ivy/disclaimer/composables/AcceptTermsText.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/disclaimer/src/main/java/com/ivy/disclaimer/composables/AcceptTermsText.kt#L9) (line 9)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![AcceptTermsText, light theme](images/AcceptTermsText.png) | ![AcceptTermsText, dark theme](images/AcceptTermsText-dark.png) |

**Responsibilities:** Text linking to the terms and privacy policy on the disclaimer screen.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [DisclaimerScreenUi](/components/module-feature-disclaimer/#disclaimerscreenui)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## AgreeButton

**File:** [`feature/disclaimer/src/main/java/com/ivy/disclaimer/composables/AgreeButton.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/disclaimer/src/main/java/com/ivy/disclaimer/composables/AgreeButton.kt#L9) (line 9)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![AgreeButton, light theme](images/AgreeButton.png) | ![AgreeButton, dark theme](images/AgreeButton-dark.png) |

**Responsibilities:** Disclaimer 'Agree and continue' button, enabled once all boxes are ticked.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [DisclaimerScreenUi](/components/module-feature-disclaimer/#disclaimerscreenui)

**Material 3:** ✅ Yes — uses `Button`

Built from Material 3 components and theme tokens; no migration needed.

## AgreementCheckBox

**File:** [`feature/disclaimer/src/main/java/com/ivy/disclaimer/composables/AgreementCheckBox.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/disclaimer/src/main/java/com/ivy/disclaimer/composables/AgreementCheckBox.kt#L15) (line 15)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![AgreementCheckBox, light theme](images/AgreementCheckBox.png) | ![AgreementCheckBox, dark theme](images/AgreementCheckBox-dark.png) |

**Responsibilities:** One disclaimer statement with its checkbox.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [DisclaimerScreenUi](/components/module-feature-disclaimer/#disclaimerscreenui)

**Material 3:** 🟡 Partly — uses `Checkbox`

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.

## DisclaimerTopAppBar

**File:** [`feature/disclaimer/src/main/java/com/ivy/disclaimer/composables/DisclaimerTopAppBar.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/disclaimer/src/main/java/com/ivy/disclaimer/composables/DisclaimerTopAppBar.kt#L10) (line 10)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![DisclaimerTopAppBar, light theme](images/DisclaimerTopAppBar.png) | ![DisclaimerTopAppBar, dark theme](images/DisclaimerTopAppBar-dark.png) |

**Responsibilities:** Top app bar of the disclaimer screen.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [DisclaimerScreenUi](/components/module-feature-disclaimer/#disclaimerscreenui)

**Material 3:** ✅ Yes — uses `TopAppBar`

Built from Material 3 components and theme tokens; no migration needed.
