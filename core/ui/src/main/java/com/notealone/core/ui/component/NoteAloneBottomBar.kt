package com.notealone.core.ui.component

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.notealone.core.ui.theme.NoteAloneTheme

/** 일반 사용자와 상담사가 같이 쓰는 하단 탭. 아이콘은 디자인이 나오면 추가한다. */
@Composable
fun NoteAloneBottomBar(
    labels: List<String>,
    selectedIndex: Int,
    onTabClick: (index: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationBar(modifier = modifier) {
        labels.forEachIndexed { index, label ->
            NavigationBarItem(
                selected = index == selectedIndex,
                onClick = { onTabClick(index) },
                icon = { Text(label) }
            )
        }
    }
}

@Preview
@Composable
private fun NoteAloneBottomBarPreview() {
    NoteAloneTheme {
        NoteAloneBottomBar(labels = listOf("일기", "리포트"), selectedIndex = 0, onTabClick = {})
    }
}
