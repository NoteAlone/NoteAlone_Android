package com.notealone.core.ui.extension

import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.input.pointer.pointerInput

/**
 * 눌러도 물결(리플) 효과가 보이지 않는 clickable
 *
 * @param enabled false면 눌러도 반응하지 않는다.
 * @param onClick 눌렀을 때 실행할 동작
 */
fun Modifier.noRippleClickable(
    enabled: Boolean = true,
    onClick: () -> Unit
): Modifier = clickable(
    interactionSource = null,
    indication = null,
    enabled = enabled,
    onClick = onClick
)

/**
 * 빈 곳을 누르면 입력창의 포커스를 없애고 키보드를 내린다.
 *
 * 화면 전체를 감싸는 레이아웃에 붙인다.
 *
 * @param focusManager 현재 화면의 [FocusManager]. `LocalFocusManager.current`로 가져온다.
 */
fun Modifier.clearFocus(focusManager: FocusManager): Modifier = pointerInput(focusManager) {
    detectTapGestures(onTap = { focusManager.clearFocus() })
}
