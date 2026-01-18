package com.yjr.service

import com.yjr.component.TaskComponent
import com.yjr.database.TaskTable
import com.yjr.database.transaction.LogOfTransaction
import com.yjr.enumerate.ResponseStatusEnum
import com.yjr.enumerate.YNEnum
import com.yjr.routing.response.ResponseTaskData
import com.yjr.routing.response.RestResponseObject
import com.yjr.service.data.AddTaskData
import com.yjr.utils.DateTimeUtil
import io.ktor.server.config.*
import org.jetbrains.exposed.sql.ResultRow
import org.jetbrains.exposed.sql.SortOrder
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.statements.api.ExposedBlob
import java.util.*

/**
 * 任務Service
 */
class TaskService(config: ApplicationConfig) {
    private val logTransaction = LogOfTransaction(config)
    private val taskComponent = TaskComponent()

    /**
     * 查詢任務清單
     */
    fun findTask(): RestResponseObject<List<ResponseTaskData>> {
        val taskDataList = ArrayList<ResponseTaskData>()

        logTransaction.conditionalTransaction {
            TaskTable.selectAll().orderBy(TaskTable.taskOrder to SortOrder.ASC).map { row ->
                taskDataList.add(setTaskData(row))
            }
        }
        return RestResponseObject(ResponseStatusEnum.SUCCESS, taskDataList)
    }

    /**
     * 新增任務
     */
    fun addTask(addTaskData: AddTaskData): RestResponseObject<Unit> {
        logTransaction.conditionalTransaction {
            val content = ExposedBlob(addTaskData.taskContent.toByteArray(Charsets.UTF_8))
            val id: String = UUID.randomUUID().toString()
            TaskTable.insert {
                it[taskId] = id
                it[taskTitle] = addTaskData.taskTitle
                it[taskContent] = content
                it[statusId] = addTaskData.statusId
                it[taskActive] = YNEnum.Y.code
                it[taskNotify] = YNEnum.N.code
                it[taskDueDate] = addTaskData.taskDueDate
                it[taskOrder] = taskComponent.findMaxOrder().plus(1)
                it[taskCrTime] = DateTimeUtil.getCurrentTimeLong()
                it[taskChTime] = DateTimeUtil.getCurrentTimeLong()
            }
        }
        return RestResponseObject(ResponseStatusEnum.SUCCESS, Unit)
    }

    /**
     * 設定任務資料
     */
    private fun setTaskData(row: ResultRow): ResponseTaskData {
        val content = String(row[TaskTable.taskContent].bytes, Charsets.UTF_8)
        val dueDate = row[TaskTable.taskDueDate]
        return ResponseTaskData(
            row[TaskTable.taskId],
            row[TaskTable.taskTitle],
            content,
            row[TaskTable.statusId],
            row[TaskTable.taskActive],
            if (dueDate == 0L) "" else DateTimeUtil.longToDateStr(row[TaskTable.taskDueDate]),
            row[TaskTable.taskOrder]
        )
    }
}