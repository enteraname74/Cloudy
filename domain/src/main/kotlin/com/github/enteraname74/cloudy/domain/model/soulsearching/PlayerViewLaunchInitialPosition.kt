package com.github.enteraname74.cloudy.domain.model.soulsearching

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Serial names must match the enum entry names used by the Soul Searching client.
 */
@Serializable
enum class PlayerViewLaunchInitialPosition(val value: Int) {
    @SerialName("Expanded")
    EXPANDED(0),

    @SerialName("Minimised")
    MINIMISED(1);

    companion object {
        fun fromOrDefault(value: Int): PlayerViewLaunchInitialPosition =
            entries.firstOrNull { it.value == value } ?: EXPANDED
    }
}
