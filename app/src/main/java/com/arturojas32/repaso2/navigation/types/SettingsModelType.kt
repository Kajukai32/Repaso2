package com.arturojas32.repaso2.navigation.types

import android.net.Uri
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.navigation.NavType
import androidx.savedstate.SavedState
import com.arturojas32.repaso2.data.SettingsModel
import kotlinx.serialization.json.Json

val settingsModelType = object : NavType<SettingsModel>(isNullableAllowed = true) {

    override fun put(
        bundle: SavedState,
        key: String,
        value: SettingsModel
    ) {

        bundle.putParcelable(key, value)
    }

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun get(
        bundle: SavedState,
        key: String
    ): SettingsModel? {
        return bundle.getParcelable(key, SettingsModel::class.java)
        //la version de abajo esta deprecada pero en version de sdk < tiramisu, es la unica que se puede usar
//       return bundle.getParcelable(key)
    }

    override fun parseValue(value: String): SettingsModel {
        return Json.decodeFromString<SettingsModel>(value)

    }

    override fun serializeAsValue(value: SettingsModel): String {
        return Uri.encode(Json.encodeToString(value))
    }

}