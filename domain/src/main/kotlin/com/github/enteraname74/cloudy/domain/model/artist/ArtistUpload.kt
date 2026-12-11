package com.github.enteraname74.cloudy.domain.model.artist

import com.github.enteraname74.cloudy.domain.util.DateUtils
import kotlinx.serialization.Serializable
import kotlin.uuid.Uuid

@Serializable
data class ArtistUpload(
    val name: String,
    val nbPlayed: Int,
    val isInQuickAccess: Boolean,
    val addedDateMillis: Long = DateUtils.now(),
    val userUpdatedAtMillis: Long = addedDateMillis,
) {
    fun toNewArtist(
        userId: Uuid
    ): Artist =
        Artist(
            id = Uuid.random(),
            userId = userId,
            name = name,
            coverPath = null,
            nbPlayed = nbPlayed,
            isInQuickAccess = isInQuickAccess,
            addedDateMillis = addedDateMillis,
            userUpdatedAtMillis = userUpdatedAtMillis,
        )
}