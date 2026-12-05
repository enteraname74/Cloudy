package com.github.enteraname74.cloudy.domain.model.music

import com.github.enteraname74.cloudy.domain.model.UpdatableElement
import com.github.enteraname74.cloudy.domain.model.album.Album
import com.github.enteraname74.cloudy.domain.model.artist.Artist
import com.github.enteraname74.cloudy.domain.util.DateUtils
import kotlinx.serialization.Serializable
import java.util.UUID
import kotlin.math.max
import kotlin.math.min
import kotlin.uuid.Uuid

@Serializable
data class Music(
    val fingerprint: String,
    val userId: Uuid,
    val id: MusicId = MusicId(
        fingerprint = fingerprint,
        userId = userId,
    ),
    val name: String,
    val album: Album,
    val artists: List<Artist>,
    val path: String = "music/${id.raw}",
    val albumPosition: Int?,
    val coverPath: String = buildLocalCoverPath(),
    val duration: Long,
    val addedDateMillis: Long,
    override val lastUpdateAtMillis: Long = DateUtils.now(),
    val userUpdatedAtMillis: Long,
    val nbPlayed: Int = 0,
    val isInQuickAccess: Boolean = false,
    val scope: Scope,
) : UpdatableElement {

    enum class Scope {
        User,
        SharedPlayedList
    }

    fun merge(
        musicUploadSpec: MusicUploadSpec,
        artists: List<Artist>,
        album: Album,
    ): Music =
        copy(
            name = musicUploadSpec.name,
            album = album,
            artists = artists,
            albumPosition = musicUploadSpec.albumPosition,
            duration = musicUploadSpec.duration,
            nbPlayed = max(musicUploadSpec.nbPlayed, nbPlayed),
            isInQuickAccess = musicUploadSpec.isInQuickAccess,
            addedDateMillis = min(addedDateMillis, musicUploadSpec.addedDateMillis),
            userUpdatedAtMillis = max(userUpdatedAtMillis, musicUploadSpec.userUpdatedAtMillis),
        )

    fun merge(
        musicUpdateSpec: MusicUpdateSpec,
        artists: List<Artist>,
        album: Album,
    ): Music =
        copy(
            name = musicUpdateSpec.name,
            album = album,
            artists = artists,
            albumPosition = musicUpdateSpec.albumPosition,
            nbPlayed = max(musicUpdateSpec.nbPlayed, nbPlayed),
            isInQuickAccess = musicUpdateSpec.isInQuickAccess,
            addedDateMillis = min(addedDateMillis, musicUpdateSpec.addedDateMillis),
            userUpdatedAtMillis = max(userUpdatedAtMillis, musicUpdateSpec.userUpdatedAtMillis),
        )

    companion object {
        fun buildLocalCoverPath(): String =
            "$COVER_PATH${UUID.randomUUID()}"

        const val COVER_PATH: String = "music/cover/"
    }
}

