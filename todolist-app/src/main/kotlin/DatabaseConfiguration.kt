package com.yjr

import com.yjr.constants.*
import com.yjr.database.transaction.LogOfTransaction
import io.ktor.server.application.*
import io.ktor.server.config.*
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.TransactionManager

fun Application.configureDatabases(config: ApplicationConfig) {
    val dbUrl = config.property("database.url").getString()
    val logTransaction = LogOfTransaction(config)

    Database.connect(dbUrl, "org.sqlite.JDBC")

    logTransaction.conditionalTransaction {
        initial()
    }
}

fun initial() {
    val initialSQLList = listOf(
        INITIAL_TABLE_STATUS,
        INITIAL_TABLE_TASK,
        INITIAL_TABLE_SETTING
    )
    SchemaUtils.createDatabase(DB_NAME)

    initialSQLList.stream().forEach { sql ->
        TransactionManager.current().exec(sql)
    }
}