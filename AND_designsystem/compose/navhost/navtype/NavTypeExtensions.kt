package com.accor.designsystem.compose.navhost.navtype

import android.net.Uri
import android.os.Bundle
import androidx.navigation.NavType
import com.accor.tools.serialization.decodeFromJson
import com.accor.tools.serialization.encodeToJson

inline fun <reified T> navTypeOf(
    isNullableAllowed: Boolean = false,
) = object : NavType<T>(isNullableAllowed = isNullableAllowed) {
    override fun put(bundle: Bundle, key: String, value: T) = bundle.putString(key, value.encodeToJson())

    override fun get(bundle: Bundle, key: String): T? = bundle.getString(key)?.decodeFromJson<T>()

    override fun parseValue(value: String): T = Uri.decode(value).decodeFromJson()

    override fun serializeAsValue(value: T): String = Uri.encode(value.encodeToJson())
}
