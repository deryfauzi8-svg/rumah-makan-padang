package com.example.catatankuliah.ui

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.catatankuliah.data.Catatan
import com.example.catatankuliah.ui.theme.CatatanKuliahTheme
import com.example.catatankuliah.ui.theme.GoldMinangSecondary
import com.example.catatankuliah.ui.theme.RedMinangPrimary
import java.util.Locale

/**
 * CatatanScreen (Layar RM Padang) adalah Composable tingkat layar utama
 * yang menghubungkan state dari [CatatanViewModel] ke [CatatanContent].
 */
@Composable
fun CatatanScreen(viewModel: CatatanViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    CatatanContent(state = state, onEvent = viewModel::onEvent)
}

/**
 * CatatanContent menampilkan antarmuka lengkap Rumah Makan Padang.
 */
@Composable
fun CatatanContent(
    state: CatatanUiState,
    onEvent: (CatatanEvent) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        // 1. Header Banner Rumah Makan Padang
        HeaderBannerPadang()

        // 2. Form Tambah Menu Masakan Baru
        FormTambahMenu(state = state, onEvent = onEvent)

        // 3. Pesan Notifikasi Status / Validasi
        PesanNotifikasi(pesan = state.pesan)

        // 4. Baris Filter Kategori Menu
        FilterKategoriMenu(
            kategoriTerpilih = state.kategoriFilter,
            onKategoriSelected = { onEvent(CatatanEvent.KategoriFilterBerubah(it)) },
        )

        // 5. Daftar Hidangan Masakan Padang
        DaftarMenuPadang(state = state, onEvent = onEvent)
    }
}

/**
 * Header Banner Khas Rumah Makan Padang Minangkabau.
 */
@Composable
private fun HeaderBannerPadang() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = RedMinangPrimary,
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "🌶️ RM SELERA MINANG 🌶️",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                ),
                color = GoldMinangSecondary,
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Authentic Padang Cuisine — Rancak Bana!",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimary,
            )
            Text(
                text = "Sedia Rendang, Ayam Pop, Gulai Tunjang, Teh Talua & Berbagai Lauk Minang",
                style = MaterialTheme.typography.bodySmall,
                color = GoldMinangSecondary.copy(alpha = 0.9f),
            )
        }
    }
}

/**
 * Form Komposable untuk memasukkan menu hidangan masakan baru.
 */
@Composable
private fun FormTambahMenu(
    state: CatatanUiState,
    onEvent: (CatatanEvent) -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                text = "➕ Tambah Hidangan Menu Baru",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = RedMinangPrimary,
            )

            // Input Nama Menu
            OutlinedTextField(
                value = state.namaInput,
                onValueChange = { onEvent(CatatanEvent.NamaBerubah(it)) },
                label = { Text("Nama Hidangan (misal: Gulai Kakap)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
            )

            // Input Harga
            OutlinedTextField(
                value = state.hargaInput,
                onValueChange = { onEvent(CatatanEvent.HargaBerubah(it)) },
                label = { Text("Harga per Porsi (Rp)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            )

            // Input Deskripsi & Bumbu Rempah
            OutlinedTextField(
                value = state.deskripsiInput,
                onValueChange = { onEvent(CatatanEvent.DeskripsiBerubah(it)) },
                label = { Text("Deskripsi Rempah & Bahan") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 2,
            )

            // Pilihan Kategori Menu
            Text(
                text = "Pilih Kategori:",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                listOf("Lauk Utama", "Pelengkap", "Minuman").forEach { kat ->
                    val selected = state.kategoriInput == kat
                    FilterChip(
                        selected = selected,
                        onClick = { onEvent(CatatanEvent.KategoriInputBerubah(kat)) },
                        label = { Text(kat) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = RedMinangPrimary,
                            selectedLabelColor = GoldMinangSecondary,
                        ),
                    )
                }
            }

            // Tombol Simpan Menu
            Button(
                onClick = { onEvent(CatatanEvent.Simpan) },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = RedMinangPrimary,
                    contentColor = GoldMinangSecondary,
                ),
                shape = RoundedCornerShape(8.dp),
            ) {
                Text(
                    text = "Simpan ke Daftar Menu",
                    fontWeight = FontWeight.Bold,
                )
            }
        }
    }
}

/**
 * Menampilkan pesan notifikasi sukse/error jika ada.
 */
@Composable
private fun PesanNotifikasi(pesan: String?) {
    pesan?.let { text ->
        val isError = text.contains("kosong", ignoreCase = true)
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = if (isError) {
                    MaterialTheme.colorScheme.errorContainer
                } else {
                    GoldMinangSecondary.copy(alpha = 0.2f)
                },
            ),
        ) {
            Text(
                text = text,
                modifier = Modifier.padding(12.dp),
                color = if (isError) {
                    MaterialTheme.colorScheme.onErrorContainer
                } else {
                    RedMinangPrimary
                },
                fontWeight = FontWeight.SemiBold,
            )
        }
    }
}

