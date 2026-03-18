package com.arturojas32.repaso2.navigation.types

import android.net.Uri
import android.os.Build
import android.os.Parcelable
import androidx.annotation.RequiresApi
import androidx.navigation.NavType
import androidx.savedstate.SavedState
import kotlinx.serialization.json.Json

inline fun <reified T : Parcelable> genericCreateNavType(): NavType<T> {
    return object : NavType<T>(isNullableAllowed = true) {

        override fun put(
            bundle: SavedState,
            key: String,
            value: T
        ) {
            bundle.putParcelable(key, value)
        }
        @RequiresApi(Build.VERSION_CODES.TIRAMISU)
        override fun get(
            bundle: SavedState,
            key: String
        ): T? {
            return bundle.getParcelable(key, T::class.java)
            //la version de abajo esta deprecada pero en version de sdk < tiramisu, es la unica que se puede usar
//       return bundle.getParcelable(key)
        }

        override fun parseValue(value: String): T {
            return Json.decodeFromString<T>(value)
        }

        override fun serializeAsValue(value: T): String {
            return Uri.encode(Json.encodeToString(value))
        }
    }
}