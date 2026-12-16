package lunkova.pomodoro.Timer

import lunkova.pomodoro.data.StateSession

data class TimerProgress(
    val userTimer: Int = FocusSettings.defaultMinutes,
    val remainingMillis: Long = userTimer * 60_000L, //о
    val stateSession: StateSession = StateSession.SLEEPING
)