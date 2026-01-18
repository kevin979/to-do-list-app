package com.yjr.mapping

import com.yjr.routing.request.RequestAddStatusData
import com.yjr.routing.request.RequestAddTaskData
import com.yjr.routing.request.routing.request.RequestModifyStatusData
import com.yjr.service.data.AddStatusData
import com.yjr.service.data.AddTaskData
import com.yjr.service.data.service.data.ModifyStatusData
import com.yjr.utils.DateTimeUtil
import com.yjr.utils.ValueUtils

/**
 * 資料轉換層
 */
class RoutingMapper {
    fun toAddStatusData(rqData: RequestAddStatusData): AddStatusData {
        return AddStatusData(rqData.statusName, ValueUtils.toUppercase(rqData.statusColor), rqData.statusActive)
    }

    fun toModifyStatusData(rqData: RequestModifyStatusData): ModifyStatusData {
        return ModifyStatusData(
            rqData.statusId,
            rqData.statusName,
            ValueUtils.toUppercase(rqData.statusColor),
            rqData.statusActive,
            rqData.statusOrder
        )
    }

    fun toAddTaskData(rqData: RequestAddTaskData): AddTaskData {
        val dueDate = if (rqData.taskDueDate.isEmpty()) 0 else DateTimeUtil.stringToDateTimeLong(rqData.taskDueDate)
        return AddTaskData(rqData.taskTitle, rqData.taskContent, rqData.statusId, dueDate)
    }
}