/**
 * Filter Chip Kategori Menu (Semua, Lauk Utama, Pelengkap, Minuman).
 */
@Composable
private fun FilterKategoriMenu(
    kategoriTerpilih: String,
    onKategoriSelected: (String) -> Unit,
) {
    Column {
        Text(
            text = "📋 Daftar Menu Masakan",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = RedMinangPrimary,
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            listOf("Semua", "Lauk Utama", "Pelengkap", "Minuman").forEach { kategori ->
                val isSelected = kategoriTerpilih == kategori
                FilterChip(
                    selected = isSelected,
                    onClick = { onKategoriSelected(kategori) },
                    label = { Text(kategori) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = RedMinangPrimary,
                        selectedLabelColor = GoldMinangSecondary,
                    ),
                )
            }
        }
    }
}

/**
 * Composable untuk menampilkan daftar menu hidangan Padang.
 */
@Composable
private fun DaftarMenuPadang(
    state: CatatanUiState,
    onEvent: (CatatanEvent) -> Unit,
) {
    val items = state.daftarTerfilter

    when {
        state.sedangMemuat -> {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                contentAlignment = Alignment.Center,
            ) {
                CircularProgressIndicator(color = RedMinangPrimary)
            }
        }

        items.isEmpty() -> {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                ),
            ) {
                Text(
                    text = "Belum ada menu masakan pada kategori ini.",
                    modifier = Modifier.padding(20.dp),
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
        }

        else -> {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items.forEach { menu ->
                    ItemMenuCard(menu = menu, onDelete = { onEvent(CatatanEvent.Hapus(menu.id)) })
                }
            }
        }
    }
}

/**
 * Card tunggal untuk menampilkan item menu masakan Padang.
 */
@Composable
private fun ItemMenuCard(
    menu: Catatan,
    onDelete: () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
        ),
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                // Nama Menu
                Text(
                    text = menu.nama,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = RedMinangPrimary,
                    modifier = Modifier.weight(1f),
                )

                // Badge Harga
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = GoldMinangSecondary,
                ) {
                    Text(
                        text = "Rp ${String.format(Locale.GERMANY, "%,d", menu.harga)}",
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = RedMinangPrimary,
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Badges Kategori & Kepedasan
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    shape = RoundedCornerShape(4.dp),
                    color = RedMinangPrimary.copy(alpha = 0.1f),
                ) {
                    Text(
                        text = menu.kategori,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = RedMinangPrimary,
                    )
                }
                Surface(
                    shape = RoundedCornerShape(4.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer,
                ) {
                    Text(
                        text = "🌶️ ${menu.tingkatPedas}",
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        style = MaterialTheme.typography.labelSmall,
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Deskripsi Hidangan
            Text(
                text = menu.deskripsi,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Tombol Hapus Menu
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
            ) {
                TextButton(onClick = onDelete) {
                    Text(
                        text = "🗑️ Hapus Menu",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.labelMedium,
                    )
                }
            }
        }
    }
}

/**
 * Preview Layar RM Padang State Normal.
 */
@Preview(showBackground = true, name = "RM Padang Menu Preview")
@Composable
private fun PadangMenuPreview() {
    CatatanKuliahTheme {
        CatatanContent(
            state = CatatanUiState(
                sedangMemuat = false,
                daftar = listOf(
                    Catatan(1, "Rendang Sapi Minang", "Daging sapi pilihan olahan 16 rempah khas Payakumbuh.", 25000, "Lauk Utama", "Pedas Gurih"),
                    Catatan(2, "Ayam Pop Bukittinggi", "Ayam kampung empuk dengan sambal mudo hangat.", 22000, "Lauk Utama", "Sedang"),
                    Catatan(3, "Teh Talua", "Minuman stamina khas Minang racikan teh pekat dan kuning telur.", 15000, "Minuman", "Manis Legi"),
                ),
            ),
            onEvent = {},
        )
    }
}
