package com.wira.perpustakaanminimodul4.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import com.wira.perpustakaanminimodul4.model.Book

@Composable
fun FavoritesScreen(
    favoriteBooks: List<Book>,
    onBookClick: (String) -> Unit,
    onRemoveFavorite: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Buku Favorit", style = MaterialTheme.typography.headlineSmall)
        if (favoriteBooks.isEmpty()) {
            Text("Belum ada buku favorit. Tambahkan dari Katalog.")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(favoriteBooks, key = { it.id }) { book ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(12.dp)) {
                            Text(book.title)
                            Text("Penulis: ${book.author}")
                            Button(onClick = { onBookClick(book.id) }) { Text("Detail") }
                            Button(onClick = { onRemoveFavorite(book.id) }) { Text("Hapus dari Favorit") }
                        }
                    }
                }
            }
        }
    }
}
