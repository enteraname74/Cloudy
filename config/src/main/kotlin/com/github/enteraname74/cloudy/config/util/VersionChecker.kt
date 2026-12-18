package com.github.enteraname74.cloudy.config.util

import com.github.enteraname74.cloudy.config.ext.getRoutingMessages
import com.github.enteraname74.cloudy.config.plugin.SOUL_SEARCHING_VERSION_HEADER
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.ApplicationCall
import io.ktor.server.application.RouteScopedPlugin
import io.ktor.server.application.createRouteScopedPlugin
import io.ktor.server.response.respond

private val MIN_SUPPORTED_APP_VERSION = KotlinVersion(0, 18, 0)
val CLOUDY_VERSION: KotlinVersion = KotlinVersion(0, 4, 0)

val ClientVersionCheck: RouteScopedPlugin<Unit> = createRouteScopedPlugin("ClientVersionCheck") {
    onCall { call ->
        if (!VersionChecker.isClientCompatible(call)) {
            call.respond(HttpStatusCode.UpgradeRequired, call.getRoutingMessages().UDPATE_APP_FOR_COMPATIBILITY)
        }
    }
}

object VersionChecker {
    fun isClientCompatible(call: ApplicationCall): Boolean {
        // No version sent is considered compatible (client responsibility)
        val raw = call.request.headers[SOUL_SEARCHING_VERSION_HEADER] ?: return true
        // An incompatible version should be considered incompatible
        val version = parseVersion(raw) ?: return false

        return version >= MIN_SUPPORTED_APP_VERSION
    }
}

// "0.18.0", "0.18.0-beta" -> 0.18.0
private fun parseVersion(raw: String): KotlinVersion? {
    val parts = raw.substringBefore('-').split('.').map { it.toIntOrNull() ?: return null }
    return KotlinVersion(
        major = parts.getOrElse(0) { 0 },
        minor = parts.getOrElse(1) { 0 },
        patch = parts.getOrElse(2) { 0 })
}