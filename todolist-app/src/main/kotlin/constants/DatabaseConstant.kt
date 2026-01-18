package com.yjr.constants

const val DB_NAME = "todolist"

const val INITIAL_TABLE_STATUS = "CREATE TABLE IF NOT EXISTS tbl_status( " +
        "fld_status_id TEXT(36) PRIMARY KEY, " +
        "fld_name TEXT(36) NOT NULL, " +
        "fld_color TEXT(7) NOT NULL, " +
        "fld_active TEXT(1) NOT NULL, " +
        "fld_order INTEGER NOT NULL, " +
        "fld_cr_time INTEGER NOT NULL, " +
        "fld_ch_time INTEGER NOT NULL " +
        ")"

const val INITIAL_TABLE_TASK = "CREATE TABLE IF NOT EXISTS tbl_task( " +
        "fld_task_id TEXT(36) PRIMARY KEY, " +
        "fld_title TEXT(200) NOT NULL, " +
        "fld_content BLOB NOT NULL, " +
        "fld_status_id TEXT(36) NOT NULL, " +
        "fld_active TEXT(1) NOT NULL, " +
        "fld_notify TEXT(1) NOT NULL, " +
        "fld_due_date INTEGER NOT NULL, " +
        "fld_order INTEGER NOT NULL, " +
        "fld_cr_time INTEGER NOT NULL, " +
        "fld_ch_time INTEGER NOT NULL " +
        ")"

const val INITIAL_TABLE_SETTING = "CREATE TABLE IF NOT EXISTS tbl_setting(" +
        "fld_setting_id TEXT(36) NOT NULL PRIMARY KEY, " +
        "fld_key TEXT(30) NOT NULL, " +
        "fld_value TEXT(30) NOT NULL," +
        "fld_cr_time INTEGER NOT NULL, " +
        "fld_ch_time INTEGER NOT NULL, " +
        "UNIQUE(fld_key)" +
        ")"