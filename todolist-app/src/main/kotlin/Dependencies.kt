package com.yjr

import com.yjr.mapping.RoutingMapper
import com.yjr.service.SettingService
import com.yjr.service.StatusService
import com.yjr.service.TaskService
import io.ktor.server.application.*
import io.ktor.server.config.*
import io.ktor.server.plugins.di.*

fun Application.registerDependencies(config: ApplicationConfig) {
    dependencies {
        provide<SettingService> { SettingService(config) }
        provide<StatusService> { StatusService(config) }
        provide<TaskService> { TaskService(config) }
        provide<RoutingMapper> { RoutingMapper() }
    }
}