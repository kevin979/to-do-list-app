package com.yjr.routing.request.routing.request

import kotlinx.serialization.Serializable

@Serializable
data class RequestModifyStatusData(
    val statusId: String,
    val statusName: String,
    val statusColor: String,
    val statusActive: String,
    val statusOrder: Long
)

