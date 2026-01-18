package com.yjr.database

import org.jetbrains.exposed.sql.Table

object SettingTable : Table("tbl_setting") {
    val settingId = varchar("fld_setting_id", 36)
    val settingKey = varchar("fld_key", 30).uniqueIndex()
    val settingValue = varchar("fld_value", 30)
    val settingCrTime = long("fld_cr_time")
    val settingChTime = long("fld_ch_time")

    override val primaryKey = PrimaryKey(settingId)
}