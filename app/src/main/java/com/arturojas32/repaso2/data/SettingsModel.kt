package com.arturojas32.repaso2.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable

@Serializable
@Parcelize
data class SettingsModel(val id: String, val darkMode: Boolean) : Parcelable