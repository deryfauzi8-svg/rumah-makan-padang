package com.example.catatankuliah.data

import java.util.Locale

/**
 * Data class yang merepresentasikan entitas sebuah Menu Masakan Rumah Makan Padang.
 *
 * @property id Nomor identifikasi unik untuk setiap menu masakan.
 * @property nama Nama hidangan khas Padang (misal: Rendang Daging, Ayam Pop).
 * @property deskripsi Deskripsi bahan, bumbu khas, atau rasa hidangan.
 * @property harga Harga per porsi dalam Rupiah.
 * @property kategori Kategori hidangan (Lauk Utama, Pelengkap, Minuman).
 * @property tingkatPedas Tingkat kepedasan hidangan.
 */
data class Catatan(
    val id: Int,
    val nama: String,
    val deskripsi: String,
    val harga: Int = 0,
    val kategori: String = "Lauk Utama",
    val tingkatPedas: String = "Pedas",
) {
    // Properti kompatibilitas untuk kemudahan integrasi UI
    val judul: String get() = nama
    val isi: String get() = if (harga > 0) "Rp ${String.format(Locale.GERMANY, "%,d", harga)} • $deskripsi" else deskripsi
}
