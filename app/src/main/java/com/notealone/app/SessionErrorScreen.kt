package com.notealone.app

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.notealone.core.ui.theme.NoteAloneTheme

/** 저장된 로그인 정보를 읽지 못했을 때 보이는 화면 */
@Composable
internal fun SessionErrorScreen(
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("로그인 정보를 불러오지 못했어요")
        Button(onClick = onRetryClick) {
            Text("다시 시도")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SessionErrorScreenPreview() {
    NoteAloneTheme {
        SessionErrorScreen(onRetryClick = {})
    }
}
