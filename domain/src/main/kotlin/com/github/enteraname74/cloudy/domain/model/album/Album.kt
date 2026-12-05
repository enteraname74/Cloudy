package com.github.enteraname74.cloudy.domain.model.album

import com.github.enteraname74.cloudy.domain.model.UpdatableElement
import com.github.enteraname74.cloudy.domain.model.artist.Artist
import com.github.enteraname74.cloudy.domain.util.DateUtils
import kotlinx.serialization.Serializable
import kotlin.math.max
import kotlin.math.min
import kotlin.uuid.Uuid

@Serializable
data class Album(
    val id: Uuid = Uuid.random(),
    val userId: Uuid,
    val name: String,
    val coverPath: String?,
    val artist: Artist,
    val nbPlayed: Int = 0,
    val isInQuickAccess: Boolean = false,
    val addedDateMillis: Long,
    val userUpdatedAtMillis: Long,
    override val lastUpdateAtMillis: Long = DateUtils.now(),
) : UpdatableElement {

    fun merge(
        albumUpload: AlbumUpload,
        artist: Artist,
    ): Album =
        copy(
            name = albumUpload.name,
            isInQuickAccess = albumUpload.isInQuickAccess,
            nbPlayed = max(albumUpload.nbPlayed, nbPlayed),
            artist = artist,
            addedDateMillis = min(addedDateMillis, albumUpload.addedDateMillis),
            userUpdatedAtMillis = max(userUpdatedAtMillis, albumUpload.userUpdatedAtMillis),
        )

    fun merge(
        albumUpdate: AlbumUpdate,
        artist: Artist,
    ): Album =
        copy(
            name = albumUpdate.name,
            isInQuickAccess = albumUpdate.isInQuickAccess,
            nbPlayed = max(albumUpdate.nbPlayed, nbPlayed),
            artist = artist,
            addedDateMillis = min(addedDateMillis, albumUpdate.addedDateMillis),
            userUpdatedAtMillis = max(userUpdatedAtMillis, albumUpdate.userUpdatedAtMillis),
        )

    companion object {
        const val COVER_PATH: String = "album/cover/"
    }
}