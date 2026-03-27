package com.example

import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.response.respondText
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.routing
import kotlinx.serialization.Serializable

@kotlinx.serialization.Serializable
data class Article(
    val id: Int,
    val title: String,
    val content: String
)

val articles = mutableListOf(
    Article(1, "Ktor Basics", "Learn Ktor"),
    Article(2, "Compose", "UI Toolkit")
)

@Serializable
data class CreateArticleRequest(
    val title: String,
    val content: String
)

var currentId = articles.size

fun Application.configureRouting() {
    routing {
        get(path = "/") {
            call.respondText("Hello World!")
        }

//        get("/articles") {
//            call.respondText("Articles endpoint")
//        }

        get(path = "/articles") {
            call.respond(articles)
        }

        get(path = "/articles/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()

            if (id == null) {
                call.respond(HttpStatusCode.BadRequest, "Invalid ID")
                return@get
            }

            val article = articles.find { it.id == id }

            if (article == null) {
                call.respond(status = HttpStatusCode.NotFound, "Article not found")
            } else {
                call.respond(article)
            }
        }

        post(path = "/articles") {
            val request = call.receive<CreateArticleRequest>()
            val article = Article(
                id = ++currentId,
                title = request.title,
                content = request.content
            )
            articles.add(article)
            call.respond(status = HttpStatusCode.Created, message = article)
        }
    }
}
