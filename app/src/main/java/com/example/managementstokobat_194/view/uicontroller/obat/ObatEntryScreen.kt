package com.example.managementstokobat_194.view.uicontroller.obat

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.managementstokobat_194.R
import com.example.managementstokobat_194.modeldata.DataKategori
import com.example.managementstokobat_194.modeldata.DetailObat
import com.example.managementstokobat_194.modeldata.UIStateObat
import com.example.managementstokobat_194.viewmodel.obat.ObatEntryViewModel
import com.example.managementstokobat_194.viewmodel.provider.PenyediaViewModel
import com.example.managementstokobat_194.view.route.obat.DestinasiObatEntry
import com.example.managementstokobat_194.view.uicontroller.AppTopBar
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.ZoneId
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanEntryObat(
    navController: NavHostController,
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ObatEntryViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val scope = rememberCoroutineScope()
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()

    Scaffold(
        modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            Column {
                AppTopBar(
                    title = DestinasiObatEntry.titleRes,
                    canNavigateBack = true,
                    navigateUp = navigateBack,
                    scrollBehavior = scrollBehavior
                )
                Divider(
                    thickness = 1.dp,
                    color = colorResource(R.color.teal_primary)
                )
            }
        }

    ) { innerPadding ->
        EntryObatBody(
            uiStateObat = viewModel.uiStateObat,
            listKategori = viewModel.listKategori,
            errorMessage = viewModel.errorMessage,
            onValueChange = viewModel::updateUiState,
            onSaveClick = {
                scope.launch {
                    val sukses = viewModel.addObat()
                    if (sukses) {
                        navController.previousBackStackEntry
                            ?.savedStateHandle
                            ?.set("refreshObat", true)
                        navigateBack()
                    }
                }
            }
,
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .fillMaxWidth()
        )
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun EntryObatBody(
    uiStateObat: UIStateObat,
    listKategori: List<DataKategori>,
    errorMessage: String?,
    onValueChange: (DetailObat) -> Unit,
    onSaveClick: () -> Unit,
    isEdit: Boolean = false,
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_large)),
        modifier = modifier.padding(dimensionResource(R.dimen.padding_medium))
    ) {
        FormTambahObat(
            detailObat = uiStateObat.detailObat,
            listKategori = listKategori,
            onValueChange = onValueChange,
            isEdit = isEdit
        )

        if (errorMessage != null) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }

        Button(
            onClick = onSaveClick,
            enabled = uiStateObat.isEntryValid,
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

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun FormTambahObat(
    detailObat: DetailObat,
    listKategori: List<DataKategori>,
    onValueChange: (DetailObat) -> Unit,
    isEdit: Boolean = false,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_medium))
    ) {

        OutlinedTextField(
            value = detailObat.nama_obat,
            onValueChange = { onValueChange(detailObat.copy(nama_obat = it)) },
            label = { Text(stringResource(R.string.nama_obat)) },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = colorResource(R.color.teal_primary),
                unfocusedBorderColor = colorResource(R.color.text_secondary)
            )
        )

        DropdownKategori(
            listKategori = listKategori,
            selectedId = detailObat.kategori_id,
            onSelected = {
                onValueChange(detailObat.copy(kategori_id = it))
            }
        )

        OutlinedTextField(
            value = detailObat.satuan,
            onValueChange = { onValueChange(detailObat.copy(satuan = it)) },
            label = { Text(stringResource(R.string.satuan_obat)) },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = colorResource(R.color.teal_primary),
                unfocusedBorderColor = colorResource(R.color.text_secondary)
            )
        )

        OutlinedTextField(
            value = detailObat.stok,
            onValueChange = {
                if (!isEdit) {
                    onValueChange(detailObat.copy(stok = it))
                }
            },
            label = { Text(stringResource(R.string.stok_obat)) },
            enabled = !isEdit,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = colorResource(R.color.teal_primary),
                unfocusedBorderColor = colorResource(R.color.text_secondary)
            ),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(),

        )

        TanggalKadaluarsaPicker(
            value = detailObat.tgl_kadaluarsa,
            onDateSelected = {
                onValueChange(detailObat.copy(tgl_kadaluarsa = it))
            }
        )

        OutlinedTextField(
            value = detailObat.deskripsi,
            onValueChange = { onValueChange(detailObat.copy(deskripsi = it)) },
            label = { Text(stringResource(R.string.deskripsi_obat)) },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = colorResource(R.color.teal_primary),
                unfocusedBorderColor = colorResource(R.color.text_secondary)
            )
        )

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownKategori(
    listKategori: List<DataKategori>,
    selectedId: Int,
    onSelected: (Int) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    val selectedNama = listKategori
        .find { it.kategori_id == selectedId }
        ?.nama_kategori ?: "Pilih Kategori"

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selectedNama,
            onValueChange = {},
            readOnly = true,
            label = { Text("Kategori Obat") },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = colorResource(R.color.teal_primary),
                unfocusedBorderColor = colorResource(R.color.text_secondary)
            ),
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            listKategori.forEach {
                DropdownMenuItem(
                    text = { Text(it.nama_kategori) },
                    onClick = {
                        onSelected(it.kategori_id)
                        expanded = false
                    }
                )
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TanggalKadaluarsaPicker(
    value: String,
    onDateSelected: (String) -> Unit
) {
    var showDialog by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()

    OutlinedTextField(
        value = value,
        onValueChange = {},
        readOnly = true,
        label = { Text(stringResource(R.string.tgl_kadaluarsa)) },
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = colorResource(R.color.teal_primary),
            unfocusedBorderColor = colorResource(R.color.text_secondary)
        ),
        trailingIcon = {
            IconButton(onClick = { showDialog = true }) {
                Icon(
                    imageVector = Icons.Default.DateRange,
                    contentDescription = "Pilih Tanggal"
                )
            }
        },
        modifier = Modifier.fillMaxWidth()
    )

    if (showDialog) {
        DatePickerDialog(
            onDismissRequest = { showDialog = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let {
                        val date = Instant.ofEpochMilli(it)
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate()
                        onDateSelected(date.toString())
                    }
                    showDialog = false
                }) {
                    Text("OK")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}
