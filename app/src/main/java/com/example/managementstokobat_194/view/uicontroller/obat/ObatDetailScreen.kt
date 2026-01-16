package com.example.managementstokobat_194.view.uicontroller.obat

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.managementstokobat_194.R
import com.example.managementstokobat_194.modeldata.DataObat
import com.example.managementstokobat_194.view.route.obat.DestinasiObatDetail
import com.example.managementstokobat_194.viewmodel.obat.ObatDetailViewModel
import com.example.managementstokobat_194.viewmodel.obat.StatusUiDetailObat
import com.example.managementstokobat_194.viewmodel.provider.PenyediaViewModel
import com.example.managementstokobat_194.view.uicontroller.AppTopBar
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ObatDetailScreen(
    navController: NavHostController,
    navigateToEdit: (Int) -> Unit,
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ObatDetailViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()

    val shouldRefresh = navController
        .currentBackStackEntry
        ?.savedStateHandle
        ?.getStateFlow("refreshObat", false)
        ?.collectAsState()

    LaunchedEffect(shouldRefresh?.value) {
        if (shouldRefresh?.value == true) {
            viewModel.loadDetail()
            navController.currentBackStackEntry
                ?.savedStateHandle
                ?.remove<Boolean>("refreshObat")
        }
    }

    Scaffold(
        modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            AppTopBar(
                title = DestinasiObatDetail.titleRes,
                canNavigateBack = true,
                navigateUp = navigateBack,
                scrollBehavior = scrollBehavior
            )
        },
        floatingActionButton = {
            val uiState = viewModel.statusUiDetail
            if (uiState is StatusUiDetailObat.Success) {
                FloatingActionButton(
                    onClick = { navigateToEdit(uiState.obat.obat_id) },
                    containerColor = colorResource(R.color.teal_primary),
                    contentColor = colorResource(R.color.white)
                ) {
                    Icon(Icons.Default.Edit, contentDescription = null)
                }
            }
        }
    ) { innerPadding ->
        val scope = rememberCoroutineScope()
        BodyDetailObat(
            statusUiDetail = viewModel.statusUiDetail,
            onDelete = {
                scope.launch {
                    val success = viewModel.hapusObat()
                    if (success) {
                        navController.previousBackStackEntry
                            ?.savedStateHandle
                            ?.set("refreshObat", true)
                        navigateBack()
                    } else {
                        println("Gagal menghapus obat")
                    }
                }
            }
            ,
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        )
    }
}

@Composable
fun BodyDetailObat(
    statusUiDetail: StatusUiDetailObat,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showDialog by remember { mutableStateOf(false) }

    Column(
        modifier = modifier.padding(dimensionResource(R.dimen.padding_medium)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_medium))
    ) {
        if (statusUiDetail is StatusUiDetailObat.Success) {
            DetailObatCard(statusUiDetail.obat)
        }

        OutlinedButton(
            onClick = { showDialog = true },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = MaterialTheme.colorScheme.error
            ),
            border = ButtonDefaults.outlinedButtonBorder.copy(
                brush = SolidColor(MaterialTheme.colorScheme.error)
            )
        ) {
            Text(stringResource(R.string.delete))
        }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = {
                    showDialog = false
                },
                icon = {
                    Image(
                        painter = painterResource(R.drawable.logo),
                        contentDescription = null,
                        modifier = Modifier.size(40.dp)
                    )
                },
                title = {
                    Text(stringResource(R.string.attention))
                },
                text = {
                    Text(
                        "Apakah kamu yakin ingin menghapus obat ini?\n\n" +
                                "⚠ Semua data transaksi yang berhubungan dengan obat ini\n" +
                                "akan ikut TERHAPUS dan tidak bisa dikembalikan."
                    )
                }
,
                confirmButton = {
                    TextButton(
                        onClick = {
                            showDialog = false
                            onDelete()
                        }
                    ) {
                        Text(
                            text = stringResource(R.string.delete),
                            color = colorResource(R.color.error)
                        )
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            showDialog = false
                        }
                    ) {
                        Text(stringResource(R.string.no))
                    }
                }
            )
        }
    }
}

@Composable
fun DetailObatCard(obat: DataObat) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = colorResource(R.color.white)
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Text(
                text = obat.nama_obat,
                style = MaterialTheme.typography.headlineSmall
            )

            Divider()

            DetailItem(label = "Kategori ID", value = obat.nama_kategori.toString())
            DetailItem(label = "Stok", value = "${obat.stok} ${obat.satuan}")

            obat.tgl_kadaluarsa?.let {
                DetailItem(label = "Kadaluarsa", value = it)
            }

            obat.deskripsi?.let {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}


@Composable
fun DetailItem(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}


