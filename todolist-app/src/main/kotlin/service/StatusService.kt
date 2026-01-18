package com.yjr.service

import com.yjr.component.StatusComponent
import com.yjr.component.TaskComponent
import com.yjr.database.StatusTable
import com.yjr.database.transaction.LogOfTransaction
import com.yjr.enumerate.ResponseStatusEnum
import com.yjr.routing.response.ResponseStatusData
import com.yjr.routing.response.RestResponseObject
import com.yjr.service.data.AddStatusData
import com.yjr.service.data.service.data.ModifyStatusData
import com.yjr.utils.DateTimeUtil
import io.ktor.server.config.*
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import java.util.*

/**
 * 狀態Service
 */
class StatusService(config: ApplicationConfig) {
    private val logTransaction = LogOfTransaction(config)
    private val statusComponent = StatusComponent()
    private val taskComponent = TaskComponent()

    /**
     * 新增狀態
     * @param statusData 狀態資料
     * @return 狀態結果清單
     */
    fun addStatus(statusData: AddStatusData): RestResponseObject<Unit> {
        logTransaction.conditionalTransaction {
            val order = statusComponent.findMaxOrder()

            StatusTable.insert {
                it[statusId] = UUID.randomUUID().toString()
                it[statusName] = statusData.statusName
                it[statusColor] = statusData.statusColor
                it[statusActive] = statusData.statusActive
                it[statusOrder] = order.plus(1)
                it[statusCrTime] = DateTimeUtil.getCurrentTimeLong()
                it[statusChTime] = DateTimeUtil.getCurrentTimeLong()
            }
        }
        return RestResponseObject(ResponseStatusEnum.SUCCESS, Unit)
    }

    /**
     * 查詢狀態
     * @return 狀態結果清單
     */
    fun findStatus(): RestResponseObject<List<ResponseStatusData>> {
        val statusDataList = ArrayList<ResponseStatusData>()
        logTransaction.conditionalTransaction {
            StatusTable.selectAll().orderBy(StatusTable.statusOrder to SortOrder.ASC)
                .map { row -> statusDataList.add(setStatusData(row)) }
        }

        return RestResponseObject(ResponseStatusEnum.SUCCESS, statusDataList)
    }

    /**
     * 更新狀態
     * @param statusData 狀態資料
     * @return 狀態結果清單
     */
    fun modifyStatus(statusData: ModifyStatusData): RestResponseObject<Unit> {
        logTransaction.conditionalTransaction {
            StatusTable.update({ StatusTable.statusId eq statusData.statusId }) {
                it[statusName] = statusData.statusName
                it[statusColor] = statusData.statusColor
                it[statusActive] = statusData.statusActive
                it[statusOrder] = statusData.statusOrder
                it[statusChTime] = DateTimeUtil.getCurrentTimeLong()
            }
        }
        return RestResponseObject(ResponseStatusEnum.SUCCESS, Unit)
    }

    /**
     * 刪除狀態
     * @param id 狀態ID
     */
    fun removeStatus(id: String): RestResponseObject<String> {
        var message = ResponseStatusEnum.SUCCESS.name
        var status = ResponseStatusEnum.SUCCESS;
        logTransaction.conditionalTransaction {
            val hasData = taskComponent.isHasTaskByStatusId(id)
            if (hasData) {
                status = ResponseStatusEnum.EXCEPTION
                message = "無法刪除狀態，目前有任務使用該狀態中"
            } else {
                StatusTable.deleteWhere { StatusTable.statusId eq id }
            }
        }
        return RestResponseObject(status, message)
    }

    /**
     * 設定狀態資料
     * @param row 資料庫資料
     * @return 狀態資料
     */
    private fun setStatusData(row: ResultRow): ResponseStatusData {
        return ResponseStatusData(
            row[StatusTable.statusId],
            row[StatusTable.statusName],
            row[StatusTable.statusColor],
            row[StatusTable.statusActive],
            row[StatusTable.statusOrder]
        )
    }
}