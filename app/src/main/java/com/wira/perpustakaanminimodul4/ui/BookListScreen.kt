package com.wira.perpustakaanminimodul4.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Alignment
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
    onToggleFavorite: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Katalog Buku", style = MaterialTheme.typography.headlineSmall)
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
            Text("Tidak ada buku yang sesuai pencarian.")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(items = books, key = { it.id }) { book ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(12.dp)) {
                            Text(book.title, style = MaterialTheme.typography.titleMedium)
                            Text("${book.author} • ${book.category} • stok: ${book.stock}")
                            Button(onClick = { onBookClick(book.id) }) { Text("Lihat Detail") }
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
