package com.example

import io.ktor.server.application.Application
import io.ktor.server.response.respond
import io.ktor.server.response.respondText
import io.ktor.server.routing.get
import io.ktor.server.routing.routing

fun Application.configureRouting() {
    routing {
        get(path = "/") {
            call.respondText("Hello World!")
        }

//        get("/articles") {
//            call.respondText("Articles endpoint")
//        }

        get(path = "/articles") {
            call.respond(
                listOf("Ktor basic", "Android Compose", "System Design")
            )
        }
    }
}
