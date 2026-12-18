package com.github.enteraname74.cloudy.domain.model.playlist

import com.github.enteraname74.cloudy.domain.model.cover.Cover
import com.github.enteraname74.cloudy.domain.model.music.MusicId
import com.github.enteraname74.cloudy.domain.util.DateUtils
import kotlinx.serialization.Serializable
import kotlin.uuid.Uuid

@Serializable
data class PlaylistUpload(
    val id: Uuid?,
    val name: String,
    val isFavorite: Boolean,
    val nbPlayed: Int,
    val isInQuickAccess: Boolean,
    val musicIds: List<MusicId>,
    val addedDateMillis: Long = DateUtils.now(),
    val userUpdatedAtMillis: Long = addedDateMillis,
    val coverMode: Cover.Mode? = null,
) {

    fun isValid(): Boolean =
        name.isNotBlank() && nbPlayed >= 0 && musicIds.all { it.raw.isNotBlank() }

    fun toNewPlaylist(
        userId: Uuid,
    ): Playlist =
        Playlist(
            userId = userId,
            name = name,
            cover = null,
            nbPlayed = nbPlayed,
            isInQuickAccess = isInQuickAccess,
            addedDateMillis = addedDateMillis,
            userUpdatedAtMillis = userUpdatedAtMillis,
        )
}
