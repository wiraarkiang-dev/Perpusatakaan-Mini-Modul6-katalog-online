package com.wira.perpustakaanminimodul4.viewmodel

import androidx.lifecycle.ViewModel
import com.wira.perpustakaanminimodul4.data.BookRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LibraryViewModel : ViewModel() {
    private val repository = BookRepository()
    private val _uiState = MutableStateFlow(LibraryUiState(books = repository.getAllBooks()))
    val uiState: StateFlow<LibraryUiState> = _uiState.asStateFlow()

    fun updateSearchQuery(query: String) {
        _uiState.update { current -> current.copy(searchQuery = query) }
    }

    fun setOnlyAvailable(value: Boolean) {
        _uiState.update { current -> current.copy(onlyAvailable = value) }
    }

    fun toggleFavorite(bookId: String) {
        _uiState.update { current ->
            val nextIds = if (bookId in current.favoriteIds) {
                current.favoriteIds - bookId
            } else {
                current.favoriteIds + bookId
            }
            current.copy(favoriteIds = nextIds)
        }
    }
}