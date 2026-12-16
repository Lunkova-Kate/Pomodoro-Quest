package lunkova.pomodoro.Timer

import lunkova.pomodoro.data.StateSession

data class TimerProgress(
    val durationMinutes: Int = FocusSettings.defaultMinutes,
    val remainingMillis: Long = durationMinutes * 60_000L, //о
    val stateSession: StateSession = StateSession.SLEEPING
)