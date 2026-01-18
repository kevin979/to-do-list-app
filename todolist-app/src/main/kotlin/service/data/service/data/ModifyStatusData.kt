package com.yjr.service.data.service.data


data class ModifyStatusData(
    val statusId: String,
    val statusName: String,
    val statusColor: String,
    val statusActive: String,
    val statusOrder: Long
)
