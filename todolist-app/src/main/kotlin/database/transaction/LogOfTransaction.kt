package com.yjr.database.transaction

import io.ktor.server.config.*
import org.jetbrains.exposed.sql.StdOutSqlLogger
import org.jetbrains.exposed.sql.Transaction
import org.jetbrains.exposed.sql.addLogger
import org.jetbrains.exposed.sql.transactions.transaction

/**
 * 開啟資料庫連線並印出log
 */
class LogOfTransaction(private val config: ApplicationConfig) {
    val showSQL: Boolean = config.property("database.show-sql").getAs()

    fun <T> conditionalTransaction(block: Transaction.() -> T): T {
        return transaction {
            if (showSQL) {
                addLogger(StdOutSqlLogger)
            }
            block()
        }
    }
}