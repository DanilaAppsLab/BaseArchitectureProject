package com.tmpappname.basearchitecture.features.notes.domain.models

import kotlinx.serialization.Serializable
import kotlin.time.Clock

@Serializable
data class Note(
    val id: Long = 0,
    val title: String,
    val content: String,
    val timestamp: Long = Clock.System.now().toEpochMilliseconds()
)