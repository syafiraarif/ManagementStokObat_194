package com.example.managementstokobat_194.view.uicontroller.kategori

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.managementstokobat_194.R
import com.example.managementstokobat_194.modeldata.DetailKategori
import com.example.managementstokobat_194.modeldata.UIStateKategori
import com.example.managementstokobat_194.viewmodel.kategori.KategoriEntryViewModel
import com.example.managementstokobat_194.viewmodel.provider.PenyediaViewModel
import com.example.managementstokobat_194.view.route.kategori.DestinasiKategoriEntry
import com.example.managementstokobat_194.view.uicontroller.AppTopBar
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanEntryKategori(
    navController: NavHostController,
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: KategoriEntryViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val scope = rememberCoroutineScope()
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()

    Scaffold(
        modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            AppTopBar(
                title = DestinasiKategoriEntry.titleRes,
                canNavigateBack = true,
                navigateUp = navigateBack,
                scrollBehavior = scrollBehavior
            )
            Divider(
                thickness = 1.dp,
                color = colorResource(R.color.teal_primary)
            )
        }
    ) { innerPadding ->
        EntryKategoriBody(
            uiStateKategori = viewModel.uiStateKategori,
            onValueChange = viewModel::updateUiState,
            onSaveClick = {
                scope.launch {
                    viewModel.addKategori()
                    navController.previousBackStackEntry
                        ?.savedStateHandle
                        ?.set("refreshKategori", true)

                    navController.popBackStack()
                }
            },
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .fillMaxWidth()
        )
    }
}

@Composable
fun EntryKategoriBody(
    uiStateKategori: UIStateKategori,
    onValueChange: (DetailKategori) -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_large)),
        modifier = modifier.padding(dimensionResource(R.dimen.padding_medium))
    ) {

        OutlinedTextField(
            value = uiStateKategori.detailKategori.nama_kategori,
            onValueChange = {
                onValueChange(
                    uiStateKategori.detailKategori.copy(nama_kategori = it)
                )
            },
            label = { Text(stringResource(R.string.nama_kategori)) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = colorResource(R.color.teal_primary),
                unfocusedBorderColor = colorResource(R.color.text_secondary)
            )
        )
        OutlinedTextField(
            value = uiStateKategori.detailKategori.deskripsi,
            onValueChange = {
                onValueChange(
                    uiStateKategori.detailKategori.copy(deskripsi = it)
                )
            },
            label = { Text(stringResource(R.string.deskripsi_kategori)) },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = colorResource(R.color.teal_primary),
                unfocusedBorderColor = colorResource(R.color.text_secondary)
            )
        )

        Button(
            onClick = onSaveClick,
            enabled = uiStateKategori.isEntryValid,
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
