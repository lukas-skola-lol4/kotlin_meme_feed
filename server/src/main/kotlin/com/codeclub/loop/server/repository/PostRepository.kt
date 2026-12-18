package com.codeclub.loop.server.repository

import com.codeclub.loop.shared.CreatePostRequest
import com.codeclub.loop.shared.PostDto
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.atomic.AtomicInteger

/**
 * „Smlouva“, jak se pracuje s příspěvky. Routy znají jen tohle rozhraní,
 * takže úložiště (paměť / soubor / databáze) jde vyměnit na jednom řádku v Application.kt.
 */
interface PostRepository {
    /** Všechny příspěvky, nejnovější první. */
    fun getAll(): List<PostDto>

    /** Vytvoří nový příspěvek a vrátí ho i s přiděleným ID. */
    fun add(request: CreatePostRequest): PostDto

    /** Přidá lajk. Vrátí aktualizovaný příspěvek, nebo null, pokud ID neexistuje. */
    fun like(id: Int): PostDto?
}

/**
 * Úložiště v paměti – po restartu serveru se data ztratí (to v LEKCI 1 nevadí).
 *
 * CopyOnWriteArrayList a AtomicInteger jsou bezpečné, i když přijde víc požadavků najednou
 * (server obsluhuje každý požadavek ve vlastní korutině).
 */
class InMemoryPostRepository : PostRepository {

    private val posts = CopyOnWriteArrayList<PostDto>()
    private val nextId = AtomicInteger(1)

    init {
        // TODO(LEKCE 1): Přidej 2–3 úvodní příspěvky, ať feed není prázdný, např.:
        add(CreatePostRequest("pan_ucitel", "https://picsum.photos/seed/server-1/1080/1080", "Server žije! 🎉"))
        add(CreatePostRequest("Pepa", "image_cool.png", "Druhý post - wow"))
        like(1)
        like(1)
        like(1)
        like(2)
        like(2)
        add(CreatePostRequest("Alfred", "sad.jpg", "wow, nemám žadné liky :,("))

    }

    override fun getAll(): List<PostDto> {
        // TODO(LEKCE 1): Vrať kopii seznamu, nejnovější nahoře:
        return posts.sortedByDescending { it.id }
        // TODO("LEKCE 1: doprogramuj getAll()")
    }

    override fun add(request: CreatePostRequest): PostDto {
        // TODO(LEKCE 1): Vytvoř PostDto:
        val post = PostDto(
            id = nextId.getAndIncrement(),
            author = request.author,
            avatarUrl = "https://picsum.photos/seed/${request.author}/200",
            imageUrl = request.imageUrl,
            caption = request.caption,
            likes = 0,)
        posts.add(post)
        return post
        // TODO("LEKCE 1: doprogramuj add()")
    }

    override fun like(id: Int): PostDto? {
        // TODO(LEKCE 1): Najdi index příspěvku, zvyš likes a nahraď ho:
        val index = posts.indexOfFirst { it.id == id }
        if (index == -1) return null
        val updated = posts[index].copy(likes = posts[index].likes + 1)
        posts[index] = updated
        return updated
        // (Bonusová otázka: co když dva lidé lajknou ve stejnou milisekundu? Pomůže @Synchronized.)
        // TODO("LEKCE 1: doprogramuj like()")
    }
}
