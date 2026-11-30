package com.example.catatankuliah.data

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * CatatanRepository (MenuPadangRepository) bertindak sebagai sumber data tunggal (Single Source of Truth)
 * untuk mengelola daftar menu masakan Rumah Makan Padang.
 */
class CatatanRepository {
    // Penyimpanan internal daftar menu masakan RM Padang
    private val data = mutableListOf<Catatan>()

    // Penghitung ID otomatis untuk setiap menu baru
    private var idBerikutnya = 1

    // StateFlow internal untuk menampung perubahan data menu
    private val _catatan = MutableStateFlow<List<Catatan>>(emptyList())

    // StateFlow publik yang diobservasi oleh ViewModel
    val catatan: StateFlow<List<Catatan>> = _catatan.asStateFlow()

    init {
        // Mengisi daftar awal menu masakan khas Rumah Makan Padang
        isiMenuAwal()
    }

    private fun isiMenuAwal() {
        val daftarMenuAwal = listOf(
            Catatan(
                id = idBerikutnya++,
                nama = "Rendang Sapi Minang",
                deskripsi = "Daging sapi pilihan olahan 16 rempah khas Payakumbuh dimasak hingga pekat gurih.",
                harga = 25000,
                kategori = "Lauk Utama",
                tingkatPedas = "Pedas Gurih",
            ),
            Catatan(
                id = idBerikutnya++,
                nama = "Ayam Pop Bukittinggi",
                deskripsi = "Ayam kampung empuk khas Bukittinggi disajikan hangat dengan sambal mudo segar.",
                harga = 22000,
                kategori = "Lauk Utama",
                tingkatPedas = "Sedang",
            ),
            Catatan(
                id = idBerikutnya++,
                nama = "Gulai Tunjang / Kikil",
                deskripsi = "Tunjang sapi empuk lembut disiram kuah santan bumbu kuning pekat kaya rempah.",
                harga = 26000,
                kategori = "Lauk Utama",
                tingkatPedas = "Gurih Mantap",
            ),
            Catatan(
                id = idBerikutnya++,
                nama = "Dendeng Balado Batokok",
                deskripsi = "Daging sapi tipis renyah ditokok dan disiram minyak cabai merah segar.",
                harga = 24000,
                kategori = "Lauk Utama",
                tingkatPedas = "Super Pedas",
            ),
            Catatan(
                id = idBerikutnya++,
                nama = "Telur Dadar Bundo",
                deskripsi = "Telur dadar tebal bertekstur kaya daun bawang dan kelapa sangrai renyah.",
                harga = 12000,
                kategori = "Pelengkap",
                tingkatPedas = "Gurih Renyah",
            ),
            Catatan(
                id = idBerikutnya++,
                nama = "Teh Talua (Teh Telur)",
                deskripsi = "Minuman stamina khas Minang racikan teh pekat, kuning telur, dan jeruk nipis.",
                harga = 15000,
                kategori = "Minuman",
                tingkatPedas = "Manis Legi",
            ),
            Catatan(
                id = idBerikutnya++,
                nama = "Es Jeruk Nipis Selasih",
                deskripsi = "Es perasan jeruk nipis murni dengan selasih dingin penyegar sehabis makan santan.",
                harga = 8000,
                kategori = "Minuman",
                tingkatPedas = "Segar Cold",
            ),
        )
        data.addAll(daftarMenuAwal)
    }

    /**
     * Mensimulasikan pemuatan data awal dari database/server.
     */
    suspend fun muatAwal() {
        delay(400) // Jeda simulasi loading
        _catatan.value = data.toList()
    }

    /**
     * Menambahkan menu hidangan baru ke dalam repositori.
     */
    suspend fun tambah(
        nama: String,
        deskripsi: String,
        harga: Int = 15000,
        kategori: String = "Lauk Utama",
        tingkatPedas: String = "Pedas",
    ) {
        delay(250)
        val menuBaru = Catatan(
            id = idBerikutnya++,
            nama = nama,
            deskripsi = deskripsi,
            harga = harga,
            kategori = kategori,
            tingkatPedas = tingkatPedas,
        )
        data.add(0, menuBaru) // Tambahkan ke paling atas
        _catatan.value = data.toList()
    }

    /**
     * Overload kompatibilitas untuk penambahan menu sederhana.
     */
    suspend fun tambah(judul: String, isi: String) {
        tambah(nama = judul, deskripsi = isi, harga = 15000, kategori = "Lauk Utama")
    }

    /**
     * Menghapus menu hidangan dari daftar.
     */
    suspend fun hapus(id: Int) {
        delay(200)
        data.removeAll { it.id == id }
        _catatan.value = data.toList()
    }
}
