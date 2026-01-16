package com.example.managementstokobat_194.view.route.obat

import com.example.managementstokobat_194.R
import com.example.managementstokobat_194.view.route.DestinasiNavigasi

object DestinasiObatDetail : DestinasiNavigasi {
    override val route = "obat_detail"
    override val titleRes = R.string.detail_obat
    const val itemIdArg = "idObat"
    val routeWithArg = "$route/{$itemIdArg}"
}

