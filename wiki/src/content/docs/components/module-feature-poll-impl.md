---
title: "feature/poll/impl"
sidebar:
  order: 1
---

| Component | Material 3 | `@Preview` | Image |
|---|---|---|---|
| [PollScreen](#pollscreen) | ✅ Yes | — | ✓ |
| [PollUi](#pollui) | ✅ Yes | — | ✓ |
| [PollContent](#pollcontent) | ✅ Yes | — | ✓ |
| [VoteCard](#votecard) | 🟡 Partly | — | ✓ |
| [VotedContent](#votedcontent) | ✅ Yes | — | ✓ |

## PollScreen

**File:** [`feature/poll/impl/src/main/java/com/ivy/poll/impl/ui/PollScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/poll/impl/src/main/java/com/ivy/poll/impl/ui/PollScreen.kt#L17) (line 17)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![PollScreen, light theme](../../../../../feature/poll/impl/src/test/snapshots/images/com.ivy.poll.impl.ui_PollScreenshotTest_poll_state%5BLight%5D.png) | ![PollScreen, dark theme](../../../../../feature/poll/impl/src/test/snapshots/images/com.ivy.poll.impl.ui_PollScreenshotTest_poll_state%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Poll screen entry: gets PollViewModel and renders PollUi.

**Depends on:** [PollUi](/components/module-feature-poll-impl/#pollui)

**Used by:** [IvyNavGraph](/components/module-app/#ivynavgraph)

**Material 3:** ✅ Yes

Built from Material 3 components and theme tokens; no migration needed.

## PollUi

**File:** [`feature/poll/impl/src/main/java/com/ivy/poll/impl/ui/PollScreen.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/poll/impl/src/main/java/com/ivy/poll/impl/ui/PollScreen.kt#L28) (line 28)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![PollUi, light theme](../../../../../feature/poll/impl/src/test/snapshots/images/com.ivy.poll.impl.ui_PollScreenshotTest_poll_state%5BLight%5D.png) | ![PollUi, dark theme](../../../../../feature/poll/impl/src/test/snapshots/images/com.ivy.poll.impl.ui_PollScreenshotTest_poll_state%5BDark%5D.png) |

_Paparazzi test baseline from the module's `src/test/snapshots`._

**Responsibilities:** Stateless poll screen: shows the poll or the 'voted' message.

**Depends on:** [BackButton](/components/module-shared-ui-core/#backbutton), [PollContent](/components/module-feature-poll-impl/#pollcontent), [VotedContent](/components/module-feature-poll-impl/#votedcontent)

**Used by:** [PollScreen](/components/module-feature-poll-impl/#pollscreen)

**Material 3:** ✅ Yes — uses `Scaffold`, `TopAppBar`

Built from Material 3 components and theme tokens; no migration needed.

## PollContent

**File:** [`feature/poll/impl/src/main/java/com/ivy/poll/impl/ui/composables/PollContent.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/poll/impl/src/main/java/com/ivy/poll/impl/ui/composables/PollContent.kt#L23) (line 23)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![PollContent, light theme](images/PollContent.png) | ![PollContent, dark theme](images/PollContent-dark.png) |

**Responsibilities:** Poll question, options and the vote button.

**Depends on:** [VoteCard](/components/module-feature-poll-impl/#votecard)

**Used by:** [PollUi](/components/module-feature-poll-impl/#pollui)

**Material 3:** ✅ Yes — uses `Button`, `CircularProgressIndicator`

Built from Material 3 components and theme tokens; no migration needed.

## VoteCard

**File:** [`feature/poll/impl/src/main/java/com/ivy/poll/impl/ui/composables/VoteCard.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/poll/impl/src/main/java/com/ivy/poll/impl/ui/composables/VoteCard.kt#L23) (line 23)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![VoteCard, light theme](images/VoteCard.png) | ![VoteCard, dark theme](images/VoteCard-dark.png) |

**Responsibilities:** Card with the poll options as radio buttons.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [PollContent](/components/module-feature-poll-impl/#pollcontent)

**Material 3:** 🟡 Partly — uses `Card`, `RadioButton`

**Migration plan:**

- **Hand-built clickable layouts (`Modifier.clickable`).** Use M3 components with built-in states, ripple and 48dp touch targets: `ListItem`, `Card(onClick)`, `Button`/`IconButton`, `FilterChip`.

## VotedContent

**File:** [`feature/poll/impl/src/main/java/com/ivy/poll/impl/ui/composables/VotedContent.kt`](https://github.com/elawady55/Roko-wallet/blob/main/feature/poll/impl/src/main/java/com/ivy/poll/impl/ui/composables/VotedContent.kt#L22) (line 22)

**`@Preview`:** none

| Light | Dark |
|---|---|
| ![VotedContent, light theme](images/VotedContent.png) | ![VotedContent, dark theme](images/VotedContent-dark.png) |

**Responsibilities:** Thank-you message shown after voting.

**Depends on:** no other app components (only Compose and Material 3)

**Used by:** [PollUi](/components/module-feature-poll-impl/#pollui)

**Material 3:** ✅ Yes — uses `Button`, `Icon`

Built from Material 3 components and theme tokens; no migration needed.
