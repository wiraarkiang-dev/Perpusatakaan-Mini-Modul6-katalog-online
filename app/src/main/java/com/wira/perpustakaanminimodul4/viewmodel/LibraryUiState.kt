package com.wira.perpustakaanminimodul4.viewmodel

import com.wira.perpustakaanminimodul4.model.Book

data class LibraryUiState(
    val books: List<Book> = emptyList(),
    val searchQuery: String = "",
    val favoriteIds: Set<String> = emptySet(),
    val onlyAvailable: Boolean = false // latihan H.2
) {
    val visibleBooks: List<Book>
        get() = books.filter { book ->
            val cocok = book.title.contains(searchQuery, ignoreCase = true) ||
                    book.author.contains(searchQuery, ignoreCase = true)
            cocok && (!onlyAvailable || book.stock > 0)
        }

    val favoriteBooks: List<Book>
        get() = books.filter { it.id in favoriteIds }
}
