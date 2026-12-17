package com.wira.perpustakaanminimodul4.viewmodel

import com.wira.perpustakaanminimodul4.model.Book

data class LibraryUiState(
    val books: List<Book> = emptyList(),
    val searchQuery: String = "",
    val favoriteIds: Set<String> = emptySet(),
    val isLoading: Boolean = true,
    val onlyAvailable: Boolean = false
) {
    val visibleBooks: List<Book>
        get() = books.filter {
            val cocok = it.title.contains(searchQuery, ignoreCase = true) ||
                    it.author.contains(searchQuery, ignoreCase = true)
            cocok && (!onlyAvailable || it.stock > 0)
        }

    val favoriteBooks: List<Book>
        get() = books.filter { it.id in favoriteIds }
}