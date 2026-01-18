package com.yjr.database

import org.jetbrains.exposed.sql.Table

object TaskTable : Table("tbl_task") {
    val taskId = varchar("fld_task_id", 36)
    val taskTitle = varchar("fld_title", 200)
    val taskContent = blob("fld_content")
    val statusId = varchar("fld_status_id", 36)
    val taskActive = varchar("fld_active", 1)
    val taskNotify = varchar("fld_notify", 1)
    val taskDueDate = long("fld_due_date")
    val taskOrder = long("fld_order")
    val taskCrTime = long("fld_cr_time")
    val taskChTime = long("fld_ch_time")

    override val primaryKey = PrimaryKey(taskId)
}