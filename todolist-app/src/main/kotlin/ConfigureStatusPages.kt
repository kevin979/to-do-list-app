package com.yjr

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.plugins.statuspages.*
import io.ktor.server.response.*

fun Application.configureStatusPages() {
    install(StatusPages) {
        exception<Throwable> { call, cause ->
            call.application.log.error("Exception message{}", cause.message, cause)
            call.respondText(text = cause.message.toString(), status = HttpStatusCode.ExpectationFailed)
        }
    }
}