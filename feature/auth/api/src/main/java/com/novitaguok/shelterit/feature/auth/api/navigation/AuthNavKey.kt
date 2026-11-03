package com.novitaguok.shelterit.feature.auth.api.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface AuthNavKey : NavKey

@Serializable
data object RegisterKey : AuthNavKey

@Serializable
data object LoginKey : AuthNavKey

//@Serializable
//data object GuidelinesKey : NavKey
//
//@Serializable
//data object PrivacyPolicyKey : NavKey

interface AuthNavigator
