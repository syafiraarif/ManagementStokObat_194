package com.example.managementstokobat_194.view.route.transaksi

import com.example.managementstokobat_194.R
import com.example.managementstokobat_194.view.route.DestinasiNavigasi

object DestinasiTransaksiEdit : DestinasiNavigasi {

    override val route = "transaksi_edit"
    override val titleRes = R.string.edit_transaksi
    const val ID_TRANSAKSI = "idTransaksi"
    val routeWithArg = "$route/{$ID_TRANSAKSI}"
}
