package com.yjr.routing.request

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonIgnoreUnknownKeys

@OptIn(ExperimentalSerializationApi::class)
@Serializable
@JsonIgnoreUnknownKeys
data class RequestAddTaskData(
    val taskTitle: String,
    val taskContent: String,
    val statusId: String,
    val taskDueDate: String
)
