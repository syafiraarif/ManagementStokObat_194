package com.example.managementstokobat_194.view.uicontroller.transaksi

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.managementstokobat_194.view.uicontroller.AppTopBar
import com.example.managementstokobat_194.viewmodel.obat.ObatHomeViewModel
import com.example.managementstokobat_194.viewmodel.obat.StatusUiObat
import com.example.managementstokobat_194.viewmodel.provider.PenyediaViewModel
import com.example.managementstokobat_194.viewmodel.transaksi.TransaksiEditViewModel
import com.example.managementstokobat_194.R
import com.example.managementstokobat_194.modeldata.UIStateTransaksi
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditTransaksiScreen(
    navigateBack: () -> Unit,
    idTransaksi: Int,
    modifier: Modifier = Modifier,
    viewModel: TransaksiEditViewModel =
        viewModel(factory = PenyediaViewModel.Factory),
    obatViewModel: ObatHomeViewModel =
        viewModel(factory = PenyediaViewModel.Factory)
) {
    val scope = rememberCoroutineScope()
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()

    val daftarObat = when (val state = obatViewModel.listObat) {
        is StatusUiObat.Success -> state.obat
        else -> emptyList()
    }

    LaunchedEffect(idTransaksi) {
        viewModel.loadTransaksiById(idTransaksi)
    }

    Scaffold(
        modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            AppTopBar(
                title = R.string.edit_transaksi,
                canNavigateBack = true,
                navigateUp = navigateBack,
                scrollBehavior = scrollBehavior
            )
        }
    ) { innerPadding ->

        EntryTransaksiBody(
            uiStateTransaksi = UIStateTransaksi(
                detailTransaksi = viewModel.uiState.detail,
                isEntryValid = viewModel.uiState.isValid
            ),
            daftarObat = daftarObat,
            onValueChange = viewModel::updateDetail,
            onSaveClick = {
                scope.launch {
                    if (viewModel.editTransaksi()) {
                        navigateBack()
                    }
                }
            },
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        )
    }
}
