package com.yjr.database

import org.jetbrains.exposed.sql.Table

object StatusTable : Table("tbl_status") {
    val statusId = varchar("fld_status_id", 36)
    val statusName = varchar("fld_name", 36)
    val statusColor = varchar("fld_color", 7)
    val statusActive = varchar("fld_active", 1)
    val statusOrder = long("fld_order")
    val statusCrTime = long("fld_cr_time")
    val statusChTime = long("fld_ch_time")

    override val primaryKey = PrimaryKey(statusId)
}