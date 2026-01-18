package com.yjr

import com.yjr.constants.*
import com.yjr.mapping.RoutingMapper
import com.yjr.routing.request.RequestAddStatusData
import com.yjr.routing.request.RequestAddTaskData
import com.yjr.routing.request.RestRequestObject
import com.yjr.routing.request.routing.request.RequestModifyStatusData
import com.yjr.service.SettingService
import com.yjr.service.StatusService
import com.yjr.service.TaskService
import io.ktor.server.application.*
import io.ktor.server.plugins.di.*
import io.ktor.server.plugins.openapi.*
import io.ktor.server.plugins.swagger.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    val settingService: SettingService by dependencies
    val statusService: StatusService by dependencies
    val taskService: TaskService by dependencies
    val routingMapper: RoutingMapper by dependencies

    routing {
        openAPI(path = OPENAPI)
        swaggerUI(path = SWAGGER)

        //初始化
        get(INITIAL) {
            call.respond(settingService.initialData())
        }

        //查詢設定
        get(FIND_SETTING) {
            call.respond(settingService.findSetting())
        }

        //查詢狀態
        get(FIND_STATUS) {
            call.respond(statusService.findStatus())
        }

        //新增狀態
        post(ADD_STATUS) {
            val body = call.receive<RestRequestObject<RequestAddStatusData>>()
            val statusData = routingMapper.toAddStatusData(body.body)
            call.respond(statusService.addStatus(statusData))
        }

        //異動狀態
        put(MODIFY_STATUS) {
            val body = call.receive<RestRequestObject<RequestModifyStatusData>>()
            val statusData = routingMapper.toModifyStatusData(body.body)
            call.respond(statusService.modifyStatus(statusData))
        }

        //刪除狀態
        delete(REMOVE_STATUS) {
            val id = call.parameters["id"].toString()
            call.respond(statusService.removeStatus(id))
        }

        //查詢任務
        get(FIND_TASK) {
            call.respond(taskService.findTask())
        }

        //新增任務
        post(ADD_TASK) {
            val body = call.receive<RestRequestObject<RequestAddTaskData>>()
            val taskData = routingMapper.toAddTaskData(body.body)
            call.respond(taskService.addTask(taskData))
        }

    }
}
