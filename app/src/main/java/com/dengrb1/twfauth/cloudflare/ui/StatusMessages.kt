package com.dengrb1.twfauth.cloudflare.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.dengrb1.twfauth.cloudflare.R

@Composable
internal fun localizedStatusError(message: String, status: Int?, serverMessage: Boolean, clientCode: String?): String {
    if (serverMessage && message.isNotBlank()) return message
    return stringResource(
        when (clientCode) {
            "api_version" -> R.string.error_api_version; "android_client" -> R.string.error_android_client
            "bearer_auth" -> R.string.error_bearer_auth; "api_routes" -> R.string.error_api_routes
            "network" -> R.string.error_network_unavailable
            else -> when (status) {
                400 -> R.string.error_invalid_request; 401 -> R.string.error_auth_required
                403 -> R.string.error_forbidden; 404 -> R.string.error_not_found
                409 -> R.string.error_conflict; 413 -> R.string.error_payload_too_large
                429 -> R.string.error_rate_limited; 503 -> R.string.error_service_unavailable
                else -> R.string.unknown_error
            }
        },
    )
}
