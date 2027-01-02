package com.notealone.presentation.auth.roleselect

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.notealone.core.ui.theme.NoteAloneTheme

@Composable
internal fun RoleSelectScreen(
    onUserClick: () -> Unit,
    onCounselorClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "노트얼론", style = MaterialTheme.typography.headlineMedium)
        Button(onClick = onUserClick, modifier = Modifier.fillMaxWidth()) {
            Text("일반 사용자로 시작하기")
        }
        OutlinedButton(onClick = onCounselorClick, modifier = Modifier.fillMaxWidth()) {
            Text("상담사로 시작하기")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun RoleSelectScreenPreview() {
    NoteAloneTheme {
        RoleSelectScreen(onUserClick = {}, onCounselorClick = {})
    }
}
