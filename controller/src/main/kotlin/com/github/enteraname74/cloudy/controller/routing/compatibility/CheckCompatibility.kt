package com.github.enteraname74.cloudy.controller.routing.compatibility

import com.github.enteraname74.cloudy.config.util.CLOUDY_VERSION
import com.github.enteraname74.cloudy.config.util.VersionChecker
import io.ktor.http.HttpStatusCode
import io.ktor.server.resources.get
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import kotlinx.serialization.Serializable

fun Route.checkCompatibility() {
    get<CompatibilityResource> {
        val resultCode = if (!VersionChecker.isClientCompatible(call)) {
            HttpStatusCode.UpgradeRequired
        } else {
            HttpStatusCode.OK
        }

        call.respond(resultCode, CloudyVersion(CLOUDY_VERSION.toString()))
    }
}

@Serializable
data class CloudyVersion(
    val version: String,
)