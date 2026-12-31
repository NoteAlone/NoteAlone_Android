package com.notealone.presentation.user.mypage

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.notealone.core.ui.theme.NoteAloneTheme

@Composable
internal fun MyPageRoute(viewModel: MyPageViewModel = hiltViewModel()) {
    MyPageScreen(onLogoutClick = viewModel::logout)
}

@Composable
private fun MyPageScreen(
    onLogoutClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "My 화면", style = MaterialTheme.typography.headlineSmall)
        TextButton(onClick = onLogoutClick) {
            Text("로그아웃")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MyPageScreenPreview() {
    NoteAloneTheme {
        MyPageScreen(onLogoutClick = {})
    }
}
