package com.github.enteraname74.cloudy.domain.util

import kotlinx.serialization.json.Json

val CloudyJson: Json = Json {
    encodeDefaults = true
    // Lets newer clients send fields this server version doesn't know yet.
    ignoreUnknownKeys = true
}