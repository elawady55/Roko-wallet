---
title: "shared/ui/navigation"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [NavigationRoot](#navigationroot) | ➖ Not applicable | — | — |
| [OnScreenStart](#onscreenstart) | ➖ Not applicable | — | — |

## NavigationRoot

**File:** [`shared/ui/navigation/src/main/java/com/ivy/navigation/NavigationRoot.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/navigation/src/main/java/com/ivy/navigation/NavigationRoot.kt#L15) (line 15)

**`@Preview`:** none

_No image: No UI of its own._

**Responsibilities:** Draws the current screen of the custom navigation back stack and handles system back.

**Depends on:** no other app components (only Compose and Material 3)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.

## OnScreenStart

**File:** [`shared/ui/navigation/src/main/java/com/ivy/navigation/OnScreenStart.kt`](https://github.com/elawady55/Roko-wallet/blob/main/shared/ui/navigation/src/main/java/com/ivy/navigation/OnScreenStart.kt#L9) (line 9)

**`@Preview`:** none

_No image: No UI of its own._

**Responsibilities:** Effect that runs a start action when a screen enters composition and a clean-up when it leaves.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [EditBottomSheet](/components/module-shared-ui-common/#editbottomsheet), [EditPlannedScreen](/components/module-feature-planned-payments/#editplannedscreen), [EditTransactionScreen](/components/module-feature-edit-transaction/#edittransactionscreen), [MainScreen](/components/module-feature-main/#mainscreen), [OnboardingScreen](/components/module-feature-onboarding/#onboardingscreen), [OnboardingSetName](/components/module-feature-onboarding/#onboardingsetname), [ShowTagModal](/components/module-shared-ui-common/#showtagmodal)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.
