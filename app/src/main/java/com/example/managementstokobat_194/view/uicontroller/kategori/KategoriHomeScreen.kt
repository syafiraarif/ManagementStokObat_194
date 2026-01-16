package com.example.managementstokobat_194.view.uicontroller.kategori

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import com.example.managementstokobat_194.modeldata.DataKategori
import com.example.managementstokobat_194.viewmodel.kategori.KategoriHomeViewModel
import com.example.managementstokobat_194.viewmodel.kategori.StatusUiKategori
import com.example.managementstokobat_194.viewmodel.provider.PenyediaViewModel
import com.example.managementstokobat_194.view.route.kategori.DestinasiKategoriHome
import com.example.managementstokobat_194.view.uicontroller.AppTopBar
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Warning
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavHostController
import com.example.managementstokobat_194.view.route.kategori.DestinasiKategoriEdit


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanHomeKategori(
    navController: NavHostController,
    navigateToKategoriEntry: () -> Unit,
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: KategoriHomeViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()

    val refresh =
        navController.currentBackStackEntry
            ?.savedStateHandle
            ?.getStateFlow("refreshKategori", false)
            ?.collectAsState()

    LaunchedEffect(refresh?.value) {
        if (refresh?.value == true) {
            viewModel.loadKategori()
            navController.currentBackStackEntry
                ?.savedStateHandle
                ?.set("refreshKategori", false)
        }
    }

    Scaffold(
        modifier = modifier
            .nestedScroll(scrollBehavior.nestedScrollConnection)
            .fillMaxSize(),
        topBar = {
            Column {
                AppTopBar(
                    title = DestinasiKategoriHome.titleRes,
                    canNavigateBack = true,
                    navigateUp = navigateBack,
                    scrollBehavior = scrollBehavior
                )

                Divider(
                    thickness = 1.dp,
                    color = colorResource(R.color.teal_primary)
                )
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = navigateToKategoriEntry,
                containerColor = colorResource(R.color.teal_primary),
                contentColor = colorResource(R.color.white)
            ) {
                Icon(Icons.Default.Add, contentDescription = stringResource(R.string.tambah_kategori))
            }
        }
    ) { innerPadding ->
        HomeKategoriBody(
            statusUiKategori = viewModel.listKategori,
            retryAction = viewModel::loadKategori,
            viewModel = viewModel,
            navController = navController,
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        )
    }
}

@Composable
fun HomeKategoriBody(
    statusUiKategori: StatusUiKategori,
    retryAction: () -> Unit,
    viewModel: KategoriHomeViewModel,
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(dimensionResource(R.dimen.padding_medium)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when (statusUiKategori) {
            is StatusUiKategori.Loading -> LoadingKategoriScreen()
            is StatusUiKategori.Success ->
                DaftarKategori(
                    kategori = statusUiKategori.kategori,
                    viewModel = viewModel,
                    navController = navController
                )
            is StatusUiKategori.Error ->
                ErrorKategoriScreen(retryAction)
        }

        if (viewModel.errorMessage != null) {
            AlertDialog(
                onDismissRequest = {
                    viewModel.clearError()
                },
                icon = {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = null,
                        tint = colorResource(R.color.error)
                    )
                },
                title = {
                    Text("Tidak Bisa Dihapus")
                },
                text = {
                    Text(viewModel.errorMessage!!)
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            viewModel.clearError()
                        }
                    ) {
                        Text("OK")
                    }
                }
            )
        }
    }
}

@Composable
fun LoadingKategoriScreen() {
    Image(
        modifier = Modifier.size(200.dp),
        painter = painterResource(R.drawable.loading_img),
        contentDescription = stringResource(R.string.loading)
    )
}

@Composable
fun ErrorKategoriScreen(retryAction: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(stringResource(R.string.gagal), color = colorResource(R.color.error))
        Button(onClick = retryAction) {
            Text(stringResource(R.string.retry))
        }
    }
}

@Composable
fun DaftarKategori(
    kategori: List<DataKategori>,
    viewModel: KategoriHomeViewModel,
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    var showDialog by remember { mutableStateOf(false) }
    var selectedKategori by remember { mutableStateOf<DataKategori?>(null) }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(
            dimensionResource(R.dimen.margin_medium)
        )
    ) {
        items(kategori, key = { it.kategori_id }) { item ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                colors = CardDefaults.cardColors(
                    containerColor = colorResource(R.color.white)
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Box(
                        modifier = Modifier
                            .width(6.dp)
                            .height(72.dp)
                            .background(
                                color = colorResource(R.color.teal_primary),
                                shape = RoundedCornerShape(12.dp)
                            )
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = item.nama_kategori,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = colorResource(R.color.teal_dark)
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = item.deskripsi ?: "Tidak ada deskripsi",
                            style = MaterialTheme.typography.bodyMedium,
                            color = colorResource(R.color.text_secondary),
                            maxLines = 2
                        )
                    }

                    IconButton(
                        onClick = {
                            navController.navigate(
                                "${DestinasiKategoriEdit.route}/${item.kategori_id}"
                            )
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Edit",
                            tint = colorResource(R.color.teal_primary)
                        )
                    }

                    IconButton(
                        onClick = {
                            selectedKategori = item
                            showDialog = true
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Hapus",
                            tint = colorResource(R.color.error)
                        )
                    }
                }
            }
        }
    }

    if (showDialog && selectedKategori != null) {
        AlertDialog(
            onDismissRequest = {
                showDialog = false
                selectedKategori = null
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
                Text("Yakin ingin menghapus kategori ini?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.deleteKategori(selectedKategori!!.kategori_id)
                        showDialog = false
                        selectedKategori = null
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
                        selectedKategori = null
                    }
                ) {
                    Text(stringResource(R.string.no))
                }
            }
        )
    }
}
