package lunkova.pomodoro

import lunkova.pomodoro.data.StateSession

data class SavedSession(
    val userChooseTimer: Int,
    val remainingOnSaveMillis: Long,
    val finishSession: Long,
    val stateSession: StateSession
)
