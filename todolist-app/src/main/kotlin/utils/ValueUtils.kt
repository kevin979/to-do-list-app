package com.yjr.utils

import java.util.*

object ValueUtils {
    fun <T> getOrDefault(value: T, default: T): T {
        return value ?: default
    }

    fun toUppercase(value: String): String {
        return value.uppercase(Locale.getDefault())
    }

    fun toUTF8(value: String): String {
        val strAsByteArray = value.encodeToByteArray()
        return String(strAsByteArray, Charsets.UTF_8)
    }
}