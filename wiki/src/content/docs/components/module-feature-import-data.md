---
title: "feature/import-data"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [CSVScreen](#csvscreen) | 🟡 Partly | — | — |
| [Spacer8](#spacer8) | ➖ Not applicable | — | — |
| [LabelContainsField](#labelcontainsfield) | ✅ Yes | — | ✓ |
| [ImportCSVScreen](#importcsvscreen) | ✅ Yes | — | — |
| [ImportFrom](#importfrom) | 🟡 Partly | 👁️ Yes | ✓ |
| [ImportProcessing](#importprocessing) | 🟡 Partly | 👁️ Yes | ✓ |
| [ImportResultUI](#importresultui) | 🟡 Partly | 👁️ Yes | ✓ |
| [ImportSteps](#importsteps) | ➖ Not applicable | — | — |
| [DefaultImportSteps](#defaultimportsteps) | ✅ Yes | — | — |
| [FinancistoSteps](#financistosteps) | ✅ Yes | — | ✓ |
| [FortuneCitySteps](#fortunecitysteps) | ✅ Yes | — | — |
| [ImportInstructions](#importinstructions) | 🟡 Partly | 👁️ Yes | — |
| [VideoArticleRow](#videoarticlerow) | ✅ Yes | — | — |
| [VideoButton](#videobutton) | ✅ Yes | — | ✓ |
| [ArticleButton](#articlebutton) | ✅ Yes | — | ✓ |
| [InstructionButton](#instructionbutton) | 🟡 Partly | — | ✓ |
| [UploadFileStep](#uploadfilestep) | ✅ Yes | — | ✓ |
| [StepTitle](#steptitle) | 🟡 Partly | — | ✓ |
| [IvyWalletSteps](#ivywalletsteps) | ✅ Yes | — | — |
| [KTWMoneyManagerSteps](#ktwmoneymanagersteps) | ✅ Yes | — | — |
| [MonefySteps](#monefysteps) | ✅ Yes | — | ✓ |
| [MoneyManagerPraseSteps](#moneymanagerprasesteps) | ✅ Yes | — | — |
| [OneMoneySteps](#onemoneysteps) | ✅ Yes | — | — |
| [SpendeeSteps](#spendeesteps) | ✅ Yes | — | — |
| [WalletByBudgetBakersSteps](#walletbybudgetbakerssteps) | ✅ Yes | — | — |

## CSVScreen

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csv/CSVScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csv/CSVScreen.kt#L51) (line 51)

**`@Preview`:** none

_No image: Needs a ViewModel from Hilt and has no stateless preview to render._

**Responsibilities:** Manual CSV import screen: maps CSV columns to transaction fields.

**Depends on:** [ImportProcessing](/components/module-feature-import-data/#importprocessing), [ImportResultUI](/components/module-feature-import-data/#importresultui), [Spacer8](/components/module-feature-import-data/#spacer8)

**Used by:** [IvyNavGraph](/components/module-app/#ivynavgraph)

**Material 3:** 🟡 Partly — uses `Button`

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## Spacer8

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csv/CSVScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csv/CSVScreen.kt#L173) (line 173)

**`@Preview`:** none

_No image: No UI of its own._

**Responsibilities:** 8dp spacer helper for the CSV screens.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [CSVScreen](/components/module-feature-import-data/#csvscreen), [ImportResultUI](/components/module-feature-import-data/#importresultui), [LabelContainsField](/components/module-feature-import-data/#labelcontainsfield)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.

## LabelContainsField

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csv/CSVScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csv/CSVScreen.kt#L476) (line 476)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![LabelContainsField, light theme](images/LabelContainsField.png) | ![LabelContainsField, dark theme](images/LabelContainsField-dark.png) |

**Responsibilities:** Labelled text field used to map a CSV value to a transaction type.

**Depends on:** [Spacer8](/components/module-feature-import-data/#spacer8)

**Material 3:** ✅ Yes — uses `TextField`

Built from Material 3 components and theme tokens; no migration needed.

## ImportCSVScreen

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csvimport/ImportScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csvimport/ImportScreen.kt#L24) (line 24)

**`@Preview`:** none

_No image: Needs a ViewModel from Hilt and has no stateless preview to render._

**Responsibilities:** Import flow entry: switches between choosing the source app, instructions, processing and result.

**Depends on:** [ImportFrom](/components/module-feature-import-data/#importfrom), [ImportInstructions](/components/module-feature-import-data/#importinstructions), [ImportProcessing](/components/module-feature-import-data/#importprocessing), [ImportResultUI](/components/module-feature-import-data/#importresultui)

**Used by:** [IvyNavGraph](/components/module-app/#ivynavgraph)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## ImportFrom

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/ImportFrom.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/ImportFrom.kt#L42) (line 42)

**`@Preview`:** 👁️ `Preview` (ImportFrom.kt)

| Light | Dark |
|---|---|
| ![ImportFrom, light theme](images/ImportFrom.png) | ![ImportFrom, dark theme](images/ImportFrom-dark.png) |

**Responsibilities:** Import step 1: grid of apps the user can import from.

**Depends on:** [BottomFade](/components/module-shared-ui-core/#bottomfade), [OnboardingToolbar](/components/module-feature-onboarding/#onboardingtoolbar)

**Used by:** [ImportCSVScreen](/components/module-feature-import-data/#importcsvscreen)

**Material 3:** 🟡 Partly — uses `Button`, `Icon`

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.

## ImportProcessing

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/ImportProcessing.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/ImportProcessing.kt#L27) (line 27)

**`@Preview`:** 👁️ `Preview` (ImportProcessing.kt)

| Light | Dark |
|---|---|
| ![ImportProcessing, light theme](images/ImportProcessing.png) | ![ImportProcessing, dark theme](images/ImportProcessing-dark.png) |

**Responsibilities:** Import step: progress while the CSV is being imported.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [CSVScreen](/components/module-feature-import-data/#csvscreen), [ImportCSVScreen](/components/module-feature-import-data/#importcsvscreen)

**Material 3:** 🟡 Partly — uses `HorizontalDivider`

**Migration plan:**

- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## ImportResultUI

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/ImportResultUI.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/ImportResultUI.kt#L37) (line 37)

**`@Preview`:** 👁️ `Preview` (ImportResultUI.kt)

| Light | Dark |
|---|---|
| ![ImportResultUI, light theme](images/ImportResultUI.png) | ![ImportResultUI, dark theme](images/ImportResultUI-dark.png) |

**Responsibilities:** Import result: counts of imported and failed rows, with retry/finish actions.

**Depends on:** [CircleIconButton](/components/module-shared-ui-core/#circleiconbutton), [PrimaryButton](/components/module-shared-ui-core/#primarybutton), [Spacer8](/components/module-feature-import-data/#spacer8)

**Used by:** [CSVScreen](/components/module-feature-import-data/#csvscreen), [ImportCSVScreen](/components/module-feature-import-data/#importcsvscreen)

**Material 3:** 🟡 Partly — uses `Button`, `HorizontalDivider`

**Migration plan:**

- **Colors from `IvyTheme.extraColors` outside the M3 scheme.** Map income/expense/warning colors to M3 custom color roles with container/onContainer pairs, or use `error`/`tertiary` where they fit.

## ImportSteps

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/ImportSteps.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/ImportSteps.kt#L16) (line 16)

**`@Preview`:** none

_No image: No UI of its own._

**Responsibilities:** Chooses the per-app instructions to show for the selected import source.

**Depends on:** [DefaultImportSteps](/components/module-feature-import-data/#defaultimportsteps), [FinancistoSteps](/components/module-feature-import-data/#financistosteps), [FortuneCitySteps](/components/module-feature-import-data/#fortunecitysteps), [IvyWalletSteps](/components/module-feature-import-data/#ivywalletsteps), [KTWMoneyManagerSteps](/components/module-feature-import-data/#ktwmoneymanagersteps), [MonefySteps](/components/module-feature-import-data/#monefysteps), [MoneyManagerPraseSteps](/components/module-feature-import-data/#moneymanagerprasesteps), [OneMoneySteps](/components/module-feature-import-data/#onemoneysteps), [SpendeeSteps](/components/module-feature-import-data/#spendeesteps), [WalletByBudgetBakersSteps](/components/module-feature-import-data/#walletbybudgetbakerssteps)

**Used by:** [ImportInstructions](/components/module-feature-import-data/#importinstructions)

**Material 3:** ➖ Not applicable

Not a visual component: it wires up state, navigation or a screenshot test and draws nothing itself.

## DefaultImportSteps

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/DefaultImportSteps.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/DefaultImportSteps.kt#L11) (line 11)

**`@Preview`:** none

_No image: No preview, and it needs app state that a static sample can't provide._

**Responsibilities:** Generic import instructions: export a CSV from the other app, then upload it.

**Depends on:** [StepTitle](/components/module-feature-import-data/#steptitle), [UploadFileStep](/components/module-feature-import-data/#uploadfilestep), [VideoArticleRow](/components/module-feature-import-data/#videoarticlerow)

**Used by:** [FortuneCitySteps](/components/module-feature-import-data/#fortunecitysteps), [ImportSteps](/components/module-feature-import-data/#importsteps), [KTWMoneyManagerSteps](/components/module-feature-import-data/#ktwmoneymanagersteps), [OneMoneySteps](/components/module-feature-import-data/#onemoneysteps), [WalletByBudgetBakersSteps](/components/module-feature-import-data/#walletbybudgetbakerssteps)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## FinancistoSteps

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/FinancistoSteps.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/FinancistoSteps.kt#L11) (line 11)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![FinancistoSteps, light theme](images/FinancistoSteps.png) | ![FinancistoSteps, dark theme](images/FinancistoSteps-dark.png) |

**Responsibilities:** Import instructions for Financisto.

**Depends on:** [StepTitle](/components/module-feature-import-data/#steptitle), [UploadFileStep](/components/module-feature-import-data/#uploadfilestep)

**Used by:** [ImportSteps](/components/module-feature-import-data/#importsteps)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## FortuneCitySteps

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/FortuneCitySteps.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/FortuneCitySteps.kt#L5) (line 5)

**`@Preview`:** none

_No image: No preview, and it needs app state that a static sample can't provide._

**Responsibilities:** Import instructions for Fortune City.

**Depends on:** [DefaultImportSteps](/components/module-feature-import-data/#defaultimportsteps)

**Used by:** [ImportSteps](/components/module-feature-import-data/#importsteps)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## ImportInstructions

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/ImportInstructions.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/ImportInstructions.kt#L48) (line 48)

**`@Preview`:** 👁️ `Preview` (ImportInstructions.kt)

_No image: Casts `LocalContext` to `RootScreen`, so it only renders inside the running app._

**Responsibilities:** Import step 2: instructions for the chosen app and the upload button.

**Depends on:** [BottomFade](/components/module-shared-ui-core/#bottomfade), [ImportSteps](/components/module-feature-import-data/#importsteps), [OnboardingToolbar](/components/module-feature-onboarding/#onboardingtoolbar)

**Used by:** [ImportCSVScreen](/components/module-feature-import-data/#importcsvscreen)

**Material 3:** 🟡 Partly — uses `HorizontalDivider`, `Icon`

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.
- **Casts `LocalContext` to `RootScreen`.** Pass the needed callbacks or state as parameters so previews and tests can render it.

## VideoArticleRow

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/ImportInstructions.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/ImportInstructions.kt#L138) (line 138)

**`@Preview`:** none

_No image: Casts `LocalContext` to `RootScreen`, so it only renders inside the running app._

**Responsibilities:** Row with 'Watch video' and 'Read article' buttons for the import guide.

**Depends on:** [ArticleButton](/components/module-feature-import-data/#articlebutton), [VideoButton](/components/module-feature-import-data/#videobutton)

**Used by:** [DefaultImportSteps](/components/module-feature-import-data/#defaultimportsteps), [IvyWalletSteps](/components/module-feature-import-data/#ivywalletsteps), [MoneyManagerPraseSteps](/components/module-feature-import-data/#moneymanagerprasesteps), [SpendeeSteps](/components/module-feature-import-data/#spendeesteps)

**Material 3:** ✅ Yes

**Migration plan:**

- **Casts `LocalContext` to `RootScreen`.** Pass the needed callbacks or state as parameters so previews and tests can render it.

## VideoButton

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/ImportInstructions.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/ImportInstructions.kt#L174) (line 174)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![VideoButton, light theme](images/VideoButton.png) | ![VideoButton, dark theme](images/VideoButton-dark.png) |

**Responsibilities:** Button opening the import video guide.

**Depends on:** [InstructionButton](/components/module-feature-import-data/#instructionbutton)

**Used by:** [VideoArticleRow](/components/module-feature-import-data/#videoarticlerow)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## ArticleButton

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/ImportInstructions.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/ImportInstructions.kt#L189) (line 189)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![ArticleButton, light theme](images/ArticleButton.png) | ![ArticleButton, dark theme](images/ArticleButton-dark.png) |

**Responsibilities:** Button opening the import article guide.

**Depends on:** [InstructionButton](/components/module-feature-import-data/#instructionbutton)

**Used by:** [VideoArticleRow](/components/module-feature-import-data/#videoarticlerow)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## InstructionButton

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/ImportInstructions.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/ImportInstructions.kt#L204) (line 204)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![InstructionButton, light theme](images/InstructionButton.png) | ![InstructionButton, dark theme](images/InstructionButton-dark.png) |

**Responsibilities:** Icon + caption + text button used for import guide links.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [ArticleButton](/components/module-feature-import-data/#articlebutton), [MoneyManagerPraseSteps](/components/module-feature-import-data/#moneymanagerprasesteps), [VideoButton](/components/module-feature-import-data/#videobutton)

**Material 3:** 🟡 Partly — uses `Icon`, `Surface`

**Migration plan:**

- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## UploadFileStep

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/ImportInstructions.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/ImportInstructions.kt#L260) (line 260)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![UploadFileStep, light theme](images/UploadFileStep.png) | ![UploadFileStep, dark theme](images/UploadFileStep-dark.png) |

**Responsibilities:** Numbered step with the 'Upload CSV file' button.

**Depends on:** [PrimaryButton](/components/module-shared-ui-core/#primarybutton), [StepTitle](/components/module-feature-import-data/#steptitle)

**Used by:** [DefaultImportSteps](/components/module-feature-import-data/#defaultimportsteps), [FinancistoSteps](/components/module-feature-import-data/#financistosteps), [IvyWalletSteps](/components/module-feature-import-data/#ivywalletsteps), [MonefySteps](/components/module-feature-import-data/#monefysteps), [MoneyManagerPraseSteps](/components/module-feature-import-data/#moneymanagerprasesteps), [SpendeeSteps](/components/module-feature-import-data/#spendeesteps)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## StepTitle

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/ImportInstructions.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/ImportInstructions.kt#L292) (line 292)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![StepTitle, light theme](images/StepTitle.png) | ![StepTitle, dark theme](images/StepTitle-dark.png) |

**Responsibilities:** Numbered step title with an optional description.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [DefaultImportSteps](/components/module-feature-import-data/#defaultimportsteps), [FinancistoSteps](/components/module-feature-import-data/#financistosteps), [IvyWalletSteps](/components/module-feature-import-data/#ivywalletsteps), [MonefySteps](/components/module-feature-import-data/#monefysteps), [MoneyManagerPraseSteps](/components/module-feature-import-data/#moneymanagerprasesteps), [SpendeeSteps](/components/module-feature-import-data/#spendeesteps), [UploadFileStep](/components/module-feature-import-data/#uploadfilestep)

**Material 3:** 🟡 Partly

**Migration plan:**

- **Hardcoded shapes (`RoundedCornerShape`/`CircleShape`).** Use `MaterialTheme.shapes` (small/medium/large/extraLarge) or the M3 component's default shape.

## IvyWalletSteps

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/IvyWalletSteps.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/IvyWalletSteps.kt#L11) (line 11)

**`@Preview`:** none

_No image: No preview, and it needs app state that a static sample can't provide._

**Responsibilities:** Import instructions for restoring an Ivy Wallet backup.

**Depends on:** [StepTitle](/components/module-feature-import-data/#steptitle), [UploadFileStep](/components/module-feature-import-data/#uploadfilestep), [VideoArticleRow](/components/module-feature-import-data/#videoarticlerow)

**Used by:** [ImportSteps](/components/module-feature-import-data/#importsteps)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## KTWMoneyManagerSteps

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/KTWMoneyMangerSteps.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/KTWMoneyMangerSteps.kt#L5) (line 5)

**`@Preview`:** none

_No image: No preview, and it needs app state that a static sample can't provide._

**Responsibilities:** Import instructions for KTW Money Manager.

**Depends on:** [DefaultImportSteps](/components/module-feature-import-data/#defaultimportsteps)

**Used by:** [ImportSteps](/components/module-feature-import-data/#importsteps)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## MonefySteps

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/MonefySteps.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/MonefySteps.kt#L11) (line 11)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![MonefySteps, light theme](images/MonefySteps.png) | ![MonefySteps, dark theme](images/MonefySteps-dark.png) |

**Responsibilities:** Import instructions for Monefy.

**Depends on:** [StepTitle](/components/module-feature-import-data/#steptitle), [UploadFileStep](/components/module-feature-import-data/#uploadfilestep)

**Used by:** [ImportSteps](/components/module-feature-import-data/#importsteps)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## MoneyManagerPraseSteps

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/MoneyManagerPraseSteps.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/MoneyManagerPraseSteps.kt#L13) (line 13)

**`@Preview`:** none

_No image: Casts `LocalContext` to `RootScreen`, so it only renders inside the running app._

**Responsibilities:** Import instructions for Money Manager (Realbyte).

**Depends on:** [InstructionButton](/components/module-feature-import-data/#instructionbutton), [StepTitle](/components/module-feature-import-data/#steptitle), [UploadFileStep](/components/module-feature-import-data/#uploadfilestep), [VideoArticleRow](/components/module-feature-import-data/#videoarticlerow)

**Used by:** [ImportSteps](/components/module-feature-import-data/#importsteps)

**Material 3:** ✅ Yes

**Migration plan:**

- **Casts `LocalContext` to `RootScreen`.** Pass the needed callbacks or state as parameters so previews and tests can render it.

## OneMoneySteps

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/OneMoneySteps.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/OneMoneySteps.kt#L5) (line 5)

**`@Preview`:** none

_No image: No preview, and it needs app state that a static sample can't provide._

**Responsibilities:** Import instructions for 1Money.

**Depends on:** [DefaultImportSteps](/components/module-feature-import-data/#defaultimportsteps)

**Used by:** [ImportSteps](/components/module-feature-import-data/#importsteps)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## SpendeeSteps

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/SpendeeSteps.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/SpendeeSteps.kt#L11) (line 11)

**`@Preview`:** none

_No image: No preview, and it needs app state that a static sample can't provide._

**Responsibilities:** Import instructions for Spendee.

**Depends on:** [StepTitle](/components/module-feature-import-data/#steptitle), [UploadFileStep](/components/module-feature-import-data/#uploadfilestep), [VideoArticleRow](/components/module-feature-import-data/#videoarticlerow)

**Used by:** [ImportSteps](/components/module-feature-import-data/#importsteps)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## WalletByBudgetBakersSteps

**File:** [`feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/WalletByBudgetBakersSteps.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/import-data/src/main/java/com/ivy/importdata/csvimport/flow/instructions/WalletByBudgetBakersSteps.kt#L5) (line 5)

**`@Preview`:** none

_No image: No preview, and it needs app state that a static sample can't provide._

**Responsibilities:** Import instructions for Wallet by BudgetBakers.

**Depends on:** [DefaultImportSteps](/components/module-feature-import-data/#defaultimportsteps)

**Used by:** [ImportSteps](/components/module-feature-import-data/#importsteps)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.
