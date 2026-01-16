package com.example.managementstokobat_194.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class DataKategori(
    val kategori_id: Int,
    val nama_kategori: String,
    val deskripsi: String?
)

data class DetailKategori(
    val kategori_id: Int = 0,
    val nama_kategori: String = "",
    val deskripsi: String = ""
)

data class UIStateKategori(
    val detailKategori: DetailKategori = DetailKategori(),
    val isEntryValid: Boolean = false
)

fun DetailKategori.toDataKategori(): DataKategori = DataKategori(
    kategori_id = kategori_id,
    nama_kategori = nama_kategori,
    deskripsi = deskripsi
)

fun DataKategori.toDetailKategori(): DetailKategori = DetailKategori(
    kategori_id = kategori_id,
    nama_kategori = nama_kategori,
    deskripsi = deskripsi ?: "Tidak ada deskripsi"
)

fun DataKategori.toUIStateKategori(isEntryValid: Boolean = false): UIStateKategori =
    UIStateKategori(
        detailKategori = this.toDetailKategori(),
        isEntryValid = isEntryValid
    )
