package com.wira.perpustakaanminimodul4.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.wira.perpustakaanminimodul4.model.Book

@Composable
fun BookDetailScreen(
    book: Book?,
    isFavorite: Boolean,
    onBack: () -> Unit,
    onToggleFavorite: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(onClick = onBack) { Text("Kembali") }
        if (book == null) {
            Text("Buku tidak ditemukan")
        } else {
            Text("Detail Buku", style = MaterialTheme.typography.headlineSmall)
            Text("ID: ${book.id}")
            Text("Judul: ${book.title}")
            Text("Penulis: ${book.author}")
            Text("Kategori: ${book.category}")
            Text("Stok: ${book.stock}")
            Button(onClick = { onToggleFavorite(book.id) }) {
                Text(if (isFavorite) "Hapus Favorit" else "Tambahkan ke Favorit")
            }
        }
    }
}
