package com.example.managementstokobat_194.view.uicontroller.transaksi

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.managementstokobat_194.R
import com.example.managementstokobat_194.modeldata.DataTransaksi
import com.example.managementstokobat_194.viewmodel.transaksi.StatusUiTransaksi
import com.example.managementstokobat_194.viewmodel.transaksi.TransaksiRiwayatViewModel
import com.example.managementstokobat_194.viewmodel.provider.PenyediaViewModel
import com.example.managementstokobat_194.view.route.transaksi.DestinasiTransaksiRiwayat
import com.example.managementstokobat_194.view.uicontroller.AppTopBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Menu
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanHomeTransaksi(
    navController: NavHostController,
    navigateToEntryTransaksi: () -> Unit,
    navigateToEditTransaksi: (DataTransaksi) -> Unit,
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: TransaksiRiwayatViewModel =
        viewModel(factory = PenyediaViewModel.Factory)
) {
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()

    var tanggal by remember { mutableStateOf("") }
    var obat by remember { mutableStateOf("") }
    var jenis by remember { mutableStateOf("") }

    var showFilter by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }
    var selectedTransaksi by remember { mutableStateOf<DataTransaksi?>(null) }

    val shouldRefresh =
        navController.currentBackStackEntry
            ?.savedStateHandle
            ?.getStateFlow("refreshTransaksi", false)
            ?.collectAsState()

    LaunchedEffect(shouldRefresh?.value) {
        if (shouldRefresh?.value == true) {
            viewModel.loadTransaksi() // ⬅️ RELOAD DATA
            navController.currentBackStackEntry
                ?.savedStateHandle
                ?.remove<Boolean>("refreshTransaksi")
        }
    }

    Scaffold(
        modifier = modifier
            .nestedScroll(scrollBehavior.nestedScrollConnection)
            .fillMaxSize(),
        topBar = {
            AppTopBar(
                title = DestinasiTransaksiRiwayat.titleRes,
                canNavigateBack = true,
                navigateUp = navigateBack,
                scrollBehavior = scrollBehavior
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = navigateToEntryTransaksi,
                containerColor = colorResource(R.color.teal_primary)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = null,
                    tint = colorResource(R.color.white) // ⬅️ FIX
                )
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {

            // 🔹 FILTER BUTTON
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                horizontalArrangement = Arrangement.End
            ) {
                OutlinedButton(
                    onClick = { showFilter = true },
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = colorResource(R.color.teal_primary)
                    )
                ) {
                    Icon(Icons.Default.Menu, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text("Filter")
                }
            }


            // 🔹 LIST TRANSAKSI
            when (val state = viewModel.listTransaksi) {
                is StatusUiTransaksi.Loading -> LoadingTransaksiScreen()
                is StatusUiTransaksi.Error ->
                    ErrorTransaksiScreen(viewModel::loadTransaksi)

                is StatusUiTransaksi.Success ->
                    DaftarTransaksi(
                        transaksi = state.transaksi,
                        onEdit = navigateToEditTransaksi,
                        onDelete = {
                            selectedTransaksi = it
                            showDeleteDialog = true
                        },
                        modifier = Modifier.weight(1f)
                    )
            }
        }

        // 🔹 FILTER SHEET
        if (showFilter) {
            ModalBottomSheet(onDismissRequest = { showFilter = false }) {
                FilterTransaksiSheet(
                    tanggal = tanggal,
                    onTanggalChange = { tanggal = it },
                    jenis = jenis,
                    onJenisChange = { jenis = it },
                    obat = obat,
                    onObatChange = { obat = it },
                    onFilter = {
                        viewModel.filterTransaksi(
                            tanggal.ifEmpty { null },
                            jenis.ifEmpty { null },
                            obat.ifEmpty { null }
                        )
                        showFilter = false
                    },
                    onReset = {
                        tanggal = ""
                        jenis = ""
                        obat = ""
                        viewModel.loadTransaksi()
                        showFilter = false
                    }
                )
            }
        }

        // 🔥 POPUP DELETE (INI TEMPAT YANG BENAR)
        DialogHapusTransaksi(
            show = showDeleteDialog,
            transaksi = selectedTransaksi,
            onConfirm = {
                selectedTransaksi?.let {
                    viewModel.deleteTransaksi(
                        id = it.transaksi_id,
                        onSuccess = {
                            showDeleteDialog = false
                        },
                        onError = {
                            showDeleteDialog = false
                        }
                    )

                }
                showDeleteDialog = false
            },
            onDismiss = { showDeleteDialog = false }
        )
    }
}

//@Composable
//fun HomeTransaksiBody(
//    statusUiTransaksi: StatusUiTransaksi,
//    retryAction: () -> Unit,
//    modifier: Modifier = Modifier
//) {
//
//    Column(
//        modifier = modifier.padding(dimensionResource(R.dimen.padding_medium)),
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        when (statusUiTransaksi) {
//            is StatusUiTransaksi.Loading -> LoadingTransaksiScreen()
//            is StatusUiTransaksi.Success ->
//                DaftarTransaksi(statusUiTransaksi.transaksi)
//            is StatusUiTransaksi.Error ->
//                ErrorTransaksiScreen(retryAction)
//        }
//    }
//}

@Composable
fun LoadingTransaksiScreen() {
    Image(
        modifier = Modifier.size(200.dp),
        painter = painterResource(R.drawable.loading_img),
        contentDescription = stringResource(R.string.loading)
    )
}

@Composable
fun ErrorTransaksiScreen(retryAction: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(stringResource(R.string.gagal), color = colorResource(R.color.error))
        Button(onClick = retryAction) {
            Text(stringResource(R.string.retry))
        }
    }
}

