    package com.example.managementstokobat_194.view.uicontroller.transaksi

    import android.util.Log
    import androidx.compose.foundation.layout.*
    import androidx.compose.foundation.rememberScrollState
    import androidx.compose.foundation.shape.RoundedCornerShape
    import androidx.compose.foundation.text.KeyboardOptions
    import androidx.compose.foundation.verticalScroll
    import androidx.compose.material3.*
    import androidx.compose.runtime.Composable
    import androidx.compose.runtime.LaunchedEffect
    import androidx.compose.runtime.getValue
    import androidx.compose.runtime.mutableStateOf
    import androidx.compose.runtime.remember
    import androidx.compose.runtime.rememberCoroutineScope
    import androidx.compose.runtime.setValue
    import androidx.compose.ui.Modifier
    import androidx.compose.ui.graphics.Color
    import androidx.compose.ui.input.nestedscroll.nestedScroll
    import androidx.compose.ui.res.colorResource
    import androidx.compose.ui.res.dimensionResource
    import androidx.compose.ui.res.stringResource
    import androidx.compose.ui.text.font.FontWeight
    import androidx.compose.ui.text.input.KeyboardType
    import androidx.compose.ui.unit.dp
    import androidx.lifecycle.viewmodel.compose.viewModel
    import com.example.managementstokobat_194.R
    import com.example.managementstokobat_194.modeldata.DataObat
    import com.example.managementstokobat_194.modeldata.DetailTransaksi
    import com.example.managementstokobat_194.modeldata.UIStateTransaksi
    import com.example.managementstokobat_194.utils.UserSession
    import com.example.managementstokobat_194.viewmodel.transaksi.TransaksiEntryViewModel
    import com.example.managementstokobat_194.viewmodel.provider.PenyediaViewModel
    import com.example.managementstokobat_194.view.route.transaksi.DestinasiTransaksiEntry
    import com.example.managementstokobat_194.view.uicontroller.AppTopBar
    import com.example.managementstokobat_194.viewmodel.obat.ObatHomeViewModel
    import com.example.managementstokobat_194.viewmodel.obat.StatusUiObat
    import kotlinx.coroutines.launch
    import androidx.navigation.NavHostController

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun HalamanEntryTransaksi(
        navController: NavHostController,
        navigateBack: () -> Unit,
        modifier: Modifier = Modifier,
        viewModel: TransaksiEntryViewModel = viewModel(factory = PenyediaViewModel.Factory),
        obatViewModel: ObatHomeViewModel = viewModel(factory = PenyediaViewModel.Factory)
    ) {
        val scope = rememberCoroutineScope()
        val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
        var showConfirm by remember { mutableStateOf(false) }
        val statusObat = obatViewModel.listObat
        var showError by remember { mutableStateOf(false) }
        var errorMessage by remember { mutableStateOf("") }

        val daftarObat = when (statusObat) {
            is StatusUiObat.Success -> statusObat.obat
            else -> emptyList()
        }

        LaunchedEffect(Unit) {
            Log.d("SESSION_TEST", UserSession.currentUser.toString())
        }

        LaunchedEffect(true) {
            val userId = UserSession.currentUser?.user_id ?: 0
            if (userId > 0 && viewModel.uiState.detailTransaksi.user_id == 0) {
                viewModel.updateUiState(
                    viewModel.uiState.detailTransaksi.copy(user_id = userId)
                )
            }
        }

        Scaffold(
            modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
            topBar = {
                AppTopBar(
                    title = DestinasiTransaksiEntry.titleRes,
                    canNavigateBack = true,
                    navigateUp = navigateBack,
                    scrollBehavior = scrollBehavior
                )
            }
        ) { innerPadding ->
            EntryTransaksiBody(
                uiStateTransaksi = viewModel.uiState,
                daftarObat = daftarObat,
                onValueChange = viewModel::updateUiState,
                onSaveClick = {
                    Log.d("TRANS_DEBUG", "BUTTON SIMPAN DIKLIK")
                    scope.launch {
                        val result = viewModel.tambahTransaksi()
                        if (result.first) {
                            showConfirm = true
                        } else {
                            errorMessage = result.second
                            showError = true
                        }

                    }
                }
,
                modifier = Modifier
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .fillMaxWidth()
            )

            if (showConfirm) {
                AlertDialog(
                    onDismissRequest = {},
                    containerColor = MaterialTheme.colorScheme.surface,
                    title = {
                        Text(
                            text = "Berhasil",
                            color = MaterialTheme.colorScheme.primary,
                            style = MaterialTheme.typography.titleLarge
                        )
                    },
                    text = {
                        Text(
                            text = "Data transaksi berhasil ditambahkan.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    },
                    confirmButton = {
                        Button(
                            onClick = {
                                showConfirm = false

                                // 🔥 KIRIM SINYAL REFRESH KE RIWAYAT
                                navController.previousBackStackEntry
                                    ?.savedStateHandle
                                    ?.set("refreshTransaksi", true)

                                navigateBack()
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = colorResource(R.color.teal_primary)
                            )
                        ) {
                            Text("OK", color = colorResource(R.color.white))
                        }
                    }
                )
            }

            if (showError) {
                AlertDialog(
                    onDismissRequest = { showError = false },
                    title = {
                        Text(
                            text = "Gagal",
                            color = Color.Red
                        )
                    },
                    text = {
                        Text(errorMessage)
                    },
                    confirmButton = {
                        Button(
                            onClick = { showError = false },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.Red
                            )
                        ) {
                            Text("OK", color = Color.White)
                        }
                    }
                )
            }
        }
    }

    @Composable
    fun EntryTransaksiBody(
        uiStateTransaksi: UIStateTransaksi,
        onValueChange: (DetailTransaksi) -> Unit,
        onSaveClick: () -> Unit,
        daftarObat: List<DataObat>,
        modifier: Modifier = Modifier
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_large)),
            modifier = modifier.padding(dimensionResource(R.dimen.padding_medium))
        ) {

            DropdownObat(
                daftarObat = daftarObat,
                selectedId = uiStateTransaksi.detailTransaksi.obat_id,
                onSelected = {
                    onValueChange(
                        uiStateTransaksi.detailTransaksi.copy(
                            obat_id = it.obat_id
                        )
                    )
                }
            )

            OutlinedTextField(
                value = uiStateTransaksi.detailTransaksi.jumlah,
                onValueChange = {
                    if (it.all { c -> c.isDigit() }) {
                        onValueChange(
                            uiStateTransaksi.detailTransaksi.copy(jumlah = it)
                        )
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                label = { Text(stringResource(R.string.jumlah)) },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = colorResource(R.color.teal_primary),
                    unfocusedBorderColor = colorResource(R.color.text_secondary)
                )
            )

            DropdownJenis(
                selected = uiStateTransaksi.detailTransaksi.jenis_transaksi,
                onSelected = {
                    onValueChange(
                        uiStateTransaksi.detailTransaksi.copy(
                            jenis_transaksi = it
                        )
                    )
                }
            )

            OutlinedTextField(
                value = uiStateTransaksi.detailTransaksi.keterangan,
                onValueChange = {
                    onValueChange(
                        uiStateTransaksi.detailTransaksi.copy(keterangan = it)
                    )
                },
                label = { Text(stringResource(R.string.keterangan)) },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = colorResource(R.color.teal_primary),
                    unfocusedBorderColor = colorResource(R.color.text_secondary)
                )
            )

            Button(
                onClick = onSaveClick,
                enabled = uiStateTransaksi.isEntryValid,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.teal_primary),
                    disabledContainerColor = colorResource(R.color.teal_light)
                )
            ) {
                Text(
                    text = stringResource(R.string.btn_simpan),
                    color = colorResource(R.color.white),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }


        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun DropdownObat(
        daftarObat: List<DataObat>,
        selectedId: Int,
        onSelected: (DataObat) -> Unit
    ) {
        var expanded by remember { mutableStateOf(false) }
        val selectedObat = daftarObat.find { it.obat_id == selectedId }

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                readOnly = true,
                value = selectedObat?.nama_obat ?: "Pilih Obat",
                onValueChange = {},
                label = { Text("Obat") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor()
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                daftarObat.forEach { obat ->
                    DropdownMenuItem(
                        text = { Text(obat.nama_obat) },
                        onClick = {
                            onSelected(obat)
                            expanded = false
                        }
                    )
                }
            }
        }
    }


    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun DropdownJenis(
        selected: String,
        onSelected: (String) -> Unit
    ) {
        var expanded by remember { mutableStateOf(false) }
        val list = listOf("MASUK", "KELUAR")

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                readOnly = true,
                value = selected.ifBlank { "Pilih Jenis Transaksi" },
                onValueChange = {},
                label = { Text("Jenis Transaksi") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor()
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                list.forEach {
                    DropdownMenuItem(
                        text = { Text(it) },
                        onClick = {
                            onSelected(it)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
