package com.arturojas32.repaso2.navigation

import com.arturojas32.repaso2.data.SettingsModel
import kotlinx.serialization.Serializable

@Serializable
object MyAnimatedContentSize
@Serializable
object MyAnimateContent
@Serializable
object MyInfiniteTransition

@Serializable
object HomeScreen
@Serializable
object MyCrossFade

@Serializable
object LoginScreen
@Serializable
object MyAnimatedVisibility

@Serializable
object FullAnimationAsState

@Serializable
data class Detail(
    val id: String,
    val test: Boolean
)
@Serializable
data class Settings(
    val settingsModel: SettingsModel
)