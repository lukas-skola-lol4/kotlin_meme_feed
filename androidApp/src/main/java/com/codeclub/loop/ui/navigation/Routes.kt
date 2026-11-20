package com.codeclub.loop.ui.navigation

import kotlinx.serialization.Serializable

/*
 * Type-safe navigace: každá obrazovka = jedna @Serializable třída/objekt.
 * Pokud by obrazovka potřebovala parametr (např. ID příspěvku), použij data class:
 *   @Serializable data class PostDetailRoute(val postId: Int)
 */

/** Hlavní feed s memy. */
@Serializable
data object FeedRoute

/** Formulář pro nový příspěvek. */
@Serializable
data object NewPostRoute

// TODO(BONUS): Odkomentuj, přidej položky do spodní lišty v MainActivity a composable<…> do NavHost.
// @Serializable
// data object SearchRoute
//
// @Serializable
// data object TopPostsRoute
