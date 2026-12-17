package com.wira.perpustakaanminimodul4.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.wira.perpustakaanminimodul4.model.Book

@Composable
fun BookListScreen(
    books: List<Book>,
    searchQuery: String,
    favoriteIds: Set<String>,
    onlyAvailable: Boolean,
    onQueryChange: (String) -> Unit,
    onOnlyAvailableChange: (Boolean) -> Unit,
    onBookClick: (String) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onAddBook: () -> Unit
) {
    Column(
        Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(9.dp)
    ) {
        Text("Katalog Buku", style = MaterialTheme.typography.headlineSmall)
        Button(onClick = onAddBook) { Text("+ Tambah Buku") }
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onQueryChange,
            label = { Text("Cari judul atau penulis") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = onlyAvailable, onCheckedChange = onOnlyAvailableChange)
            Text("Hanya tersedia")
        }
        Text("${books.size} buku ditemukan")
        if (books.isEmpty()) {
            Text("Belum ada buku atau hasil pencarian kosong.")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(books, key = { it.id }) { book ->
                    Card(Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(12.dp)) {
                            Text(book.title, style = MaterialTheme.typography.titleMedium)
                            Text("${book.author} | ${book.category} | stok ${book.stock}")
                            Button(onClick = { onBookClick(book.id) }) { Text("Detail / Edit") }
                            Button(onClick = { onToggleFavorite(book.id) }) {
                                Text(if (book.id in favoriteIds) "Hapus Favorit" else "Tambah Favorit")
                            }
                        }
                    }
                }
            }
        }
    }
}