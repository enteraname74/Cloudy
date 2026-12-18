package com.github.enteraname74.cloudy.domain.model.music

import com.github.enteraname74.cloudy.domain.model.album.Album
import com.github.enteraname74.cloudy.domain.model.album.AlbumUpload
import com.github.enteraname74.cloudy.domain.model.artist.Artist
import com.github.enteraname74.cloudy.domain.model.artist.ArtistUpload
import com.github.enteraname74.cloudy.domain.util.DateUtils
import kotlinx.serialization.Serializable
import kotlin.uuid.Uuid

@Serializable
data class MusicUploadSpec(
    val name: String,
    val albumUpload: AlbumUpload,
    val artists: List<ArtistUpload>,
    val albumPosition: Int?,
    val duration: Long,
    val nbPlayed: Int,
    val isInQuickAccess: Boolean,
    val addedDateMillis: Long = DateUtils.now(),
    val userUpdatedAtMillis: Long = addedDateMillis,
) {
    fun toNewMusic(
        userId: Uuid,
        artists: List<Artist>,
        album: Album,
        fingerprint: String,
    ): Music =
        Music(
            fingerprint = fingerprint,
            userId = userId,
            name = name,
            album = album,
            artists = artists,
            albumPosition = albumPosition,
            duration = duration,
            addedDateMillis = addedDateMillis,
            nbPlayed = nbPlayed,
            isInQuickAccess = isInQuickAccess,
            scope = Music.Scope.User,
            userUpdatedAtMillis = userUpdatedAtMillis,
        )
}