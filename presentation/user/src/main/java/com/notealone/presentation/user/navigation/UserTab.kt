package com.notealone.presentation.user.navigation

import com.notealone.presentation.user.counseling.Counseling
import com.notealone.presentation.user.diary.Diary
import com.notealone.presentation.user.mypage.MyPage
import com.notealone.presentation.user.report.Report

/** 일반 사용자 하단 탭. 적힌 순서대로 보이고, 맨 위가 첫 화면이다. */
internal enum class UserTab(val label: String, val route: Any) {
    DIARY("일기", Diary),
    REPORT("리포트", Report),
    COUNSELING("상담", Counseling),
    MY_PAGE("My", MyPage)
}
