package com.novitaguok.shelterit.core.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

enum class LegalDocType {
    COMMUNITY_GUIDELINES,
    PRIVACY_POLICY,
}

@Serializable
data class LegalDocKey(
    val type: LegalDocType
) : NavKey
