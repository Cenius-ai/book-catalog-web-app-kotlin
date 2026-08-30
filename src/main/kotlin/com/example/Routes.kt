package com.example

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    val books = seedBooks()

    routing {
        get("/") {
            call.respondText(
                contentType = ContentType.Text.Html,
                text = homeTemplate()
            )
        }

        get("/books") {
            call.respondText(
                contentType = ContentType.Text.Html,
                text = bookListTemplate(books)
            )
        }

        get("/books/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
            val book = books.find { it.id == id }

            if (book != null) {
                call.respondText(
                    contentType = ContentType.Text.Html,
                    text = bookDetailTemplate(book)
                )
            } else {
                call.respondText(
                    contentType = ContentType.Text.Html,
                    status = HttpStatusCode.NotFound,
                    text = notFoundTemplate(id)
                )
            }
        }
    }
}
