package com.example.catatankuliah.ui

import com.example.catatankuliah.data.Catatan

/**
 * Data class yang merepresentasikan State UI untuk Layar Rumah Makan Padang.
 *
 * @property sedangMemuat Status loading saat memuat menu masakan.
 * @property daftar Seluruh daftar menu hidangan yang tersedia.
 * @property namaInput Teks input nama menu masakan.
 * @property deskripsiInput Teks input deskripsi/bumbu hidangan.
 * @property hargaInput Teks input harga hidangan.
 * @property kategoriInput Kategori yang dipilih untuk menu baru (Lauk Utama, Pelengkap, Minuman).
 * @property kategoriFilter Kategori filter aktif ("Semua", "Lauk Utama", "Pelengkap", "Minuman").
 * @property pesan Pesan pemberitahuan atau validasi ke pengguna.
 */
data class CatatanUiState(
    val sedangMemuat: Boolean = true,
    val daftar: List<Catatan> = emptyList(),
    val namaInput: String = "",
    val deskripsiInput: String = "",
    val hargaInput: String = "",
    val kategoriInput: String = "Lauk Utama",
    val kategoriFilter: String = "Semua",
    val pesan: String? = null,
) {
    // Properti kompatibilitas
    val judulInput: String get() = namaInput
    val isiInput: String get() = deskripsiInput

    // Daftar terfilter berdasarkan kategoriFilter aktif
    val daftarTerfilter: List<Catatan>
        get() = if (kategoriFilter == "Semua") {
            daftar
        } else {
            daftar.filter { it.kategori.equals(kategoriFilter, ignoreCase = true) }
        }
}

/**
 * Sealed interface untuk seluruh event interaksi pengguna di RM Padang.
 */
sealed interface CatatanEvent {
    data class NamaBerubah(val nilai: String) : CatatanEvent
    data class DeskripsiBerubah(val nilai: String) : CatatanEvent
    data class HargaBerubah(val nilai: String) : CatatanEvent
    data class KategoriInputBerubah(val nilai: String) : CatatanEvent
    data class KategoriFilterBerubah(val kategori: String) : CatatanEvent
    data object Simpan : CatatanEvent
    data class Hapus(val id: Int) : CatatanEvent

    // Alias kompatibilitas
    data class JudulBerubah(val nilai: String) : CatatanEvent
    data class IsiBerubah(val nilai: String) : CatatanEvent
}
