---
title: "feature/onboarding"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [OnboardingScreen](#onboardingscreen) | ✅ Yes | — | — |
| [OnboardingProgressSlider](#onboardingprogressslider) | 🟡 Partly | — | ✓ |
| [OnboardingToolbar](#onboardingtoolbar) | 🟡 Partly | 👁️ Yes | ✓ |
| [Suggestions](#suggestions) | 🟡 Partly | 👁️ Yes | ✓ |
| [OnboardingAccounts](#onboardingaccounts) | 🟡 Partly | 👁️ Yes | ✓ |
| [OnboardingCategories](#onboardingcategories) | 🟡 Partly | 👁️ Yes | ✓ |
| [OnboardingSetCurrency](#onboardingsetcurrency) | 🟡 Partly | 👁️ Yes | ✓ |
| [OnboardingSplashLogin](#onboardingsplashlogin) | 🟡 Partly | 👁️ Yes | ✓ |
| [OnboardingType](#onboardingtype) | ✅ Yes | 👁️ Yes | ✓ |
| [OnboardingPrivacyTC](#onboardingprivacytc) | ❌ No | 👁️ Yes | — |
| [OnboardingSetName](#onboardingsetname) | ✅ Yes | 👁️ Yes | ✓ |

## OnboardingScreen

**File:** [`feature/onboarding/src/main/java/com/ivy/onboarding/OnboardingScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/onboarding/src/main/java/com/ivy/onboarding/OnboardingScreen.kt#L25) (line 25)

**`@Preview`:** none

_No image: Needs a ViewModel from Hilt and has no stateless preview to render._

**Responsibilities:** Onboarding flow entry: switches between the onboarding steps.

**Depends on:** [OnScreenStart](/components/module-shared-ui-navigation/#onscreenstart), [OnboardingAccounts](/components/module-feature-onboarding/#onboardingaccounts), [OnboardingCategories](/components/module-feature-onboarding/#onboardingcategories), [OnboardingSetCurrency](/components/module-feature-onboarding/#onboardingsetcurrency), [OnboardingSplashLogin](/components/module-feature-onboarding/#onboardingsplashlogin), [OnboardingType](/components/module-feature-onboarding/#onboardingtype)

**Used by:** [IvyNavGraph](/components/module-app/#ivynavgraph)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## OnboardingProgressSlider

**File:** [`feature/onboarding/src/main/java/com/ivy/onboarding/components/OnboardingProgressSlider.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/onboarding/src/main/java/com/ivy/onboarding/components/OnboardingProgressSlider.kt#L17) (line 17)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![OnboardingProgressSlider, light theme](images/OnboardingProgressSlider.png) | ![OnboardingProgressSlider, dark theme](images/OnboardingProgressSlider-dark.png) |

**Responsibilities:** Step indicator showing progress through onboarding.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [OnboardingAccounts](/components/module-feature-onboarding/#onboardingaccounts), [OnboardingCategories](/components/module-feature-onboarding/#onboardingcategories), [OnboardingType](/components/module-feature-onboarding/#onboardingtype)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## OnboardingToolbar

**File:** [`feature/onboarding/src/main/java/com/ivy/onboarding/components/OnboardingToolbar.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/onboarding/src/main/java/com/ivy/onboarding/components/OnboardingToolbar.kt#L22) (line 22)

**`@Preview`:** 👁️ `Preview` (OnboardingToolbar.kt)

| Light | Dark |
|---|---|
| ![OnboardingToolbar, light theme](images/OnboardingToolbar.png) | ![OnboardingToolbar, dark theme](images/OnboardingToolbar-dark.png) |

**Responsibilities:** Onboarding top bar with back and skip actions.

**Depends on:** [IvyTopBar](/components/module-shared-ui-core/#ivytopbar)

**Used by:** [ImportFrom](/components/module-feature-import-data/#importfrom), [ImportInstructions](/components/module-feature-import-data/#importinstructions), [OnboardingAccounts](/components/module-feature-onboarding/#onboardingaccounts), [OnboardingCategories](/components/module-feature-onboarding/#onboardingcategories)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## Suggestions

**File:** [`feature/onboarding/src/main/java/com/ivy/onboarding/components/Suggestions.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/onboarding/src/main/java/com/ivy/onboarding/components/Suggestions.kt#L39) (line 39)

**`@Preview`:** 👁️ `Preview` (Suggestions.kt)

| Light | Dark |
|---|---|
| ![Suggestions, light theme](images/Suggestions.png) | ![Suggestions, dark theme](images/Suggestions-dark.png) |

**Responsibilities:** Chips of suggested accounts/categories the user can add with one tap.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [OnboardingAccounts](/components/module-feature-onboarding/#onboardingaccounts), [OnboardingCategories](/components/module-feature-onboarding/#onboardingcategories)

**Material 3:** 🟡 Partly — uses `Icon`

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## OnboardingAccounts

**File:** [`feature/onboarding/src/main/java/com/ivy/onboarding/steps/OnboardingAccounts.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/onboarding/src/main/java/com/ivy/onboarding/steps/OnboardingAccounts.kt#L62) (line 62)

**`@Preview`:** 👁️ `Preview_Empty` (OnboardingAccounts.kt), `Preview_Accounts` (OnboardingAccounts.kt), `Preview_Premium` (OnboardingAccounts.kt)

| Light | Dark |
|---|---|
| ![OnboardingAccounts, light theme](images/OnboardingAccounts.png) | ![OnboardingAccounts, dark theme](images/OnboardingAccounts-dark.png) |

**Responsibilities:** Onboarding step: create the first accounts.

**Depends on:** [AccountModal](/components/module-shared-ui-common/#accountmodal), [AmountCurrency (core)](/components/module-shared-ui-core/#amountcurrency-core), [BottomFade](/components/module-shared-ui-core/#bottomfade), [ItemIconMDefaultIcon](/components/module-shared-ui-core/#itemiconmdefaulticon), [OnboardingProgressSlider](/components/module-feature-onboarding/#onboardingprogressslider), [OnboardingToolbar](/components/module-feature-onboarding/#onboardingtoolbar), [PrimaryButton](/components/module-shared-ui-core/#primarybutton), [Suggestions](/components/module-feature-onboarding/#suggestions)

**Used by:** [OnboardingScreen](/components/module-feature-onboarding/#onboardingscreen)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## OnboardingCategories

**File:** [`feature/onboarding/src/main/java/com/ivy/onboarding/steps/OnboardingCategories.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/onboarding/src/main/java/com/ivy/onboarding/steps/OnboardingCategories.kt#L66) (line 66)

**`@Preview`:** 👁️ `Preview_Empty` (OnboardingCategories.kt), `Preview_Categories` (OnboardingCategories.kt), `Preview_Premium` (OnboardingCategories.kt)

| Light | Dark |
|---|---|
| ![OnboardingCategories, light theme](images/OnboardingCategories.png) | ![OnboardingCategories, dark theme](images/OnboardingCategories-dark.png) |

**Responsibilities:** Onboarding step: create the first categories.

**Depends on:** [BottomFade](/components/module-shared-ui-core/#bottomfade), [CategoryModal](/components/module-shared-ui-common/#categorymodal), [ItemIconSDefaultIcon](/components/module-shared-ui-core/#itemiconsdefaulticon), [OnboardingProgressSlider](/components/module-feature-onboarding/#onboardingprogressslider), [OnboardingToolbar](/components/module-feature-onboarding/#onboardingtoolbar), [PrimaryButton](/components/module-shared-ui-core/#primarybutton), [Suggestions](/components/module-feature-onboarding/#suggestions)

**Used by:** [OnboardingScreen](/components/module-feature-onboarding/#onboardingscreen)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## OnboardingSetCurrency

**File:** [`feature/onboarding/src/main/java/com/ivy/onboarding/steps/OnboardingSetCurrency.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/onboarding/src/main/java/com/ivy/onboarding/steps/OnboardingSetCurrency.kt#L40) (line 40)

**`@Preview`:** 👁️ `Preview` (OnboardingSetCurrency.kt)

| Light | Dark |
|---|---|
| ![OnboardingSetCurrency, light theme](images/OnboardingSetCurrency.png) | ![OnboardingSetCurrency, dark theme](images/OnboardingSetCurrency-dark.png) |

**Responsibilities:** Onboarding step: choose the base currency.

**Depends on:** [BottomFade](/components/module-shared-ui-core/#bottomfade), [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton), [CurrencyPicker](/components/module-shared-ui-common/#currencypicker), [PrimaryButton](/components/module-shared-ui-core/#primarybutton), [StatusBarDarkText](/components/module-shared-ui-core/#statusbardarktext)

**Used by:** [OnboardingScreen](/components/module-feature-onboarding/#onboardingscreen)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## OnboardingSplashLogin

**File:** [`feature/onboarding/src/main/java/com/ivy/onboarding/steps/OnboardingSplashLogin.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/onboarding/src/main/java/com/ivy/onboarding/steps/OnboardingSplashLogin.kt#L65) (line 65)

**`@Preview`:** 👁️ `Preview` (OnboardingSplashLogin.kt)

| Light | Dark |
|---|---|
| ![OnboardingSplashLogin, light theme](images/OnboardingSplashLogin.png) | ![OnboardingSplashLogin, dark theme](images/OnboardingSplashLogin-dark.png) |

**Responsibilities:** Onboarding splash: logo, intro and the start button.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [OnboardingScreen](/components/module-feature-onboarding/#onboardingscreen)

**Material 3:** 🟡 Partly — uses `Icon`

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
- **Gradient fills.** Replace gradients with solid `colorScheme` roles (e.g. `primaryContainer`/`onPrimaryContainer`).

## OnboardingType

**File:** [`feature/onboarding/src/main/java/com/ivy/onboarding/steps/OnboardingType.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/onboarding/src/main/java/com/ivy/onboarding/steps/OnboardingType.kt#L34) (line 34)

**`@Preview`:** 👁️ `Preview` (OnboardingType.kt)

| Light | Dark |
|---|---|
| ![OnboardingType, light theme](images/OnboardingType.png) | ![OnboardingType, dark theme](images/OnboardingType-dark.png) |

**Responsibilities:** Onboarding step: start fresh or import data.

**Depends on:** [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton), [OnboardingProgressSlider](/components/module-feature-onboarding/#onboardingprogressslider), [PrimaryButton](/components/module-shared-ui-core/#primarybutton), [SecondaryButton](/components/module-shared-ui-core/#secondarybutton)

**Used by:** [OnboardingScreen](/components/module-feature-onboarding/#onboardingscreen)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## OnboardingPrivacyTC

**File:** [`feature/onboarding/src/main/java/com/ivy/onboarding/steps/archived/OnboardingPrivacyTC.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/onboarding/src/main/java/com/ivy/onboarding/steps/archived/OnboardingPrivacyTC.kt#L57) (line 57)

**`@Preview`:** 👁️ `Preview` (OnboardingPrivacyTC.kt)

_No image: Casts `LocalContext` to `RootScreen`, so it only renders inside the running app._

**Responsibilities:** Archived onboarding step: accept privacy policy and terms.

**Depends on:** no other app components (only Compose and Material 3)

**Material 3:** ❌ No — uses `Icon`

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
- **Gradient fills.** Replace gradients with solid `colorScheme` roles (e.g. `primaryContainer`/`onPrimaryContainer`).
- **Ad-hoc borders.** Use `OutlinedCard`/`OutlinedButton`, or `outlineVariant` through an M3 component.
- **Custom drawing.** Fine where M3 has no equivalent (charts); for meters consider `LinearProgressIndicator`. Read colors from `colorScheme`.
- **Casts `LocalContext` to `RootScreen`.** Pass the needed callbacks or state as parameters so previews and tests can render it.

## OnboardingSetName

**File:** [`feature/onboarding/src/main/java/com/ivy/onboarding/steps/archived/OnboardingSetName.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/onboarding/src/main/java/com/ivy/onboarding/steps/archived/OnboardingSetName.kt#L48) (line 48)

**`@Preview`:** 👁️ `Preview` (OnboardingSetName.kt)

| Light | Dark |
|---|---|
| ![OnboardingSetName, light theme](images/OnboardingSetName.png) | ![OnboardingSetName, dark theme](images/OnboardingSetName-dark.png) |

**Responsibilities:** Archived onboarding step: enter your name.

**Depends on:** [IvyTextField](/components/module-shared-ui-core/#ivytextfield), [OnScreenStart](/components/module-shared-ui-navigation/#onscreenstart), [PrimaryButton](/components/module-shared-ui-core/#primarybutton)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.
