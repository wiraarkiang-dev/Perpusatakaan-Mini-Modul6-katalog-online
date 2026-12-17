package com.wira.perpustakaanminimodul4.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.wira.perpustakaanminimodul4.model.Book

@Composable
fun BookDetailScreen(
    book: Book?,
    isFavorite: Boolean,
    onBack: () -> Unit,
    onEdit: (String) -> Unit,
    onDelete: (String) -> Unit,
    onToggleFavorite: (String) -> Unit
) {
    var confirmDelete by remember { mutableStateOf(false) }

    Column(
        Modifier.fillMaxSize().padding(16.dp),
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
            Button(onClick = { onEdit(book.id) }) { Text("Ubah Buku") }
            Button(onClick = { onToggleFavorite(book.id) }) {
                Text(if (isFavorite) "Hapus Favorit" else "Tambah Favorit")
            }
            Button(onClick = { confirmDelete = true }) { Text("Hapus Buku") }
            if (confirmDelete) {
                AlertDialog(
                    onDismissRequest = { confirmDelete = false },
                    title = { Text("Konfirmasi Hapus") },
                    text = { Text("Hapus buku '${book.title}'?") },
                    confirmButton = {
                        TextButton(onClick = { confirmDelete = false; onDelete(book.id) }) {
                            Text("Hapus")
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { confirmDelete = false }) { Text("Batal") }
                    }
                )
            }
        }
    }
}