package com.example.managementstokobat_194.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class DataObat(
    val obat_id: Int,
    val nama_obat: String,
    val kategori_id: Int,
    val nama_kategori: String,
    val satuan: String,
    val stok: Int,
    val tgl_kadaluarsa: String?,
    val deskripsi: String?
)

data class DetailObat(
    val obat_id: Int = 0,
    val nama_obat: String = "",
    val kategori_id: Int = 0,
    val satuan: String = "",
    val stok: String = "",
    val tgl_kadaluarsa: String = "",
    val deskripsi: String = ""
)

data class UIStateObat(
    val detailObat: DetailObat = DetailObat(),
    val isEntryValid: Boolean = false
)

fun DetailObat.toDataObat(): DataObat = DataObat(
    obat_id = obat_id,
    nama_obat = nama_obat,
    kategori_id = kategori_id,
    nama_kategori = "",
    satuan = satuan,
    stok = stok.toIntOrNull() ?: 0,
    tgl_kadaluarsa = tgl_kadaluarsa,
    deskripsi = deskripsi
)

fun DataObat.toUIStateObat(isEntryValid: Boolean = false): UIStateObat =
    UIStateObat(
        detailObat = this.toDetailObat(),
        isEntryValid = isEntryValid
    )

fun DataObat.toDetailObat(): DetailObat = DetailObat(
    obat_id = obat_id,
    nama_obat = nama_obat,
    kategori_id = kategori_id,
    satuan = satuan,
    stok = stok.toString(),
    tgl_kadaluarsa = tgl_kadaluarsa ?: "",
    deskripsi = deskripsi ?: ""
)
