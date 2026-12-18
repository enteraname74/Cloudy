package com.github.enteraname74.cloudy.domain.model.artist

import com.github.enteraname74.cloudy.domain.model.UpdatableElement
import com.github.enteraname74.cloudy.domain.util.DateUtils
import kotlinx.serialization.Serializable
import kotlin.math.max
import kotlin.math.min
import kotlin.uuid.Uuid

@Serializable
data class Artist(
    val id: Uuid = Uuid.random(),
    val userId: Uuid,
    val name: String,
    val coverPath: String? = null,
    val addedDateMillis: Long,
    val userUpdatedAtMillis: Long,
    val nbPlayed: Int = 0,
    val isInQuickAccess: Boolean = false,
    override val lastUpdateAtMillis: Long = DateUtils.now(),
) : UpdatableElement {
    companion object {
        const val COVER_PATH: String = "artist/cover/"
    }

    fun merge(
        artistUpload: ArtistUpload,
    ): Artist =
        copy(
            name = artistUpload.name,
            nbPlayed = max(artistUpload.nbPlayed, nbPlayed),
            isInQuickAccess = artistUpload.isInQuickAccess,
            addedDateMillis = min(addedDateMillis, artistUpload.addedDateMillis),
            userUpdatedAtMillis = max(userUpdatedAtMillis, artistUpload.userUpdatedAtMillis),
        )

    fun merge(
        artistUpdate: ArtistUpdate,
    ): Artist =
        copy(
            name = artistUpdate.name,
            nbPlayed = max(artistUpdate.nbPlayed, nbPlayed),
            isInQuickAccess = artistUpdate.isInQuickAccess,
            addedDateMillis = min(addedDateMillis, artistUpdate.addedDateMillis),
            userUpdatedAtMillis = max(userUpdatedAtMillis, artistUpdate.userUpdatedAtMillis),
        )
}