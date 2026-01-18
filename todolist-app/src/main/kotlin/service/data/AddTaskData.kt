package com.yjr.service.data

data class AddTaskData(
    val taskTitle: String,
    val taskContent: String,
    val statusId: String,
    val taskDueDate: Long
)
