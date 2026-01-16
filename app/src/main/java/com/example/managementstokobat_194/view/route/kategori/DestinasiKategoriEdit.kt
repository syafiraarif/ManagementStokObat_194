package com.example.managementstokobat_194.view.route.kategori

import com.example.managementstokobat_194.R
import com.example.managementstokobat_194.view.route.DestinasiNavigasi

object DestinasiKategoriEdit : DestinasiNavigasi {
    override val route = "kategori_edit"
    override val titleRes = R.string.edit_kategori
    const val ID_KATEGORI = "idKategori"
    val routeWithArg = "$route/{$ID_KATEGORI}"
}
