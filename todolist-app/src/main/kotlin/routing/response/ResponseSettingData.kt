package com.yjr.routing.response

import kotlinx.serialization.Serializable

@Serializable
data class ResponseSettingData(
    val settingId: String,
    val settingKey: String,
    val settingValue: String,
    val settingCrTime: String,
    val settingChTime: String
)