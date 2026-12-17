package com.wira.perpustakaanminimodul4.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.wira.perpustakaanminimodul4.model.OnlineBook
import com.wira.perpustakaanminimodul4.viewmodel.OnlineCatalogUiState

@Composable
fun OnlineCatalogScreen(
    state: OnlineCatalogUiState,
    onQueryChange: (String) -> Unit,
    onSearch: () -> Unit,
    onBookClick: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Katalog Online", style = MaterialTheme.typography.headlineSmall)
        Text("Data dari Open Library (hanya baca, bukan data Room).")
        OutlinedTextField(
            value = state.query,
            onValueChange = onQueryChange,
            label = { Text("Kata kunci buku") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Button(onClick = onSearch, enabled = !state.isLoading) {
            Text("Cari Buku dari Internet")
        }
        if (!state.hasSearched && !state.isLoading && state.errorMessage == null) {
            Text("Tekan Cari untuk mengambil data dari Open Library.")
        }
        if (state.isLoading) {
            CircularProgressIndicator()
            Text("Mengambil data dari server...")
        }
        state.errorMessage?.let { message ->
            Text(message, color = MaterialTheme.colorScheme.error)
            Button(onClick = onSearch) { Text("Coba Lagi") }
        }
        if (state.hasSearched && state.books.isEmpty() && !state.isLoading && state.errorMessage == null) {
            Text("Buku tidak ditemukan. Coba kata kunci lain.")
        }
        if (state.books.isNotEmpty()) {
            Text("Hasil: ${state.books.size} buku")
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(state.books, key = { it.workId }) { book ->
                    OnlineBookRow(book, onBookClick)
                }
            }
        }
    }
}

@Composable
private fun OnlineBookRow(book: OnlineBook, onBookClick: (String) -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (book.coverUrl == null) {
                Box(
                    modifier = Modifier.size(width = 72.dp, height = 96.dp)
                        .background(Color.LightGray),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "Sampul tidak tersedia",
                        fontSize = 10.sp,
                        textAlign = TextAlign.Center,
                        color = Color.DarkGray
                    )
                }
            } else {
                AsyncImage(
                    model = book.coverUrl,
                    contentDescription = "Sampul ${book.title}",
                    placeholder = ColorPainter(Color.LightGray),
                    error = ColorPainter(Color.LightGray),
                    fallback = ColorPainter(Color.LightGray),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.size(width = 72.dp, height = 96.dp)
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(book.title, style = MaterialTheme.typography.titleSmall)
                Text(book.author)
                Text("Tahun: ${book.publishYear ?: "Tidak ada"}")
                Button(onClick = { onBookClick(book.workId) }) {
                    Text("Lihat Detail")
                }
            }
        }
    }
}