package com.filippodude.widgets_crate.widgets

import kotlinx.serialization.Serializable

const val WIDGET_ID_KEY = "widget_id"

@Serializable
data class BaseWidgetState(
    val initialized: Boolean,
    val loading: Boolean,
    val deactivated: Boolean,
    val innerState: InnerState
)

@Serializable
sealed interface InnerState

// Minecraft Time State
@Serializable
data class MinecraftTimeWidgetState(
    val backgroundId: Int
): InnerState

@Serializable
data class MinecraftServerFetcherWidgetState(
    val updateTime: Int,
    val backgroundId: Int,
    val serverIp: String,
    val serverPort: String,
    val serverDescription: String,
    val serverVersion: String,
    val playersNumber: Int,
    val playerMaxNumber: Int,
    val lastUpdateTime: String,
    val old: Boolean,
    val serverIcon: String
): InnerState

@Serializable
data class MinecraftSignWidgetState(
    val backgroundId: Int = 0,
    val row1: String = "",
    val row2: String = "",
    val row3: String = "",
    val row4: String = "",
    val rowsNumber: Int = 0,
    val textColor: String = "",
): InnerState

@Serializable
data class GeneralPollWidgetState(
    val backgroundId: Int = 0,
    val currentPollId: String = "",
    val votedOptionOnCurrent: Int = -1,
    val question: String = "",
    val votingPage: Boolean = false,
    val firstAnswerPercentage: Int = -1,
    val secondAnswerPercentage: Int = -1
): InnerState


@Serializable
data class CopypasteWidgetState(
    val backgroundId: Int = 0,
    val jwtToken: String = ""
): InnerState

