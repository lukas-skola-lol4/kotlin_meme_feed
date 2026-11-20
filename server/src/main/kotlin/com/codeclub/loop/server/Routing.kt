package com.codeclub.loop.server

import com.codeclub.loop.server.extras.configureUploadRoutes
import com.codeclub.loop.server.repository.PostRepository
import io.ktor.server.application.Application
import io.ktor.server.response.respondText
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.route
import io.ktor.server.routing.routing

fun Application.configureRouting(repository: PostRepository) {
    routing {
        // Hotové: rychlá kontrola, že server běží. Otevři http://localhost:8080/health
        get("/health") {
            call.respondText("OK")
        }

        route("/posts") {

            get {
                // TODO(LEKCE 1): Vrať všechny příspěvky jako JSON:
                //   call.respond(repository.getAll())
                //   (import io.ktor.server.response.respond)
                //
                // BONUS: Vyhledávání a řazení přes query parametry:
                //   val q = call.request.queryParameters["q"]        // GET /posts?q=gradle
                //   val sort = call.request.queryParameters["sort"]  // GET /posts?sort=likes
                //   → filtruj podle caption.contains(q, ignoreCase = true), řaď sortedByDescending { it.likes }
                //
                // Dokud tu nic není, Ktor vrací 404.
            }

            post {
                // TODO(LEKCE 1): Přijmi nový příspěvek a ulož ho:
                //   val request = call.receive<CreatePostRequest>()
                //   if (request.author.isBlank() || request.imageUrl.isBlank()) {
                //       throw BadRequestException("author a imageUrl jsou povinné")
                //   }
                //   val created = repository.add(request)
                //   call.respond(HttpStatusCode.Created, created)
                //   (importy: io.ktor.server.request.receive, io.ktor.server.plugins.BadRequestException,
                //    io.ktor.http.HttpStatusCode, com.codeclub.loop.shared.CreatePostRequest)
            }

            post("/{id}/like") {
                // TODO(LEKCE 1): Přidej lajk:
                //   val id = call.parameters["id"]?.toIntOrNull()
                //       ?: throw BadRequestException("id musí být číslo")
                //   val updated = repository.like(id)
                //       ?: throw NotFoundException("Příspěvek $id neexistuje")
                //   call.respond(updated)
            }
        }

        // BONUS: POST /upload + statické soubory /uploads/… (hotové, viz extras/UploadRoutes.kt)
        configureUploadRoutes()
    }
}
