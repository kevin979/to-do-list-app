package com.yjr.routing.response

import kotlinx.serialization.Serializable

@Serializable
data class ResponseStatusData(
    val statusId: String,
    val statusName: String,
    val statusColor: String,
    val statusActive: String,
    val statusOrder: Long
)
