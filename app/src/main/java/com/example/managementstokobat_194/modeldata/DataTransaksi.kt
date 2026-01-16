package com.example.managementstokobat_194.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class DataTransaksi(
    val transaksi_id: Int,
    val obat_id: Int,
    val nama_obat: String,
    val jumlah: Int,
    val tgl_transaksi: String,
    val jenis_transaksi: String,
    val keterangan: String?,
    val user_id: Int,
    val nama: String
)

data class DetailTransaksi(
    val obat_id: Int = 0,
    val jumlah: String = "",
    val jenis_transaksi: String = "",
    val keterangan: String = "",
    val user_id: Int = 0
)

data class UIStateTransaksi(
    val detailTransaksi: DetailTransaksi = DetailTransaksi(),
    val isEntryValid: Boolean = false
)

@Serializable
data class RequestTransaksi(
    val obat_id: Int,
    val jumlah: Int,
    val jenis_transaksi: String,
    val keterangan: String?,
    val user_id: Int
)

@Serializable
data class RequestUpdateTransaksi(
    val transaksi_id: Int,
    val obat_id: Int,
    val jumlah: Int,
    val jenis_transaksi: String,
    val keterangan: String?,
    val user_id: Int
)

data class UIStateEditTransaksi(
    val transaksiId: Int = 0,
    val detail: DetailTransaksi = DetailTransaksi(),
    val isValid: Boolean = false
)
