package com.yjr.service

import com.yjr.constants.AUTO_UPDATE
import com.yjr.constants.INITIAL_STATUS
import com.yjr.constants.VERSION
import com.yjr.database.SettingTable
import com.yjr.database.StatusTable
import com.yjr.database.transaction.LogOfTransaction
import com.yjr.enumerate.ResponseStatusEnum
import com.yjr.enumerate.StatusConstantEnum
import com.yjr.enumerate.YNEnum
import com.yjr.routing.response.ResponseSettingData
import com.yjr.routing.response.RestResponseObject
import com.yjr.service.data.AddSettingData
import com.yjr.service.data.AddStatusData
import com.yjr.utils.DateTimeUtil
import com.yjr.utils.EnumUtil
import io.ktor.server.config.*
import org.jetbrains.exposed.sql.ResultRow
import org.jetbrains.exposed.sql.SortOrder
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.batchInsert
import org.jetbrains.exposed.sql.selectAll
import java.util.*

/**
 * 設定Service
 */
class SettingService(config: ApplicationConfig) {
    private val version = config.property("ktor.application.version").getString()
    private val logTransaction = LogOfTransaction(config)

    /**
     * 初始化資料
     */
    fun initialData(): RestResponseObject<Unit> {
        val settingList = listOf(
            AddSettingData(VERSION, version),
            AddSettingData(AUTO_UPDATE, YNEnum.N.code),
            AddSettingData(INITIAL_STATUS, YNEnum.Y.code)
        )
        val statusList = StatusConstantEnum.entries.map { enum -> AddStatusData(enum.code, enum.color, YNEnum.Y.code) }

        logTransaction.conditionalTransaction {
            val initialStatusData = SettingTable.select(SettingTable.settingValue)
                .where(SettingTable.settingKey eq INITIAL_STATUS).singleOrNull()
            var initialStatus = false

            if (initialStatusData != null) {
                initialStatus = EnumUtil.strToBoolean(initialStatusData[SettingTable.settingValue])
            }

            if (!initialStatus) {
                SettingTable.batchInsert(settingList) { data ->
                    this[SettingTable.settingId] = UUID.randomUUID().toString()
                    this[SettingTable.settingKey] = data.settingKey
                    this[SettingTable.settingValue] = data.settingValue
                    this[SettingTable.settingCrTime] = DateTimeUtil.getCurrentTimeLong()
                    this[SettingTable.settingChTime] = DateTimeUtil.getCurrentTimeLong()
                }

                var order: Long = 0

                StatusTable.batchInsert(statusList) { data ->
                    order = order.plus(1)
                    this[StatusTable.statusId] = UUID.randomUUID().toString()
                    this[StatusTable.statusName] = data.statusName
                    this[StatusTable.statusColor] = data.statusColor
                    this[StatusTable.statusActive] = YNEnum.Y.code
                    this[StatusTable.statusOrder] = order
                    this[StatusTable.statusCrTime] = DateTimeUtil.getCurrentTimeLong()
                    this[StatusTable.statusChTime] = DateTimeUtil.getCurrentTimeLong()
                }
            }
        }
        return RestResponseObject(ResponseStatusEnum.SUCCESS, Unit)
    }

    /**
     * 查詢設定
     */
    fun findSetting(): RestResponseObject<List<ResponseSettingData>> {
        val dataList = ArrayList<ResponseSettingData>()

        logTransaction.conditionalTransaction {
            SettingTable.selectAll().orderBy(SettingTable.settingCrTime to SortOrder.ASC).map { row ->
                dataList.add(setSettingData(row))
            }
        }

        return RestResponseObject(ResponseStatusEnum.SUCCESS, dataList)
    }

    /**
     * 設定值轉換
     */
    private fun setSettingData(row: ResultRow): ResponseSettingData {
        val crTime = DateTimeUtil.longToDateTimeStr(row[SettingTable.settingCrTime])
        val chTime = DateTimeUtil.longToDateTimeStr(row[SettingTable.settingChTime])

        return ResponseSettingData(
            row[SettingTable.settingId],
            row[SettingTable.settingKey],
            row[SettingTable.settingValue],
            crTime,
            chTime
        )
    }
}