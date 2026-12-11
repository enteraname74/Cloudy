package com.github.enteraname74.cloudy.domain.model.music

import com.github.enteraname74.cloudy.domain.model.album.AlbumUpdate
import com.github.enteraname74.cloudy.domain.model.artist.ArtistUpdate
import com.github.enteraname74.cloudy.domain.util.DateUtils
import kotlinx.serialization.Serializable

@Serializable
data class MusicUpdateSpec(
    val id: MusicId,
    val name: String,
    val album: AlbumUpdate,
    val artists: List<ArtistUpdate>,
    val albumPosition: Int?,
    val nbPlayed: Int,
    val isInQuickAccess: Boolean,
    val addedDateMillis: Long = DateUtils.now(),
    val userUpdatedAtMillis: Long = addedDateMillis,
) {
    fun isValid(): Boolean =
        name.isNotBlank()
            && nbPlayed >= 0
            && (albumPosition?.let { it >= 0 } ?: true)
            && album.isValid()
            && artists.all { it.isValid() }
}
