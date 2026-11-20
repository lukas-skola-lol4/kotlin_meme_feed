package com.codeclub.loop.server.extras

import com.codeclub.loop.server.repository.PostRepository
import com.codeclub.loop.shared.CreatePostRequest
import com.codeclub.loop.shared.PostDto
import kotlinx.serialization.json.Json
import java.io.File

/**
 * BONUS: Úložiště, které přežije restart serveru (viz BONUS_CHALLENGES.md, výzva 6).
 *
 * Princip: celý seznam držíme v paměti a po každé změně ho přepíšeme do souboru posts.json.
 * Pro školní projekt naprosto stačí; „opravdové“ aplikace by použily databázi.
 *
 * Zapnutí: v Application.kt změň `InMemoryPostRepository()` na `JsonFilePostRepository()`.
 */
class JsonFilePostRepository(
    private val file: File = File("posts.json"),
) : PostRepository {

    private val json = Json {
        prettyPrint = true
        ignoreUnknownKeys = true
    }

    /** Aktuální data v paměti. Měň je jen uvnitř `synchronized(lock) { … }`. */
    private val posts = mutableListOf<PostDto>()
    private val lock = Any()

    init {
        // TODO(BONUS): Při startu načti existující soubor:
        //   if (file.exists()) {
        //       posts += json.decodeFromString<List<PostDto>>(file.readText())
        //   }
        //   (importy: kotlinx.serialization.decodeFromString, kotlinx.serialization.encodeToString)
    }

    /** Zapíše aktuální seznam do souboru. Volej po každé změně. */
    private fun save() {
        // TODO(BONUS): file.writeText(json.encodeToString(posts.toList()))
    }

    override fun getAll(): List<PostDto> = synchronized(lock) {
        // TODO(BONUS): return posts.sortedByDescending { it.id }
        TODO("BONUS: doprogramuj getAll()")
    }

    override fun add(request: CreatePostRequest): PostDto = synchronized(lock) {
        // TODO(BONUS): Nové ID = (posts.maxOfOrNull { it.id } ?: 0) + 1,
        //   vytvoř PostDto (stejně jako v InMemoryPostRepository), přidej do posts, zavolej save().
        TODO("BONUS: doprogramuj add()")
    }

    override fun like(id: Int): PostDto? = synchronized(lock) {
        // TODO(BONUS): Stejně jako v InMemoryPostRepository + na konci save().
        TODO("BONUS: doprogramuj like()")
    }
}
