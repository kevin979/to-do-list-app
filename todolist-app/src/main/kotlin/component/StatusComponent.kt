package com.yjr.component

import com.yjr.database.StatusTable
import com.yjr.utils.ValueUtils
import org.jetbrains.exposed.sql.SortOrder
import org.jetbrains.exposed.sql.selectAll

class StatusComponent {
    /**
     * 查詢狀態排序最大數
     */
    fun findMaxOrder(): Long {
        val order = StatusTable.select(StatusTable.statusOrder)
            .orderBy(StatusTable.statusOrder to SortOrder.DESC)
            .limit(1)
            .firstOrNull()

        return if (order != null) {
            ValueUtils.getOrDefault(order[StatusTable.statusOrder], 1)
        } else {
            0
        }
    }
}