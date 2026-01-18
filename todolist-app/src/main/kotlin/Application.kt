package com.yjr

import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.plugins.cors.routing.*
import javax.naming.ConfigurationException

fun main(args: Array<String>) {
    EngineMain.main(args)
}

fun Application.module() {
    registerDependencies(environment.config)
    configureDatabases(environment.config)

    install(CORS) {
        allowMethod(HttpMethod.Get)
        allowMethod(HttpMethod.Post)
        allowMethod(HttpMethod.Put)
        allowMethod(HttpMethod.Delete)

        allowHeader(HttpHeaders.ContentType)
        allowHeader(HttpHeaders.Authorization)

        allowCredentials = true

        allowHost("localhost:5173", schemes = listOf("http")) // Vue dev server
    }

    install(ContentNegotiation) {
        json()
    }

    install(ApiLoggerPlugin)

    configureStatusPages()

    configureRouting()
}