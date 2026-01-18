package com.yjr

import io.ktor.server.application.*
import io.ktor.server.request.*

val ApiLoggerPlugin = createApplicationPlugin(name = "ApiLoggerPlugin") {
    onCall { call ->
        val method = call.request.httpMethod
        val uri = call.request.uri
        println("Request [$method $uri]")
    }

    onCallRespond { call, _ ->
        val status = call.response.status()
        println("[${call.request.httpMethod} ${call.request.uri}] Response status: $status")
    }
}