package com.yjr.routing.response

import kotlinx.serialization.Serializable

@Serializable
data class ResponseTaskData(
    val taskId: String,
    val taskTitle: String,
    val taskContent: String,
    val statusId: String,
    val taskActive: String,
    val taskDueDate: String,
    val taskOrder: Long
)