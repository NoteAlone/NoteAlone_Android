package com.notealone.presentation.user.report

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
internal data object Report

/** 리포트 화면들. 리포트에 화면을 추가할 때는 이 파일만 고치면 된다. */
internal fun NavGraphBuilder.reportNavGraph() {
    composable<Report> { ReportScreen() }
}
