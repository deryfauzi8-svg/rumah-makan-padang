package com.example.catatankuliah.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.catatankuliah.data.CatatanRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * CatatanViewModel bertindak sebagai pengelola logika bisnis dan state layar Rumah Makan Padang.
 */
class CatatanViewModel : ViewModel() {
    // Instance repository untuk mengakses data menu masakan Padang
    private val repository = CatatanRepository()

    // MutableStateFlow internal untuk memutakhirkan state UI secara reaktif
    private val _uiState = MutableStateFlow(CatatanUiState())

    // StateFlow publik read-only yang diobservasi oleh Composable UI
    val uiState: StateFlow<CatatanUiState> = _uiState.asStateFlow()

    init {
        // Blok init berjalan saat ViewModel pertama kali dibuat.
        // Memuat data awal dan mendengarkan perubahan pada Flow repository.
        viewModelScope.launch {
            repository.muatAwal()
            repository.catatan.collect { daftar ->
                _uiState.update {
                    it.copy(daftar = daftar, sedangMemuat = false)
                }
            }
        }
    }

    /**
     * Fungsi utama penerima event (intent) dari UI RM Padang.
     */
    fun onEvent(event: CatatanEvent) {
        when (event) {
            is CatatanEvent.NamaBerubah ->
                _uiState.update { it.copy(namaInput = event.nilai, pesan = null) }

            is CatatanEvent.JudulBerubah ->
                _uiState.update { it.copy(namaInput = event.nilai, pesan = null) }

            is CatatanEvent.DeskripsiBerubah ->
                _uiState.update { it.copy(deskripsiInput = event.nilai, pesan = null) }

            is CatatanEvent.IsiBerubah ->
                _uiState.update { it.copy(deskripsiInput = event.nilai, pesan = null) }

            is CatatanEvent.HargaBerubah ->
                _uiState.update { it.copy(hargaInput = event.nilai, pesan = null) }

            is CatatanEvent.KategoriInputBerubah ->
                _uiState.update { it.copy(kategoriInput = event.nilai, pesan = null) }

            is CatatanEvent.KategoriFilterBerubah ->
                _uiState.update { it.copy(kategoriFilter = event.kategori) }

            CatatanEvent.Simpan -> simpan()
            is CatatanEvent.Hapus -> hapus(event.id)
        }
    }

    /**
     * Memvalidasi input dan menyimpan menu masakan baru ke dalam repository.
     */
    private fun simpan() {
        val state = _uiState.value
        val namaInput = state.namaInput
        val deskripsiInput = state.deskripsiInput
        val hargaInput = state.hargaInput
        val kategoriInput = state.kategoriInput

        // Validasi: Nama menu tidak boleh kosong
        if (namaInput.isBlank()) {
            _uiState.update { it.copy(pesan = "Nama menu masakan tidak boleh kosong!") }
            return
        }

        val nama = namaInput.trim()
        val deskripsi = deskripsiInput.trim().ifEmpty { "Hidangan khas olahan rempah Minang pilihan." }
        val harga = hargaInput.toIntOrNull() ?: 20000

        viewModelScope.launch {
            repository.tambah(
                nama = nama,
                deskripsi = deskripsi,
                harga = harga,
                kategori = kategoriInput,
                tingkatPedas = "Pedas",
            )
            // Reset input field setelah berhasil menyimpan dan tampilkan pesan sukses
            _uiState.update {
                it.copy(
                    namaInput = "",
                    deskripsiInput = "",
                    hargaInput = "",
                    pesan = "Menu '$nama' berhasil ditambahkan ke daftar!",
                )
            }
        }
    }

    /**
     * Menghapus menu dari repository berdasarkan ID.
     */
    private fun hapus(id: Int) {
        viewModelScope.launch {
            repository.hapus(id)
            _uiState.update { it.copy(pesan = "Menu berhasil dihapus") }
        }
    }
}