@Composable
fun DaftarTransaksi(
    transaksi: List<DataTransaksi>,
    onEdit: (DataTransaksi) -> Unit,
    onDelete: (DataTransaksi) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(
            bottom = dimensionResource(R.dimen.padding_large)
        )
    ) {
        items(transaksi, key = { it.transaksi_id }) { item ->

            val isMasuk = item.jenis_transaksi == "MASUK"

            val cardColor = if (isMasuk)
                colorResource(R.color.teal_light)
            else
                colorResource(R.color.red_light)

            val icon = if (isMasuk)
                Icons.Filled.ArrowDownward
            else
                Icons.Filled.ArrowUpward

            val iconTint = if (isMasuk)
                colorResource(R.color.teal_primary)
            else
                colorResource(R.color.red_dark)

            Card(
                modifier = Modifier
                    .padding(dimensionResource(R.dimen.padding_medium))
                    .fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 6.dp
                ),
                colors = CardDefaults.cardColors(
                    containerColor = cardColor
                )
            ) {
                Column(
                    modifier = Modifier
                        .padding(dimensionResource(R.dimen.padding_large)),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {

                    // 🔹 HEADER
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        // KIRI: ICON + NAMA OBAT
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = icon,
                                contentDescription = null,
                                tint = iconTint
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = item.nama_obat,
                                style = MaterialTheme.typography.titleMedium
                            )
                        }

                        // KANAN: EDIT & DELETE
                        Row {
                            IconButton(
                                onClick = { onEdit(item) }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Edit,
                                    contentDescription = "Edit",
                                    tint = colorResource(R.color.teal_primary)
                                )
                            }

                            IconButton(
                                onClick = { onDelete(item) }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Delete",
                                    tint = colorResource(R.color.red_dark)
                                )
                            }
                        }
                    }


                    Divider(
                        color = iconTint.copy(alpha = 0.5f)
                    )

                    // 🔹 DETAIL
                    Text("Jenis Transaksi : ${item.jenis_transaksi}")
                    Text("Jumlah : ${item.jumlah}")
                    Text("Tanggal : ${item.tgl_transaksi}")
                    Text("Keterangan : ${item.keterangan ?: "-"}")
                    Text(
                        text = "Dicatat oleh : ${item.nama}",
                        style = MaterialTheme.typography.bodySmall,
                        color = iconTint
                    )
                }
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterTransaksiSheet(
    tanggal: String,
    onTanggalChange: (String) -> Unit,
    jenis: String,
    onJenisChange: (String) -> Unit,
    obat: String,
    onObatChange: (String) -> Unit,
    onFilter: () -> Unit,
    onReset: () -> Unit
) {
    val listJenis = listOf("MASUK", "KELUAR")
    var expanded by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {

        Text(
            "Filter Transaksi",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(Modifier.height(12.dp))

        // 📅 TANGGAL (KALENDER)
        OutlinedTextField(
            value = tanggal,
            onValueChange = {},
            readOnly = true,
            label = { Text("Tanggal") },
            modifier = Modifier.fillMaxWidth(),
            trailingIcon = {
                IconButton(onClick = { showDatePicker = true }) {
                    Icon(
                        imageVector = Icons.Default.CalendarMonth,
                        contentDescription = null,
                        tint = colorResource(R.color.teal_primary)
                    )
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = colorResource(R.color.teal_primary),
                focusedLabelColor = colorResource(R.color.teal_primary),
                cursorColor = colorResource(R.color.teal_primary)
            )
        )


        if (showDatePicker) {
            val datePickerState = rememberDatePickerState()
            DatePickerDialog(
                onDismissRequest = { showDatePicker = false },
                confirmButton = {
                    TextButton(onClick = {
                        val millis = datePickerState.selectedDateMillis
                        if (millis != null) {
                            val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                            val formattedDate = formatter.format(Date(millis))
                            onTanggalChange(formattedDate)
                        }

                        showDatePicker = false
                    }) { Text("OK") }
                }
            ) {
                DatePicker(state = datePickerState)
            }
        }

        Spacer(Modifier.height(8.dp))

        // 🔽 JENIS
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                value = jenis,
                onValueChange = {},
                readOnly = true,
                label = { Text("Jenis Transaksi") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded)
                },
                modifier = Modifier.menuAnchor().fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = colorResource(R.color.teal_primary),
                    focusedLabelColor = colorResource(R.color.teal_primary),
                    cursorColor = colorResource(R.color.teal_primary)
                )
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                listJenis.forEach {
                    DropdownMenuItem(
                        text = { Text(it) },
                        onClick = {
                            onJenisChange(it)
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(Modifier.height(8.dp))

        // 💊 NAMA OBAT
        OutlinedTextField(
            value = obat,
            onValueChange = onObatChange,
            label = { Text("Nama Obat") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = colorResource(R.color.teal_primary),
                focusedLabelColor = colorResource(R.color.teal_primary),
                cursorColor = colorResource(R.color.teal_primary)
            )
        )

        Spacer(Modifier.height(16.dp))

        // 🔘 BUTTON (HIJAU & PUTIH)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = onFilter,
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.teal_primary)
                )
            ) {
                Text("Filter")
            }

            OutlinedButton(
                onClick = onReset,
                modifier = Modifier.weight(1f)
            ) {
                Text("Reset")
            }
        }
    }
}

@Composable
fun DialogHapusTransaksi(
    show: Boolean,
    transaksi: DataTransaksi?,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    if (!show || transaksi == null) return

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Hapus Transaksi") },
        text = {
            Text(
                "Apakah kamu yakin ingin menghapus transaksi ini?\n\n" +
                        "⚠ Stok obat akan dikembalikan secara otomatis."
            )
        },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text("Hapus", color = colorResource(R.color.red_dark))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Batal")
            }
        }
    )
}


