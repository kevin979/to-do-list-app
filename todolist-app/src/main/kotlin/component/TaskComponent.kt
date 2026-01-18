package com.yjr.component

import com.yjr.database.TaskTable
import com.yjr.utils.ValueUtils
import org.jetbrains.exposed.sql.SortOrder

class TaskComponent {
    /**
     * 查詢任務排序最大號碼
     */
    fun findMaxOrder(): Long {
        val order = TaskTable.select(TaskTable.taskOrder)
            .orderBy(TaskTable.taskOrder to SortOrder.DESC)
            .limit(1)
            .singleOrNull()
        return if (order != null) {
            ValueUtils.getOrDefault(order[TaskTable.taskOrder], 1)
        } else {
            0
        }
    }

    /**
     * 查詢任務中是否有該statusId的資料
     * @param statusId 狀態id
     */
    fun isHasTaskByStatusId(statusId: String): Boolean {
        val result = TaskTable.select(TaskTable.taskId)
            .where { TaskTable.statusId eq statusId }
            .limit(1)
            .singleOrNull()
        return result != null
    }
}