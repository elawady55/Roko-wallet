package com.ivy.poll.impl.ui

import androidx.annotation.VisibleForTesting
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ivy.navigation.IvyWalletPreview
import com.ivy.navigation.screenScopedViewModel
import kotlinx.collections.immutable.persistentListOf
import com.ivy.poll.impl.ui.composables.PollContent
import com.ivy.poll.impl.ui.composables.VotedContent
import com.ivy.ui.component.BackButton

@Composable
fun PollScreen() {
  val viewModel: PollViewModel = screenScopedViewModel()

  PollUi(
    uiState = viewModel.uiState(),
    onEvent = viewModel::onEvent,
  )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@VisibleForTesting
internal fun PollUi(
  uiState: PollUiState,
  onEvent: (PollUiEvent) -> Unit
) {
  Scaffold(
    modifier = Modifier.systemBarsPadding(),
    topBar = {
      TopAppBar(
        navigationIcon = {
          BackButton(
            onClick = {
              onEvent(PollUiEvent.BackClick)
            }
          )
        },
        title = { Text("Help us decide") }
      )
    },
    content = { padding ->
      Content(
        modifier = Modifier.padding(padding),
        uiState = uiState,
        onEvent = onEvent,
      )
    }
  )
}

@Composable
private fun Content(
  uiState: PollUiState,
  onEvent: (PollUiEvent) -> Unit,
  modifier: Modifier = Modifier
) {
  when (uiState) {
    is PollUiState.Content -> PollContent(
      modifier = modifier,
      uiState = uiState,
      onEvent = onEvent,
    )

    PollUiState.Voted -> VotedContent(
      modifier = modifier,
      onBackClick = {
        onEvent(PollUiEvent.BackClick)
      }
    )
  }
}

@Preview
@Composable
private fun PollUiPreview() {
  IvyWalletPreview {
    PollUi(
      uiState = PollUiState.Content(
        poll = PollUi(
          title = "What should we build next?",
          description = "Pick the feature you want most.",
          options = persistentListOf("Budgets per account", "Cloud backup", "Widgets"),
        ),
        selectedIndex = 1,
        voteEnabled = true,
        voteLoading = false,
      ),
      onEvent = {},
    )
  }
}
