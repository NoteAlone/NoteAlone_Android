package com.notealone.presentation.user.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.notealone.core.ui.theme.NoteAloneTheme

@Composable
internal fun UserHomeRoute(viewModel: UserHomeViewModel = hiltViewModel()) {
    UserHomeScreen(onLogoutClick = viewModel::logout)
}

@Composable
private fun UserHomeScreen(
    onLogoutClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "일반 사용자 홈", style = MaterialTheme.typography.headlineMedium)
        TextButton(onClick = onLogoutClick) {
            Text("로그아웃")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun UserHomeScreenPreview() {
    NoteAloneTheme {
        UserHomeScreen(onLogoutClick = {})
    }
}
